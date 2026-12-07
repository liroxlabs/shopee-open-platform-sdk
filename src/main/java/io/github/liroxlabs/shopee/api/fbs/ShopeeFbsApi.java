package io.github.liroxlabs.shopee.api.fbs;

import io.github.liroxlabs.shopee.api.fbs.model.request.QueryBrShopInvoiceErrorRequest;
import io.github.liroxlabs.shopee.api.fbs.model.request.QueryBrSkuBlockStatusRequest;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopBlockStatusResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopEnrollmentStatusResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopInvoiceErrorResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrSkuBlockStatusResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.fbs.*} (Fulfillment by Shopee) query endpoints
 * of the Shopee Open Platform (BR only): shop enrollment / block status,
 * failed shop invoices and SKU block status.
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
 * <p>Implements the following 4 endpoints:
 * <ul>
 *   <li>{@code v2.fbs.query_br_shop_enrollment_status}</li>
 *   <li>{@code v2.fbs.query_br_shop_invoice_error}</li>
 *   <li>{@code v2.fbs.query_br_shop_block_status}</li>
 *   <li>{@code v2.fbs.query_br_sku_block_status}</li>
 * </ul>
 */
public class ShopeeFbsApi {

    private static final String PATH_ENROLLMENT_STATUS =
            "/api/v2/fbs/query_br_shop_enrollment_status";
    private static final String PATH_INVOICE_ERROR =
            "/api/v2/fbs/query_br_shop_invoice_error";
    private static final String PATH_SHOP_BLOCK_STATUS =
            "/api/v2/fbs/query_br_shop_block_status";
    private static final String PATH_SKU_BLOCK_STATUS =
            "/api/v2/fbs/query_br_sku_block_status";

    private final ShopeeClient client;

    public ShopeeFbsApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.fbs.query_br_shop_enrollment_status (no business parameters)
    // ------------------------------------------------------------------

    /** Query the FBS enrollment status of the shop (explicit token). */
    public ShopeeApiResponse<QueryBrShopEnrollmentStatusResult>
            queryBrShopEnrollmentStatus(long shopId, String accessToken) {
        return queryBrShopEnrollmentStatus(ShopTarget.of(shopId, accessToken));
    }

    /** Query the FBS enrollment status; shop resolved by shopId. */
    public ShopeeApiResponse<QueryBrShopEnrollmentStatusResult>
            queryBrShopEnrollmentStatus(long shopId) {
        return queryBrShopEnrollmentStatus(client.registry().target(shopId));
    }

    /** Query the FBS enrollment status; shop resolved by alias. */
    public ShopeeApiResponse<QueryBrShopEnrollmentStatusResult>
            queryBrShopEnrollmentStatus(String shopAlias) {
        return queryBrShopEnrollmentStatus(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryBrShopEnrollmentStatusResult>
            queryBrShopEnrollmentStatus(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_ENROLLMENT_STATUS,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, QueryBrShopEnrollmentStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.fbs.query_br_shop_invoice_error
    // ------------------------------------------------------------------

    /** Query the failed FBS invoice requests (explicit token). */
    public ShopeeApiResponse<QueryBrShopInvoiceErrorResult> queryBrShopInvoiceError(
            QueryBrShopInvoiceErrorRequest request, long shopId, String accessToken) {
        return queryBrShopInvoiceError(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the failed FBS invoice requests; shop resolved by shopId. */
    public ShopeeApiResponse<QueryBrShopInvoiceErrorResult> queryBrShopInvoiceError(
            QueryBrShopInvoiceErrorRequest request, long shopId) {
        return queryBrShopInvoiceError(request, client.registry().target(shopId));
    }

    /** Query the failed FBS invoice requests; shop resolved by alias. */
    public ShopeeApiResponse<QueryBrShopInvoiceErrorResult> queryBrShopInvoiceError(
            QueryBrShopInvoiceErrorRequest request, String shopAlias) {
        return queryBrShopInvoiceError(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryBrShopInvoiceErrorResult> queryBrShopInvoiceError(
            QueryBrShopInvoiceErrorRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_INVOICE_ERROR,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, QueryBrShopInvoiceErrorResult.class);
    }

    // ------------------------------------------------------------------
    // v2.fbs.query_br_shop_block_status (no business parameters)
    // ------------------------------------------------------------------

    /** Query the FBS block status of the shop (explicit token). */
    public ShopeeApiResponse<QueryBrShopBlockStatusResult> queryBrShopBlockStatus(
            long shopId, String accessToken) {
        return queryBrShopBlockStatus(ShopTarget.of(shopId, accessToken));
    }

    /** Query the FBS block status; shop resolved by shopId. */
    public ShopeeApiResponse<QueryBrShopBlockStatusResult> queryBrShopBlockStatus(
            long shopId) {
        return queryBrShopBlockStatus(client.registry().target(shopId));
    }

    /** Query the FBS block status; shop resolved by alias. */
    public ShopeeApiResponse<QueryBrShopBlockStatusResult> queryBrShopBlockStatus(
            String shopAlias) {
        return queryBrShopBlockStatus(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryBrShopBlockStatusResult> queryBrShopBlockStatus(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_SHOP_BLOCK_STATUS,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, QueryBrShopBlockStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.fbs.query_br_sku_block_status
    // ------------------------------------------------------------------

    /** Query the FBS block status of a SKU (explicit token). */
    public ShopeeApiResponse<QueryBrSkuBlockStatusResult> queryBrSkuBlockStatus(
            QueryBrSkuBlockStatusRequest request, long shopId, String accessToken) {
        return queryBrSkuBlockStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the FBS block status of a SKU; shop resolved by shopId. */
    public ShopeeApiResponse<QueryBrSkuBlockStatusResult> queryBrSkuBlockStatus(
            QueryBrSkuBlockStatusRequest request, long shopId) {
        return queryBrSkuBlockStatus(request, client.registry().target(shopId));
    }

    /** Query the FBS block status of a SKU; shop resolved by alias. */
    public ShopeeApiResponse<QueryBrSkuBlockStatusResult> queryBrSkuBlockStatus(
            QueryBrSkuBlockStatusRequest request, String shopAlias) {
        return queryBrSkuBlockStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryBrSkuBlockStatusResult> queryBrSkuBlockStatus(
            QueryBrSkuBlockStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_SKU_BLOCK_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, QueryBrSkuBlockStatusResult.class);
    }
}