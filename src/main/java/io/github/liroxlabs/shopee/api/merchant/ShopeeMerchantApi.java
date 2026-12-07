package io.github.liroxlabs.shopee.api.merchant;

import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetMerchantPrepaidAccountListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetMerchantWarehouseListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetShopListByMerchantRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetWarehouseEligibleShopListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantInfoResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantPrepaidAccountListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantWarehouseListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetShopListByMerchantResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetWarehouseEligibleShopListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.WarehouseLocationEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.merchant.*} (Merchant) endpoints of the Shopee
 * Open Platform.
 *
 * <p>These endpoints are merchant scoped: the common parameters carry a
 * {@code merchant_id} instead of a {@code shop_id}. Every method is
 * available in three overloads:
 * <ol>
 *   <li>{@code (…, long merchantId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long merchantId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String merchantAlias)} - merchant resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.merchant.get_merchant_info}</li>
 *   <li>{@code v2.merchant.get_shop_list_by_merchant}</li>
 *   <li>{@code v2.merchant.get_merchant_warehouse_location_list}</li>
 *   <li>{@code v2.merchant.get_merchant_warehouse_list}</li>
 *   <li>{@code v2.merchant.get_warehouse_eligible_shop_list}</li>
 *   <li>{@code v2.merchant.get_merchant_prepaid_account_list}</li>
 * </ul>
 */
public class ShopeeMerchantApi {

    private static final String PATH_GET_MERCHANT_INFO =
            "/api/v2/merchant/get_merchant_info";
    private static final String PATH_GET_SHOP_LIST_BY_MERCHANT =
            "/api/v2/merchant/get_shop_list_by_merchant";
    private static final String PATH_GET_MERCHANT_WAREHOUSE_LOCATION_LIST =
            "/api/v2/merchant/get_merchant_warehouse_location_list";
    private static final String PATH_GET_MERCHANT_WAREHOUSE_LIST =
            "/api/v2/merchant/get_merchant_warehouse_list";
    private static final String PATH_GET_WAREHOUSE_ELIGIBLE_SHOP_LIST =
            "/api/v2/merchant/get_warehouse_eligible_shop_list";
    private static final String PATH_GET_MERCHANT_PREPAID_ACCOUNT_LIST =
            "/api/v2/merchant/get_merchant_prepaid_account_list";

    private static final TypeReference<List<WarehouseLocationEntry>>
            WAREHOUSE_LOCATION_LIST_TYPE =
                    new TypeReference<List<WarehouseLocationEntry>>() {
                    };

    private final ShopeeClient client;

    public ShopeeMerchantApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_merchant_info
    // ------------------------------------------------------------------

    /** Get the merchant info (explicit access token). */
    public ShopeeApiResponse<GetMerchantInfoResult> getMerchantInfo(
            long merchantId, String accessToken) {
        return getMerchantInfo(ShopTarget.of(merchantId, accessToken));
    }

    /** Get the merchant info; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetMerchantInfoResult> getMerchantInfo(
            long merchantId) {
        return getMerchantInfo(client.registry().target(merchantId));
    }

    /** Get the merchant info; merchant resolved by alias. */
    public ShopeeApiResponse<GetMerchantInfoResult> getMerchantInfo(
            String merchantAlias) {
        return getMerchantInfo(client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetMerchantInfoResult> getMerchantInfo(
            ShopTarget target) {
        // Flat envelope: the fields sit at the top level of the body.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_MERCHANT_INFO).apiType(ApiType.MERCHANT)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .dataField("*")
                .build();
        return client.execute(target, apiRequest, GetMerchantInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_shop_list_by_merchant
    // ------------------------------------------------------------------

    /** Get the shops bound to the merchant (explicit access token). */
    public ShopeeApiResponse<GetShopListByMerchantResult> getShopListByMerchant(
            GetShopListByMerchantRequest request, long merchantId, String accessToken) {
        return getShopListByMerchant(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the shops bound to the merchant; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetShopListByMerchantResult> getShopListByMerchant(
            GetShopListByMerchantRequest request, long merchantId) {
        return getShopListByMerchant(request, client.registry().target(merchantId));
    }

    /** Get the shops bound to the merchant; merchant resolved by alias. */
    public ShopeeApiResponse<GetShopListByMerchantResult> getShopListByMerchant(
            GetShopListByMerchantRequest request, String merchantAlias) {
        return getShopListByMerchant(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetShopListByMerchantResult> getShopListByMerchant(
            GetShopListByMerchantRequest request, ShopTarget target) {
        // Flat envelope: shop_list sits at the top level of the body.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOP_LIST_BY_MERCHANT).apiType(ApiType.MERCHANT)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .queryParams(request.toQueryParams()).dataField("*")
                .build();
        return client.execute(target, apiRequest, GetShopListByMerchantResult.class);
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_merchant_warehouse_location_list
    // ------------------------------------------------------------------

    /** Get the warehouse location list (explicit access token). */
    public ShopeeApiResponse<List<WarehouseLocationEntry>>
            getMerchantWarehouseLocationList(long merchantId, String accessToken) {
        return getMerchantWarehouseLocationList(
                ShopTarget.of(merchantId, accessToken));
    }

    /** Get the warehouse location list; merchant resolved by merchantId. */
    public ShopeeApiResponse<List<WarehouseLocationEntry>>
            getMerchantWarehouseLocationList(long merchantId) {
        return getMerchantWarehouseLocationList(
                client.registry().target(merchantId));
    }

    /** Get the warehouse location list; merchant resolved by alias. */
    public ShopeeApiResponse<List<WarehouseLocationEntry>>
            getMerchantWarehouseLocationList(String merchantAlias) {
        return getMerchantWarehouseLocationList(
                client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<List<WarehouseLocationEntry>>
            getMerchantWarehouseLocationList(ShopTarget target) {
        // The response field is a bare JSON array.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_MERCHANT_WAREHOUSE_LOCATION_LIST)
                .apiType(ApiType.MERCHANT)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, WAREHOUSE_LOCATION_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_merchant_warehouse_list
    // ------------------------------------------------------------------

    /** Get the merchant warehouses (explicit access token). */
    public ShopeeApiResponse<GetMerchantWarehouseListResult> getMerchantWarehouseList(
            GetMerchantWarehouseListRequest request, long merchantId,
            String accessToken) {
        return getMerchantWarehouseList(request,
                ShopTarget.of(merchantId, accessToken));
    }

    /** Get the merchant warehouses; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetMerchantWarehouseListResult> getMerchantWarehouseList(
            GetMerchantWarehouseListRequest request, long merchantId) {
        return getMerchantWarehouseList(request, client.registry().target(merchantId));
    }

    /** Get the merchant warehouses; merchant resolved by alias. */
    public ShopeeApiResponse<GetMerchantWarehouseListResult> getMerchantWarehouseList(
            GetMerchantWarehouseListRequest request, String merchantAlias) {
        return getMerchantWarehouseList(request,
                client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetMerchantWarehouseListResult>
            getMerchantWarehouseList(GetMerchantWarehouseListRequest request,
                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_GET_MERCHANT_WAREHOUSE_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetMerchantWarehouseListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_warehouse_eligible_shop_list
    // ------------------------------------------------------------------

    /** Get the shops eligible for a warehouse (explicit access token). */
    public ShopeeApiResponse<GetWarehouseEligibleShopListResult>
            getWarehouseEligibleShopList(GetWarehouseEligibleShopListRequest request,
                                         long merchantId, String accessToken) {
        return getWarehouseEligibleShopList(request,
                ShopTarget.of(merchantId, accessToken));
    }

    /** Get the shops eligible for a warehouse; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetWarehouseEligibleShopListResult>
            getWarehouseEligibleShopList(GetWarehouseEligibleShopListRequest request,
                                         long merchantId) {
        return getWarehouseEligibleShopList(request,
                client.registry().target(merchantId));
    }

    /** Get the shops eligible for a warehouse; merchant resolved by alias. */
    public ShopeeApiResponse<GetWarehouseEligibleShopListResult>
            getWarehouseEligibleShopList(GetWarehouseEligibleShopListRequest request,
                                         String merchantAlias) {
        return getWarehouseEligibleShopList(request,
                client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetWarehouseEligibleShopListResult>
            getWarehouseEligibleShopList(GetWarehouseEligibleShopListRequest request,
                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_GET_WAREHOUSE_ELIGIBLE_SHOP_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetWarehouseEligibleShopListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.merchant.get_merchant_prepaid_account_list
    // ------------------------------------------------------------------

    /** Get the e-waybill prepaid accounts (explicit access token). */
    public ShopeeApiResponse<GetMerchantPrepaidAccountListResult>
            getMerchantPrepaidAccountList(
                    GetMerchantPrepaidAccountListRequest request, long merchantId,
                    String accessToken) {
        return getMerchantPrepaidAccountList(request,
                ShopTarget.of(merchantId, accessToken));
    }

    /** Get the e-waybill prepaid accounts; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetMerchantPrepaidAccountListResult>
            getMerchantPrepaidAccountList(
                    GetMerchantPrepaidAccountListRequest request, long merchantId) {
        return getMerchantPrepaidAccountList(request,
                client.registry().target(merchantId));
    }

    /** Get the e-waybill prepaid accounts; merchant resolved by alias. */
    public ShopeeApiResponse<GetMerchantPrepaidAccountListResult>
            getMerchantPrepaidAccountList(
                    GetMerchantPrepaidAccountListRequest request, String merchantAlias) {
        return getMerchantPrepaidAccountList(request,
                client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetMerchantPrepaidAccountListResult>
            getMerchantPrepaidAccountList(
                    GetMerchantPrepaidAccountListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_MERCHANT_PREPAID_ACCOUNT_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetMerchantPrepaidAccountListResult.class);
    }
}