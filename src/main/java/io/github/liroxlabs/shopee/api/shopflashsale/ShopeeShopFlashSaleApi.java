package io.github.liroxlabs.shopee.api.shopflashsale;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.AddShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.CreateShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.DeleteShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.DeleteShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleListRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetTimeSlotIdRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.UpdateShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.UpdateShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.FlashSaleFailedItemsResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.FlashSaleStatusResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetItemCriteriaResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleItemsResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleListResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.TimeSlotEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

import java.util.List;

/**
 * Facade for the {@code v2.shop_flash_sale.*} (Shop Flash Sale) endpoints
 * of the Shopee Open Platform.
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
 * <p>Implements the following 11 endpoints:
 * <ul>
 *   <li>{@code v2.shop_flash_sale.get_time_slot_id}</li>
 *   <li>{@code v2.shop_flash_sale.create_shop_flash_sale}</li>
 *   <li>{@code v2.shop_flash_sale.get_item_criteria}</li>
 *   <li>{@code v2.shop_flash_sale.add_shop_flash_sale_items}</li>
 *   <li>{@code v2.shop_flash_sale.get_shop_flash_sale_list}</li>
 *   <li>{@code v2.shop_flash_sale.get_shop_flash_sale}</li>
 *   <li>{@code v2.shop_flash_sale.get_shop_flash_sale_items}</li>
 *   <li>{@code v2.shop_flash_sale.update_shop_flash_sale}</li>
 *   <li>{@code v2.shop_flash_sale.update_shop_flash_sale_items}</li>
 *   <li>{@code v2.shop_flash_sale.delete_shop_flash_sale}</li>
 *   <li>{@code v2.shop_flash_sale.delete_shop_flash_sale_items}</li>
 * </ul>
 */
public class ShopeeShopFlashSaleApi {

    private static final String PATH_GET_TIME_SLOT_ID =
            "/api/v2/shop_flash_sale/get_time_slot_id";
    private static final String PATH_CREATE_SHOP_FLASH_SALE =
            "/api/v2/shop_flash_sale/create_shop_flash_sale";
    private static final String PATH_GET_ITEM_CRITERIA =
            "/api/v2/shop_flash_sale/get_item_criteria";
    private static final String PATH_ADD_SHOP_FLASH_SALE_ITEMS =
            "/api/v2/shop_flash_sale/add_shop_flash_sale_items";
    private static final String PATH_GET_SHOP_FLASH_SALE_LIST =
            "/api/v2/shop_flash_sale/get_shop_flash_sale_list";
    private static final String PATH_GET_SHOP_FLASH_SALE =
            "/api/v2/shop_flash_sale/get_shop_flash_sale";
    private static final String PATH_GET_SHOP_FLASH_SALE_ITEMS =
            "/api/v2/shop_flash_sale/get_shop_flash_sale_items";
    private static final String PATH_UPDATE_SHOP_FLASH_SALE =
            "/api/v2/shop_flash_sale/update_shop_flash_sale";
    private static final String PATH_UPDATE_SHOP_FLASH_SALE_ITEMS =
            "/api/v2/shop_flash_sale/update_shop_flash_sale_items";
    private static final String PATH_DELETE_SHOP_FLASH_SALE =
            "/api/v2/shop_flash_sale/delete_shop_flash_sale";
    private static final String PATH_DELETE_SHOP_FLASH_SALE_ITEMS =
            "/api/v2/shop_flash_sale/delete_shop_flash_sale_items";

    private final ShopeeClient client;

    public ShopeeShopFlashSaleApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.get_time_slot_id (response is a JSON array)
    // ------------------------------------------------------------------

    /** Get the flash sale timeslots (explicit access token). */
    public ShopeeApiResponse<List<TimeSlotEntry>> getTimeSlotId(GetTimeSlotIdRequest request,
                                                                long shopId,
                                                                String accessToken) {
        return getTimeSlotId(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the flash sale timeslots; shop resolved by shopId. */
    public ShopeeApiResponse<List<TimeSlotEntry>> getTimeSlotId(GetTimeSlotIdRequest request,
                                                                long shopId) {
        return getTimeSlotId(request, client.registry().target(shopId));
    }

    /** Get the flash sale timeslots; shop resolved by alias. */
    public ShopeeApiResponse<List<TimeSlotEntry>> getTimeSlotId(GetTimeSlotIdRequest request,
                                                                String shopAlias) {
        return getTimeSlotId(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<TimeSlotEntry>> getTimeSlotId(
            GetTimeSlotIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TIME_SLOT_ID, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, new TypeReference<List<TimeSlotEntry>>() { });
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.create_shop_flash_sale
    // ------------------------------------------------------------------

    /** Create a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleStatusResult> createShopFlashSale(
            CreateShopFlashSaleRequest request, long shopId, String accessToken) {
        return createShopFlashSale(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleStatusResult> createShopFlashSale(
            CreateShopFlashSaleRequest request, long shopId) {
        return createShopFlashSale(request, client.registry().target(shopId));
    }

    /** Create a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleStatusResult> createShopFlashSale(
            CreateShopFlashSaleRequest request, String shopAlias) {
        return createShopFlashSale(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleStatusResult> createShopFlashSale(
            CreateShopFlashSaleRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CREATE_SHOP_FLASH_SALE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.get_item_criteria
    // ------------------------------------------------------------------

    /** Get the item criteria for shop flash sales (explicit access token). */
    public ShopeeApiResponse<GetItemCriteriaResult> getItemCriteria(long shopId,
                                                                    String accessToken) {
        return getItemCriteria(ShopTarget.of(shopId, accessToken));
    }

    /** Get the item criteria for shop flash sales; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemCriteriaResult> getItemCriteria(long shopId) {
        return getItemCriteria(client.registry().target(shopId));
    }

    /** Get the item criteria for shop flash sales; shop resolved by alias. */
    public ShopeeApiResponse<GetItemCriteriaResult> getItemCriteria(String shopAlias) {
        return getItemCriteria(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemCriteriaResult> getItemCriteria(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_ITEM_CRITERIA).apiType(ApiType.SHOP)
                .method(HttpMethod.GET)
                .scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, GetItemCriteriaResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.add_shop_flash_sale_items
    // ------------------------------------------------------------------

    /** Add items to a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> addShopFlashSaleItems(
            AddShopFlashSaleItemsRequest request, long shopId, String accessToken) {
        return addShopFlashSaleItems(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add items to a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> addShopFlashSaleItems(
            AddShopFlashSaleItemsRequest request, long shopId) {
        return addShopFlashSaleItems(request, client.registry().target(shopId));
    }

    /** Add items to a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> addShopFlashSaleItems(
            AddShopFlashSaleItemsRequest request, String shopAlias) {
        return addShopFlashSaleItems(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleFailedItemsResult> addShopFlashSaleItems(
            AddShopFlashSaleItemsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_SHOP_FLASH_SALE_ITEMS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleFailedItemsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.get_shop_flash_sale_list
    // ------------------------------------------------------------------

    /** Get the shop flash sale list (explicit access token). */
    public ShopeeApiResponse<GetShopFlashSaleListResult> getShopFlashSaleList(
            GetShopFlashSaleListRequest request, long shopId, String accessToken) {
        return getShopFlashSaleList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop flash sale list; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopFlashSaleListResult> getShopFlashSaleList(
            GetShopFlashSaleListRequest request, long shopId) {
        return getShopFlashSaleList(request, client.registry().target(shopId));
    }

    /** Get the shop flash sale list; shop resolved by alias. */
    public ShopeeApiResponse<GetShopFlashSaleListResult> getShopFlashSaleList(
            GetShopFlashSaleListRequest request, String shopAlias) {
        return getShopFlashSaleList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopFlashSaleListResult> getShopFlashSaleList(
            GetShopFlashSaleListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_FLASH_SALE_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShopFlashSaleListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.get_shop_flash_sale
    // ------------------------------------------------------------------

    /** Get one shop flash sale (explicit access token). */
    public ShopeeApiResponse<GetShopFlashSaleResult> getShopFlashSale(
            GetShopFlashSaleRequest request, long shopId, String accessToken) {
        return getShopFlashSale(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get one shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopFlashSaleResult> getShopFlashSale(
            GetShopFlashSaleRequest request, long shopId) {
        return getShopFlashSale(request, client.registry().target(shopId));
    }

    /** Get one shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<GetShopFlashSaleResult> getShopFlashSale(
            GetShopFlashSaleRequest request, String shopAlias) {
        return getShopFlashSale(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopFlashSaleResult> getShopFlashSale(
            GetShopFlashSaleRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_FLASH_SALE,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShopFlashSaleResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.get_shop_flash_sale_items
    // ------------------------------------------------------------------

    /** Get the items of a shop flash sale (explicit access token). */
    public ShopeeApiResponse<GetShopFlashSaleItemsResult> getShopFlashSaleItems(
            GetShopFlashSaleItemsRequest request, long shopId, String accessToken) {
        return getShopFlashSaleItems(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the items of a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopFlashSaleItemsResult> getShopFlashSaleItems(
            GetShopFlashSaleItemsRequest request, long shopId) {
        return getShopFlashSaleItems(request, client.registry().target(shopId));
    }

    /** Get the items of a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<GetShopFlashSaleItemsResult> getShopFlashSaleItems(
            GetShopFlashSaleItemsRequest request, String shopAlias) {
        return getShopFlashSaleItems(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopFlashSaleItemsResult> getShopFlashSaleItems(
            GetShopFlashSaleItemsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_FLASH_SALE_ITEMS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShopFlashSaleItemsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.update_shop_flash_sale
    // ------------------------------------------------------------------

    /** Update the status of a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleStatusResult> updateShopFlashSale(
            UpdateShopFlashSaleRequest request, long shopId, String accessToken) {
        return updateShopFlashSale(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the status of a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleStatusResult> updateShopFlashSale(
            UpdateShopFlashSaleRequest request, long shopId) {
        return updateShopFlashSale(request, client.registry().target(shopId));
    }

    /** Update the status of a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleStatusResult> updateShopFlashSale(
            UpdateShopFlashSaleRequest request, String shopAlias) {
        return updateShopFlashSale(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleStatusResult> updateShopFlashSale(
            UpdateShopFlashSaleRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SHOP_FLASH_SALE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.update_shop_flash_sale_items
    // ------------------------------------------------------------------

    /** Update items of a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> updateShopFlashSaleItems(
            UpdateShopFlashSaleItemsRequest request, long shopId, String accessToken) {
        return updateShopFlashSaleItems(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update items of a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> updateShopFlashSaleItems(
            UpdateShopFlashSaleItemsRequest request, long shopId) {
        return updateShopFlashSaleItems(request, client.registry().target(shopId));
    }

    /** Update items of a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> updateShopFlashSaleItems(
            UpdateShopFlashSaleItemsRequest request, String shopAlias) {
        return updateShopFlashSaleItems(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleFailedItemsResult> updateShopFlashSaleItems(
            UpdateShopFlashSaleItemsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SHOP_FLASH_SALE_ITEMS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleFailedItemsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.delete_shop_flash_sale
    // ------------------------------------------------------------------

    /** Delete a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleStatusResult> deleteShopFlashSale(
            DeleteShopFlashSaleRequest request, long shopId, String accessToken) {
        return deleteShopFlashSale(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleStatusResult> deleteShopFlashSale(
            DeleteShopFlashSaleRequest request, long shopId) {
        return deleteShopFlashSale(request, client.registry().target(shopId));
    }

    /** Delete a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleStatusResult> deleteShopFlashSale(
            DeleteShopFlashSaleRequest request, String shopAlias) {
        return deleteShopFlashSale(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleStatusResult> deleteShopFlashSale(
            DeleteShopFlashSaleRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_SHOP_FLASH_SALE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_flash_sale.delete_shop_flash_sale_items
    // ------------------------------------------------------------------

    /** Delete items from a shop flash sale (explicit access token). */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> deleteShopFlashSaleItems(
            DeleteShopFlashSaleItemsRequest request, long shopId, String accessToken) {
        return deleteShopFlashSaleItems(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete items from a shop flash sale; shop resolved by shopId. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> deleteShopFlashSaleItems(
            DeleteShopFlashSaleItemsRequest request, long shopId) {
        return deleteShopFlashSaleItems(request, client.registry().target(shopId));
    }

    /** Delete items from a shop flash sale; shop resolved by alias. */
    public ShopeeApiResponse<FlashSaleFailedItemsResult> deleteShopFlashSaleItems(
            DeleteShopFlashSaleItemsRequest request, String shopAlias) {
        return deleteShopFlashSaleItems(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FlashSaleFailedItemsResult> deleteShopFlashSaleItems(
            DeleteShopFlashSaleItemsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_SHOP_FLASH_SALE_ITEMS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, FlashSaleFailedItemsResult.class);
    }
}