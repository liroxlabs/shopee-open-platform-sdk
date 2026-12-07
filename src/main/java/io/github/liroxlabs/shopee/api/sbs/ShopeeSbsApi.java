package io.github.liroxlabs.shopee.api.sbs;

import io.github.liroxlabs.shopee.api.sbs.model.request.GetCurrentInventoryRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetExpiryReportRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetFulfillmentMappingInventoryListRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetStockAgingRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetStockMovementRequest;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetBoundWhsInfoResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetCurrentInventoryResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetExpiryReportResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetFulfillmentMappingInventoryListResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetStockAgingResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetStockMovementResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.sbs.*} (Shopee Bound Store / warehouse)
 * endpoints of the Shopee Open Platform: warehouse binding info, current
 * inventory, stock expiry, stock aging, stock movement and the fulfillment
 * mapping inventory.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long shopId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long shopId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String shopAlias)} - shop resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.sbs.get_bound_whs_info}</li>
 *   <li>{@code v2.sbs.get_current_inventory}</li>
 *   <li>{@code v2.sbs.get_expiry_report}</li>
 *   <li>{@code v2.sbs.get_fulfillment_mapping_inventory_list}</li>
 *   <li>{@code v2.sbs.get_stock_aging}</li>
 *   <li>{@code v2.sbs.get_stock_movement}</li>
 * </ul>
 */
public class ShopeeSbsApi {

    private static final String PATH_BOUND_WHS_INFO = "/api/v2/sbs/get_bound_whs_info";
    private static final String PATH_CURRENT_INVENTORY = "/api/v2/sbs/get_current_inventory";
    private static final String PATH_EXPIRY_REPORT = "/api/v2/sbs/get_expiry_report";
    private static final String PATH_FULFILLMENT_MAPPING_INVENTORY_LIST =
            "/api/v2/sbs/get_fulfillment_mapping_inventory_list";
    private static final String PATH_STOCK_AGING = "/api/v2/sbs/get_stock_aging";
    private static final String PATH_STOCK_MOVEMENT = "/api/v2/sbs/get_stock_movement";

    private final ShopeeClient client;

    public ShopeeSbsApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_bound_whs_info (no business parameters)
    // ------------------------------------------------------------------

    /** Get the warehouses bound to the shop (explicit token). */
    public ShopeeApiResponse<GetBoundWhsInfoResult> getBoundWhsInfo(long shopId,
                                                                    String accessToken) {
        return getBoundWhsInfo(ShopTarget.of(shopId, accessToken));
    }

    /** Get the warehouses bound to the shop; shop resolved by shopId. */
    public ShopeeApiResponse<GetBoundWhsInfoResult> getBoundWhsInfo(long shopId) {
        return getBoundWhsInfo(client.registry().target(shopId));
    }

    /** Get the warehouses bound to the shop; shop resolved by alias. */
    public ShopeeApiResponse<GetBoundWhsInfoResult> getBoundWhsInfo(String shopAlias) {
        return getBoundWhsInfo(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBoundWhsInfoResult> getBoundWhsInfo(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_BOUND_WHS_INFO,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetBoundWhsInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_current_inventory
    // ------------------------------------------------------------------

    /** Query the current warehouse inventory (explicit token). */
    public ShopeeApiResponse<GetCurrentInventoryResult> getCurrentInventory(
            GetCurrentInventoryRequest request, long shopId, String accessToken) {
        return getCurrentInventory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the current warehouse inventory; shop resolved by shopId. */
    public ShopeeApiResponse<GetCurrentInventoryResult> getCurrentInventory(
            GetCurrentInventoryRequest request, long shopId) {
        return getCurrentInventory(request, client.registry().target(shopId));
    }

    /** Query the current warehouse inventory; shop resolved by alias. */
    public ShopeeApiResponse<GetCurrentInventoryResult> getCurrentInventory(
            GetCurrentInventoryRequest request, String shopAlias) {
        return getCurrentInventory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCurrentInventoryResult> getCurrentInventory(
            GetCurrentInventoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_CURRENT_INVENTORY,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCurrentInventoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_expiry_report
    // ------------------------------------------------------------------

    /** Query the stock expiry report (explicit token). */
    public ShopeeApiResponse<GetExpiryReportResult> getExpiryReport(
            GetExpiryReportRequest request, long shopId, String accessToken) {
        return getExpiryReport(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the stock expiry report; shop resolved by shopId. */
    public ShopeeApiResponse<GetExpiryReportResult> getExpiryReport(
            GetExpiryReportRequest request, long shopId) {
        return getExpiryReport(request, client.registry().target(shopId));
    }

    /** Query the stock expiry report; shop resolved by alias. */
    public ShopeeApiResponse<GetExpiryReportResult> getExpiryReport(
            GetExpiryReportRequest request, String shopAlias) {
        return getExpiryReport(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetExpiryReportResult> getExpiryReport(
            GetExpiryReportRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_EXPIRY_REPORT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetExpiryReportResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_fulfillment_mapping_inventory_list
    // ------------------------------------------------------------------

    /** Query the fulfillment mapping inventory (explicit token). */
    public ShopeeApiResponse<GetFulfillmentMappingInventoryListResult>
            getFulfillmentMappingInventoryList(
                    GetFulfillmentMappingInventoryListRequest request, long shopId,
                    String accessToken) {
        return getFulfillmentMappingInventoryList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the fulfillment mapping inventory; shop resolved by shopId. */
    public ShopeeApiResponse<GetFulfillmentMappingInventoryListResult>
            getFulfillmentMappingInventoryList(
                    GetFulfillmentMappingInventoryListRequest request, long shopId) {
        return getFulfillmentMappingInventoryList(
                request, client.registry().target(shopId));
    }

    /** Query the fulfillment mapping inventory; shop resolved by alias. */
    public ShopeeApiResponse<GetFulfillmentMappingInventoryListResult>
            getFulfillmentMappingInventoryList(
                    GetFulfillmentMappingInventoryListRequest request, String shopAlias) {
        return getFulfillmentMappingInventoryList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetFulfillmentMappingInventoryListResult>
            getFulfillmentMappingInventoryList(
                    GetFulfillmentMappingInventoryListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_FULFILLMENT_MAPPING_INVENTORY_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetFulfillmentMappingInventoryListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_stock_aging
    // ------------------------------------------------------------------

    /** Query the stock aging report (explicit token). */
    public ShopeeApiResponse<GetStockAgingResult> getStockAging(
            GetStockAgingRequest request, long shopId, String accessToken) {
        return getStockAging(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the stock aging report; shop resolved by shopId. */
    public ShopeeApiResponse<GetStockAgingResult> getStockAging(
            GetStockAgingRequest request, long shopId) {
        return getStockAging(request, client.registry().target(shopId));
    }

    /** Query the stock aging report; shop resolved by alias. */
    public ShopeeApiResponse<GetStockAgingResult> getStockAging(
            GetStockAgingRequest request, String shopAlias) {
        return getStockAging(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetStockAgingResult> getStockAging(
            GetStockAgingRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_STOCK_AGING,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetStockAgingResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sbs.get_stock_movement
    // ------------------------------------------------------------------

    /** Query the stock movement report (explicit token). */
    public ShopeeApiResponse<GetStockMovementResult> getStockMovement(
            GetStockMovementRequest request, long shopId, String accessToken) {
        return getStockMovement(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the stock movement report; shop resolved by shopId. */
    public ShopeeApiResponse<GetStockMovementResult> getStockMovement(
            GetStockMovementRequest request, long shopId) {
        return getStockMovement(request, client.registry().target(shopId));
    }

    /** Query the stock movement report; shop resolved by alias. */
    public ShopeeApiResponse<GetStockMovementResult> getStockMovement(
            GetStockMovementRequest request, String shopAlias) {
        return getStockMovement(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetStockMovementResult> getStockMovement(
            GetStockMovementRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_STOCK_MOVEMENT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetStockMovementResult.class);
    }
}