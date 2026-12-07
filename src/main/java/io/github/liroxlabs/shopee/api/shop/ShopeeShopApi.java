package io.github.liroxlabs.shopee.api.shop;

import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.liroxlabs.shopee.api.shop.model.request.GetAuthorisedResellerBrandRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.GetShopNotificationRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.GetWarehouseDetailRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.SetShopHolidayModeRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.UpdateProfileRequest;
import io.github.liroxlabs.shopee.api.shop.model.response.GetAuthorisedResellerBrandResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetBrShopOnboardingInfoResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetProfileResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetShopHolidayModeResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetShopNotificationResult;
import io.github.liroxlabs.shopee.api.shop.model.response.SetShopHolidayModeResult;
import io.github.liroxlabs.shopee.api.shop.model.response.ShopInfoResult;
import io.github.liroxlabs.shopee.api.shop.model.response.UpdateProfileResult;
import io.github.liroxlabs.shopee.api.shop.model.response.WarehouseDetailEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.shop.*} endpoints of the Shopee Open Platform.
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
 * <p>Implements the following 9 endpoints:
 * <ul>
 *   <li>{@code v2.shop.get_shop_info}</li>
 *   <li>{@code v2.shop.get_profile}</li>
 *   <li>{@code v2.shop.update_profile}</li>
 *   <li>{@code v2.shop.get_warehouse_detail}</li>
 *   <li>{@code v2.shop.get_shop_notification}</li>
 *   <li>{@code v2.shop.get_authorised_reseller_brand}</li>
 *   <li>{@code v2.shop.get_br_shop_onboarding_info}</li>
 *   <li>{@code v2.shop.get_shop_holiday_mode}</li>
 *   <li>{@code v2.shop.set_shop_holiday_mode}</li>
 * </ul>
 */
public class ShopeeShopApi {

    private static final String PATH_GET_SHOP_INFO = "/api/v2/shop/get_shop_info";
    private static final String PATH_GET_PROFILE = "/api/v2/shop/get_profile";
    private static final String PATH_UPDATE_PROFILE = "/api/v2/shop/update_profile";
    private static final String PATH_GET_WAREHOUSE_DETAIL =
            "/api/v2/shop/get_warehouse_detail";
    private static final String PATH_GET_SHOP_NOTIFICATION =
            "/api/v2/shop/get_shop_notification";
    private static final String PATH_GET_AUTHORISED_RESELLER_BRAND =
            "/api/v2/shop/get_authorised_reseller_brand";
    private static final String PATH_GET_BR_SHOP_ONBOARDING_INFO =
            "/api/v2/shop/get_br_shop_onboarding_info";
    private static final String PATH_GET_SHOP_HOLIDAY_MODE =
            "/api/v2/shop/get_shop_holiday_mode";
    private static final String PATH_SET_SHOP_HOLIDAY_MODE =
            "/api/v2/shop/set_shop_holiday_mode";

    private final ShopeeClient client;

    public ShopeeShopApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.shop.get_shop_info
    // ------------------------------------------------------------------

    /**
     * Get the shop info (explicit access token). The payload of this
     * endpoint is carried at the top level of the envelope.
     */
    public ShopeeApiResponse<ShopInfoResult> getShopInfo(long shopId, String accessToken) {
        return getShopInfo(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop info; shop resolved by shopId. */
    public ShopeeApiResponse<ShopInfoResult> getShopInfo(long shopId) {
        return getShopInfo(client.registry().target(shopId));
    }

    /** Get the shop info; shop resolved by alias. */
    public ShopeeApiResponse<ShopInfoResult> getShopInfo(String shopAlias) {
        return getShopInfo(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ShopInfoResult> getShopInfo(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOP_INFO).apiType(ApiType.SHOP)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .dataField("*").build();
        return client.execute(target, apiRequest, ShopInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.get_profile
    // ------------------------------------------------------------------

    /** Get the shop profile (explicit access token). */
    public ShopeeApiResponse<GetProfileResult> getProfile(long shopId, String accessToken) {
        return getProfile(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop profile; shop resolved by shopId. */
    public ShopeeApiResponse<GetProfileResult> getProfile(long shopId) {
        return getProfile(client.registry().target(shopId));
    }

    /** Get the shop profile; shop resolved by alias. */
    public ShopeeApiResponse<GetProfileResult> getProfile(String shopAlias) {
        return getProfile(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetProfileResult> getProfile(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PROFILE, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest, GetProfileResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.update_profile
    // ------------------------------------------------------------------

    /** Update the shop profile (explicit access token). */
    public ShopeeApiResponse<UpdateProfileResult> updateProfile(UpdateProfileRequest request,
                                                                long shopId, String accessToken) {
        return updateProfile(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the shop profile; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateProfileResult> updateProfile(UpdateProfileRequest request,
                                                                long shopId) {
        return updateProfile(request, client.registry().target(shopId));
    }

    /** Update the shop profile; shop resolved by alias. */
    public ShopeeApiResponse<UpdateProfileResult> updateProfile(UpdateProfileRequest request,
                                                                String shopAlias) {
        return updateProfile(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateProfileResult> updateProfile(UpdateProfileRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_PROFILE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateProfileResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.get_warehouse_detail
    // ------------------------------------------------------------------

    /**
     * Get the warehouse details (explicit access token). The response is a
     * JSON array of warehouses.
     */
    public ShopeeApiResponse<List<WarehouseDetailEntry>> getWarehouseDetail(
            GetWarehouseDetailRequest request, long shopId, String accessToken) {
        return getWarehouseDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the warehouse details; shop resolved by shopId. */
    public ShopeeApiResponse<List<WarehouseDetailEntry>> getWarehouseDetail(
            GetWarehouseDetailRequest request, long shopId) {
        return getWarehouseDetail(request, client.registry().target(shopId));
    }

    /** Get the warehouse details; shop resolved by alias. */
    public ShopeeApiResponse<List<WarehouseDetailEntry>> getWarehouseDetail(
            GetWarehouseDetailRequest request, String shopAlias) {
        return getWarehouseDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<WarehouseDetailEntry>> getWarehouseDetail(
            GetWarehouseDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_WAREHOUSE_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                new TypeReference<List<WarehouseDetailEntry>>() {
                });
    }

    // ------------------------------------------------------------------
    // v2.shop.get_shop_notification
    // ------------------------------------------------------------------

    /**
     * Get the shop notifications (explicit access token). The envelope of
     * this endpoint carries cursor + data at the top level.
     */
    public ShopeeApiResponse<GetShopNotificationResult> getShopNotification(
            GetShopNotificationRequest request, long shopId, String accessToken) {
        return getShopNotification(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop notifications; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopNotificationResult> getShopNotification(
            GetShopNotificationRequest request, long shopId) {
        return getShopNotification(request, client.registry().target(shopId));
    }

    /** Get the shop notifications; shop resolved by alias. */
    public ShopeeApiResponse<GetShopNotificationResult> getShopNotification(
            GetShopNotificationRequest request, String shopAlias) {
        return getShopNotification(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopNotificationResult> getShopNotification(
            GetShopNotificationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOP_NOTIFICATION).apiType(ApiType.SHOP)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .queryParams(request.toQueryParams()).dataField("*").build();
        return client.execute(target, apiRequest, GetShopNotificationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.get_authorised_reseller_brand
    // ------------------------------------------------------------------

    /** Get the authorised reseller brands (explicit access token). */
    public ShopeeApiResponse<GetAuthorisedResellerBrandResult> getAuthorisedResellerBrand(
            GetAuthorisedResellerBrandRequest request, long shopId, String accessToken) {
        return getAuthorisedResellerBrand(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the authorised reseller brands; shop resolved by shopId. */
    public ShopeeApiResponse<GetAuthorisedResellerBrandResult> getAuthorisedResellerBrand(
            GetAuthorisedResellerBrandRequest request, long shopId) {
        return getAuthorisedResellerBrand(request, client.registry().target(shopId));
    }

    /** Get the authorised reseller brands; shop resolved by alias. */
    public ShopeeApiResponse<GetAuthorisedResellerBrandResult> getAuthorisedResellerBrand(
            GetAuthorisedResellerBrandRequest request, String shopAlias) {
        return getAuthorisedResellerBrand(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAuthorisedResellerBrandResult> getAuthorisedResellerBrand(
            GetAuthorisedResellerBrandRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_AUTHORISED_RESELLER_BRAND,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAuthorisedResellerBrandResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.get_br_shop_onboarding_info
    // ------------------------------------------------------------------

    /**
     * Get the BR shop KYC onboarding info (explicit access token).
     * Param-less endpoint.
     */
    public ShopeeApiResponse<GetBrShopOnboardingInfoResult> getBrShopOnboardingInfo(
            long shopId, String accessToken) {
        return getBrShopOnboardingInfo(ShopTarget.of(shopId, accessToken));
    }

    /** Get the BR shop KYC onboarding info; shop resolved by shopId. */
    public ShopeeApiResponse<GetBrShopOnboardingInfoResult> getBrShopOnboardingInfo(
            long shopId) {
        return getBrShopOnboardingInfo(client.registry().target(shopId));
    }

    /** Get the BR shop KYC onboarding info; shop resolved by alias. */
    public ShopeeApiResponse<GetBrShopOnboardingInfoResult> getBrShopOnboardingInfo(
            String shopAlias) {
        return getBrShopOnboardingInfo(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBrShopOnboardingInfoResult> getBrShopOnboardingInfo(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BR_SHOP_ONBOARDING_INFO,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetBrShopOnboardingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.get_shop_holiday_mode
    // ------------------------------------------------------------------

    /**
     * Get the shop holiday mode state (explicit access token).
     * Param-less endpoint.
     */
    public ShopeeApiResponse<GetShopHolidayModeResult> getShopHolidayMode(
            long shopId, String accessToken) {
        return getShopHolidayMode(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop holiday mode state; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopHolidayModeResult> getShopHolidayMode(long shopId) {
        return getShopHolidayMode(client.registry().target(shopId));
    }

    /** Get the shop holiday mode state; shop resolved by alias. */
    public ShopeeApiResponse<GetShopHolidayModeResult> getShopHolidayMode(String shopAlias) {
        return getShopHolidayMode(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopHolidayModeResult> getShopHolidayMode(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_HOLIDAY_MODE,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetShopHolidayModeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop.set_shop_holiday_mode
    // ------------------------------------------------------------------

    /** Set the shop holiday mode (explicit access token). */
    public ShopeeApiResponse<SetShopHolidayModeResult> setShopHolidayMode(
            SetShopHolidayModeRequest request, long shopId, String accessToken) {
        return setShopHolidayMode(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the shop holiday mode; shop resolved by shopId. */
    public ShopeeApiResponse<SetShopHolidayModeResult> setShopHolidayMode(
            SetShopHolidayModeRequest request, long shopId) {
        return setShopHolidayMode(request, client.registry().target(shopId));
    }

    /** Set the shop holiday mode; shop resolved by alias. */
    public ShopeeApiResponse<SetShopHolidayModeResult> setShopHolidayMode(
            SetShopHolidayModeRequest request, String shopAlias) {
        return setShopHolidayMode(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SetShopHolidayModeResult> setShopHolidayMode(
            SetShopHolidayModeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_SHOP_HOLIDAY_MODE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SetShopHolidayModeResult.class);
    }
}