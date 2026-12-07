package io.github.liroxlabs.shopee.api.ads;

import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.liroxlabs.shopee.api.ads.model.request.CreateGmsProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.CreateManualProductAdsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditGmsItemProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditGmsProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditManualProductAdKeywordsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditManualProductAdsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetAllCpcAdsDailyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetAllCpcAdsHourlyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetCreateProductAdBudgetSuggestionRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetGmsCampaignPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetGmsItemPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductCampaignDailyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductCampaignHourlyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductLevelCampaignIdListRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductLevelCampaignSettingInfoRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductRecommendedRoiTargetRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetRecommendedKeywordListRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.ListGmsUserDeletedItemRequest;
import io.github.liroxlabs.shopee.api.ads.model.response.AdsCampaignIdEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CheckCreateGmsProductCampaignEligibilityResult;
import io.github.liroxlabs.shopee.api.ads.model.response.CpcAdsDailyMetricsEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CpcAdsHourlyMetricsEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CreateGmsProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditGmsItemProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditGmsProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditManualProductAdKeywordsResultEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.GetAdsFacilShopRateResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetCreateProductAdBudgetSuggestionResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetGmsCampaignPerformanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetGmsItemPerformanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductLevelCampaignIdListResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductLevelCampaignSettingInfoResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductRecommendedRoiTargetResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetRecommendedKeywordListResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetShopToggleInfoResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetTotalBalanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.ListGmsUserDeletedItemResult;
import io.github.liroxlabs.shopee.api.ads.model.response.ProductCampaignPerformanceEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.RecommendedItemEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.ads.*} (Product Ads / GMS) endpoints of the
 * Shopee Open Platform: ad wallet (balance, toggles), keyword and item
 * recommendations, shop-wide and per-campaign performance reporting,
 * product-level campaign management, manual product ad creation/editing
 * and the GMV Max (GMS) campaign endpoints.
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
 * <p>Implements the following 23 endpoints:
 * <ul>
 *   <li>{@code v2.ads.check_create_gms_product_campaign_eligibility}</li>
 *   <li>{@code v2.ads.create_gms_product_campaign}</li>
 *   <li>{@code v2.ads.create_manual_product_ads}</li>
 *   <li>{@code v2.ads.edit_gms_item_product_campaign}</li>
 *   <li>{@code v2.ads.edit_gms_product_campaign}</li>
 *   <li>{@code v2.ads.edit_manual_product_ad_keywords}</li>
 *   <li>{@code v2.ads.edit_manual_product_ads}</li>
 *   <li>{@code v2.ads.get_ads_fácil_shop_rate}</li>
 *   <li>{@code v2.ads.get_all_cpc_ads_daily_performance}</li>
 *   <li>{@code v2.ads.get_all_cpc_ads_hourly_performance}</li>
 *   <li>{@code v2.ads.get_create_product_ad_budget_suggestion}</li>
 *   <li>{@code v2.ads.get_gms_campaign_performance}</li>
 *   <li>{@code v2.ads.get_gms_item_performance}</li>
 *   <li>{@code v2.ads.get_product_campaign_daily_performance}</li>
 *   <li>{@code v2.ads.get_product_campaign_hourly_performance}</li>
 *   <li>{@code v2.ads.get_product_level_campaign_id_list}</li>
 *   <li>{@code v2.ads.get_product_level_campaign_setting_info}</li>
 *   <li>{@code v2.ads.get_product_recommended_roi_target}</li>
 *   <li>{@code v2.ads.get_recommended_item_list}</li>
 *   <li>{@code v2.ads.get_recommended_keyword_list}</li>
 *   <li>{@code v2.ads.get_shop_toggle_info}</li>
 *   <li>{@code v2.ads.get_total_balance}</li>
 *   <li>{@code v2.ads.list_gms_user_deleted_item}</li>
 * </ul>
 */
public class ShopeeAdsApi {

    private static final String PATH_CHECK_CREATE_GMS_PRODUCT_CAMPAIGN_ELIGIBILITY =
            "/api/v2/ads/check_create_gms_product_campaign_eligibility";
    private static final String PATH_CREATE_GMS_PRODUCT_CAMPAIGN =
            "/api/v2/ads/create_gms_product_campaign";
    private static final String PATH_CREATE_MANUAL_PRODUCT_ADS =
            "/api/v2/ads/create_manual_product_ads";
    private static final String PATH_EDIT_GMS_ITEM_PRODUCT_CAMPAIGN =
            "/api/v2/ads/edit_gms_item_product_campaign";
    private static final String PATH_EDIT_GMS_PRODUCT_CAMPAIGN =
            "/api/v2/ads/edit_gms_product_campaign";
    private static final String PATH_EDIT_MANUAL_PRODUCT_AD_KEYWORDS =
            "/api/v2/ads/edit_manual_product_ad_keywords";
    private static final String PATH_EDIT_MANUAL_PRODUCT_ADS =
            "/api/v2/ads/edit_manual_product_ads";
    // The endpoint name carries a non-ASCII character, but the API path
    // is ASCII: /api/v2/ads/get_ads_facil_shop_rate
    private static final String PATH_GET_ADS_FACIL_SHOP_RATE =
            "/api/v2/ads/get_ads_facil_shop_rate";
    private static final String PATH_GET_ALL_CPC_ADS_DAILY_PERFORMANCE =
            "/api/v2/ads/get_all_cpc_ads_daily_performance";
    private static final String PATH_GET_ALL_CPC_ADS_HOURLY_PERFORMANCE =
            "/api/v2/ads/get_all_cpc_ads_hourly_performance";
    private static final String PATH_GET_CREATE_PRODUCT_AD_BUDGET_SUGGESTION =
            "/api/v2/ads/get_create_product_ad_budget_suggestion";
    private static final String PATH_GET_GMS_CAMPAIGN_PERFORMANCE =
            "/api/v2/ads/get_gms_campaign_performance";
    private static final String PATH_GET_GMS_ITEM_PERFORMANCE =
            "/api/v2/ads/get_gms_item_performance";
    private static final String PATH_GET_PRODUCT_CAMPAIGN_DAILY_PERFORMANCE =
            "/api/v2/ads/get_product_campaign_daily_performance";
    private static final String PATH_GET_PRODUCT_CAMPAIGN_HOURLY_PERFORMANCE =
            "/api/v2/ads/get_product_campaign_hourly_performance";
    private static final String PATH_GET_PRODUCT_LEVEL_CAMPAIGN_ID_LIST =
            "/api/v2/ads/get_product_level_campaign_id_list";
    private static final String PATH_GET_PRODUCT_LEVEL_CAMPAIGN_SETTING_INFO =
            "/api/v2/ads/get_product_level_campaign_setting_info";
    private static final String PATH_GET_PRODUCT_RECOMMENDED_ROI_TARGET =
            "/api/v2/ads/get_product_recommended_roi_target";
    private static final String PATH_GET_RECOMMENDED_ITEM_LIST =
            "/api/v2/ads/get_recommended_item_list";
    private static final String PATH_GET_RECOMMENDED_KEYWORD_LIST =
            "/api/v2/ads/get_recommended_keyword_list";
    private static final String PATH_GET_SHOP_TOGGLE_INFO =
            "/api/v2/ads/get_shop_toggle_info";
    private static final String PATH_GET_TOTAL_BALANCE =
            "/api/v2/ads/get_total_balance";
    private static final String PATH_LIST_GMS_USER_DELETED_ITEM =
            "/api/v2/ads/list_gms_user_deleted_item";

    private static final TypeReference<List<AdsCampaignIdEntry>>
            ADS_CAMPAIGN_ID_LIST_TYPE =
                    new TypeReference<List<AdsCampaignIdEntry>>() { };
    private static final TypeReference<List<EditManualProductAdKeywordsResultEntry>>
            EDIT_KEYWORDS_RESULT_LIST_TYPE =
                    new TypeReference<List<EditManualProductAdKeywordsResultEntry>>() { };
    private static final TypeReference<List<CpcAdsDailyMetricsEntry>>
            CPC_DAILY_METRICS_LIST_TYPE =
                    new TypeReference<List<CpcAdsDailyMetricsEntry>>() { };
    private static final TypeReference<List<CpcAdsHourlyMetricsEntry>>
            CPC_HOURLY_METRICS_LIST_TYPE =
                    new TypeReference<List<CpcAdsHourlyMetricsEntry>>() { };
    private static final TypeReference<List<ProductCampaignPerformanceEntry>>
            PRODUCT_CAMPAIGN_PERFORMANCE_LIST_TYPE =
                    new TypeReference<List<ProductCampaignPerformanceEntry>>() { };
    private static final TypeReference<List<RecommendedItemEntry>>
            RECOMMENDED_ITEM_LIST_TYPE =
                    new TypeReference<List<RecommendedItemEntry>>() { };

    private final ShopeeClient client;

    public ShopeeAdsApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.ads.check_create_gms_product_campaign_eligibility
    // ------------------------------------------------------------------

    /**
     * Check whether the seller can create a GMS campaign (explicit token).
     * The endpoint takes no business parameters.
     */
    public ShopeeApiResponse<CheckCreateGmsProductCampaignEligibilityResult>
            checkCreateGmsProductCampaignEligibility(long shopId,
                                                     String accessToken) {
        return checkCreateGmsProductCampaignEligibility(
                ShopTarget.of(shopId, accessToken));
    }

    /** Check GMS eligibility; shop by shopId. */
    public ShopeeApiResponse<CheckCreateGmsProductCampaignEligibilityResult>
            checkCreateGmsProductCampaignEligibility(long shopId) {
        return checkCreateGmsProductCampaignEligibility(
                client.registry().target(shopId));
    }

    /** Check GMS eligibility; shop by alias. */
    public ShopeeApiResponse<CheckCreateGmsProductCampaignEligibilityResult>
            checkCreateGmsProductCampaignEligibility(String shopAlias) {
        return checkCreateGmsProductCampaignEligibility(
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CheckCreateGmsProductCampaignEligibilityResult>
            checkCreateGmsProductCampaignEligibility(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_CHECK_CREATE_GMS_PRODUCT_CAMPAIGN_ELIGIBILITY,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest,
                CheckCreateGmsProductCampaignEligibilityResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.create_gms_product_campaign
    // ------------------------------------------------------------------

    /** Create a GMS product campaign (explicit token). */
    public ShopeeApiResponse<CreateGmsProductCampaignResult>
            createGmsProductCampaign(CreateGmsProductCampaignRequest request,
                                     long shopId, String accessToken) {
        return createGmsProductCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a GMS product campaign; shop by shopId. */
    public ShopeeApiResponse<CreateGmsProductCampaignResult>
            createGmsProductCampaign(CreateGmsProductCampaignRequest request,
                                     long shopId) {
        return createGmsProductCampaign(
                request, client.registry().target(shopId));
    }

    /** Create a GMS product campaign; shop by alias. */
    public ShopeeApiResponse<CreateGmsProductCampaignResult>
            createGmsProductCampaign(CreateGmsProductCampaignRequest request,
                                     String shopAlias) {
        return createGmsProductCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CreateGmsProductCampaignResult>
            createGmsProductCampaign(CreateGmsProductCampaignRequest request,
                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_CREATE_GMS_PRODUCT_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                CreateGmsProductCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.create_manual_product_ads
    // ------------------------------------------------------------------

    /** Create a manual product ad (explicit token). */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            createManualProductAds(CreateManualProductAdsRequest request,
                                   long shopId, String accessToken) {
        return createManualProductAds(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a manual product ad; shop by shopId. */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            createManualProductAds(CreateManualProductAdsRequest request,
                                   long shopId) {
        return createManualProductAds(
                request, client.registry().target(shopId));
    }

    /** Create a manual product ad; shop by alias. */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            createManualProductAds(CreateManualProductAdsRequest request,
                                   String shopAlias) {
        return createManualProductAds(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<AdsCampaignIdEntry>>
            createManualProductAds(CreateManualProductAdsRequest request,
                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_CREATE_MANUAL_PRODUCT_ADS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ADS_CAMPAIGN_ID_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.edit_gms_item_product_campaign
    // ------------------------------------------------------------------

    /** Add or remove items of a GMS campaign (explicit token). */
    public ShopeeApiResponse<EditGmsItemProductCampaignResult>
            editGmsItemProductCampaign(EditGmsItemProductCampaignRequest request,
                                       long shopId, String accessToken) {
        return editGmsItemProductCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Add or remove items of a GMS campaign; shop by shopId. */
    public ShopeeApiResponse<EditGmsItemProductCampaignResult>
            editGmsItemProductCampaign(EditGmsItemProductCampaignRequest request,
                                       long shopId) {
        return editGmsItemProductCampaign(
                request, client.registry().target(shopId));
    }

    /** Add or remove items of a GMS campaign; shop by alias. */
    public ShopeeApiResponse<EditGmsItemProductCampaignResult>
            editGmsItemProductCampaign(EditGmsItemProductCampaignRequest request,
                                       String shopAlias) {
        return editGmsItemProductCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<EditGmsItemProductCampaignResult>
            editGmsItemProductCampaign(EditGmsItemProductCampaignRequest request,
                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_GMS_ITEM_PRODUCT_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                EditGmsItemProductCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.edit_gms_product_campaign
    // ------------------------------------------------------------------

    /** Edit a GMS product campaign (explicit token). */
    public ShopeeApiResponse<EditGmsProductCampaignResult>
            editGmsProductCampaign(EditGmsProductCampaignRequest request,
                                   long shopId, String accessToken) {
        return editGmsProductCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Edit a GMS product campaign; shop by shopId. */
    public ShopeeApiResponse<EditGmsProductCampaignResult>
            editGmsProductCampaign(EditGmsProductCampaignRequest request,
                                   long shopId) {
        return editGmsProductCampaign(
                request, client.registry().target(shopId));
    }

    /** Edit a GMS product campaign; shop by alias. */
    public ShopeeApiResponse<EditGmsProductCampaignResult>
            editGmsProductCampaign(EditGmsProductCampaignRequest request,
                                   String shopAlias) {
        return editGmsProductCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<EditGmsProductCampaignResult>
            editGmsProductCampaign(EditGmsProductCampaignRequest request,
                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_GMS_PRODUCT_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                EditGmsProductCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.edit_manual_product_ad_keywords
    // ------------------------------------------------------------------

    /** Edit the keywords of a manual product ad (explicit token). */
    public ShopeeApiResponse<List<EditManualProductAdKeywordsResultEntry>>
            editManualProductAdKeywords(
                    EditManualProductAdKeywordsRequest request,
                    long shopId, String accessToken) {
        return editManualProductAdKeywords(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Edit the keywords of a manual product ad; shop by shopId. */
    public ShopeeApiResponse<List<EditManualProductAdKeywordsResultEntry>>
            editManualProductAdKeywords(
                    EditManualProductAdKeywordsRequest request, long shopId) {
        return editManualProductAdKeywords(
                request, client.registry().target(shopId));
    }

    /** Edit the keywords of a manual product ad; shop by alias. */
    public ShopeeApiResponse<List<EditManualProductAdKeywordsResultEntry>>
            editManualProductAdKeywords(
                    EditManualProductAdKeywordsRequest request,
                    String shopAlias) {
        return editManualProductAdKeywords(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<EditManualProductAdKeywordsResultEntry>>
            editManualProductAdKeywords(
                    EditManualProductAdKeywordsRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_MANUAL_PRODUCT_AD_KEYWORDS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                EDIT_KEYWORDS_RESULT_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.edit_manual_product_ads
    // ------------------------------------------------------------------

    /** Edit a manual product ad (explicit token). */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            editManualProductAds(EditManualProductAdsRequest request,
                                 long shopId, String accessToken) {
        return editManualProductAds(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Edit a manual product ad; shop by shopId. */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            editManualProductAds(EditManualProductAdsRequest request,
                                 long shopId) {
        return editManualProductAds(
                request, client.registry().target(shopId));
    }

    /** Edit a manual product ad; shop by alias. */
    public ShopeeApiResponse<List<AdsCampaignIdEntry>>
            editManualProductAds(EditManualProductAdsRequest request,
                                 String shopAlias) {
        return editManualProductAds(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<AdsCampaignIdEntry>>
            editManualProductAds(EditManualProductAdsRequest request,
                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_MANUAL_PRODUCT_ADS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ADS_CAMPAIGN_ID_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_ads_fácil_shop_rate
    // ------------------------------------------------------------------

    /**
     * Get the shop's Ads Fácil participation rate (explicit token). The
     * endpoint takes no business parameters and returns a flat body
     * without the standard envelope fields.
     */
    public ShopeeApiResponse<GetAdsFacilShopRateResult>
            getAdsFacilShopRate(long shopId, String accessToken) {
        return getAdsFacilShopRate(ShopTarget.of(shopId, accessToken));
    }

    /** Get the Ads Fácil shop rate; shop by shopId. */
    public ShopeeApiResponse<GetAdsFacilShopRateResult>
            getAdsFacilShopRate(long shopId) {
        return getAdsFacilShopRate(client.registry().target(shopId));
    }

    /** Get the Ads Fácil shop rate; shop by alias. */
    public ShopeeApiResponse<GetAdsFacilShopRateResult>
            getAdsFacilShopRate(String shopAlias) {
        return getAdsFacilShopRate(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAdsFacilShopRateResult>
            getAdsFacilShopRate(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_ADS_FACIL_SHOP_RATE)
                .apiType(ApiType.SHOP).method(HttpMethod.GET)
                .scopeId(target.getScopeId())
                .dataField("*")
                .build();
        return client.execute(target, apiRequest,
                GetAdsFacilShopRateResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_all_cpc_ads_daily_performance
    // ------------------------------------------------------------------

    /** Get the shop-wide daily CPC ads performance (explicit token). */
    public ShopeeApiResponse<List<CpcAdsDailyMetricsEntry>>
            getAllCpcAdsDailyPerformance(
                    GetAllCpcAdsDailyPerformanceRequest request,
                    long shopId, String accessToken) {
        return getAllCpcAdsDailyPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop-wide daily CPC ads performance; shop by shopId. */
    public ShopeeApiResponse<List<CpcAdsDailyMetricsEntry>>
            getAllCpcAdsDailyPerformance(
                    GetAllCpcAdsDailyPerformanceRequest request, long shopId) {
        return getAllCpcAdsDailyPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the shop-wide daily CPC ads performance; shop by alias. */
    public ShopeeApiResponse<List<CpcAdsDailyMetricsEntry>>
            getAllCpcAdsDailyPerformance(
                    GetAllCpcAdsDailyPerformanceRequest request,
                    String shopAlias) {
        return getAllCpcAdsDailyPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<CpcAdsDailyMetricsEntry>>
            getAllCpcAdsDailyPerformance(
                    GetAllCpcAdsDailyPerformanceRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_ALL_CPC_ADS_DAILY_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, CPC_DAILY_METRICS_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_all_cpc_ads_hourly_performance
    // ------------------------------------------------------------------

    /** Get the shop-wide hourly CPC ads performance (explicit token). */
    public ShopeeApiResponse<List<CpcAdsHourlyMetricsEntry>>
            getAllCpcAdsHourlyPerformance(
                    GetAllCpcAdsHourlyPerformanceRequest request,
                    long shopId, String accessToken) {
        return getAllCpcAdsHourlyPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop-wide hourly CPC ads performance; shop by shopId. */
    public ShopeeApiResponse<List<CpcAdsHourlyMetricsEntry>>
            getAllCpcAdsHourlyPerformance(
                    GetAllCpcAdsHourlyPerformanceRequest request, long shopId) {
        return getAllCpcAdsHourlyPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the shop-wide hourly CPC ads performance; shop by alias. */
    public ShopeeApiResponse<List<CpcAdsHourlyMetricsEntry>>
            getAllCpcAdsHourlyPerformance(
                    GetAllCpcAdsHourlyPerformanceRequest request,
                    String shopAlias) {
        return getAllCpcAdsHourlyPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<CpcAdsHourlyMetricsEntry>>
            getAllCpcAdsHourlyPerformance(
                    GetAllCpcAdsHourlyPerformanceRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_ALL_CPC_ADS_HOURLY_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                CPC_HOURLY_METRICS_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_create_product_ad_budget_suggestion
    // ------------------------------------------------------------------

    /** Get a suggested budget for a new product ad (explicit token). */
    public ShopeeApiResponse<GetCreateProductAdBudgetSuggestionResult>
            getCreateProductAdBudgetSuggestion(
                    GetCreateProductAdBudgetSuggestionRequest request,
                    long shopId, String accessToken) {
        return getCreateProductAdBudgetSuggestion(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get a suggested budget for a new product ad; shop by shopId. */
    public ShopeeApiResponse<GetCreateProductAdBudgetSuggestionResult>
            getCreateProductAdBudgetSuggestion(
                    GetCreateProductAdBudgetSuggestionRequest request,
                    long shopId) {
        return getCreateProductAdBudgetSuggestion(
                request, client.registry().target(shopId));
    }

    /** Get a suggested budget for a new product ad; shop by alias. */
    public ShopeeApiResponse<GetCreateProductAdBudgetSuggestionResult>
            getCreateProductAdBudgetSuggestion(
                    GetCreateProductAdBudgetSuggestionRequest request,
                    String shopAlias) {
        return getCreateProductAdBudgetSuggestion(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCreateProductAdBudgetSuggestionResult>
            getCreateProductAdBudgetSuggestion(
                    GetCreateProductAdBudgetSuggestionRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_CREATE_PRODUCT_AD_BUDGET_SUGGESTION, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetCreateProductAdBudgetSuggestionResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_gms_campaign_performance
    // ------------------------------------------------------------------

    /** Get the performance of a GMS campaign (explicit token). */
    public ShopeeApiResponse<GetGmsCampaignPerformanceResult>
            getGmsCampaignPerformance(GetGmsCampaignPerformanceRequest request,
                                      long shopId, String accessToken) {
        return getGmsCampaignPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the performance of a GMS campaign; shop by shopId. */
    public ShopeeApiResponse<GetGmsCampaignPerformanceResult>
            getGmsCampaignPerformance(GetGmsCampaignPerformanceRequest request,
                                      long shopId) {
        return getGmsCampaignPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the performance of a GMS campaign; shop by alias. */
    public ShopeeApiResponse<GetGmsCampaignPerformanceResult>
            getGmsCampaignPerformance(GetGmsCampaignPerformanceRequest request,
                                      String shopAlias) {
        return getGmsCampaignPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetGmsCampaignPerformanceResult>
            getGmsCampaignPerformance(GetGmsCampaignPerformanceRequest request,
                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_GET_GMS_CAMPAIGN_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetGmsCampaignPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_gms_item_performance
    // ------------------------------------------------------------------

    /** Get the per-item performance of a GMS campaign (explicit token). */
    public ShopeeApiResponse<GetGmsItemPerformanceResult>
            getGmsItemPerformance(GetGmsItemPerformanceRequest request,
                                  long shopId, String accessToken) {
        return getGmsItemPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the per-item performance of a GMS campaign; shop by shopId. */
    public ShopeeApiResponse<GetGmsItemPerformanceResult>
            getGmsItemPerformance(GetGmsItemPerformanceRequest request,
                                  long shopId) {
        return getGmsItemPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the per-item performance of a GMS campaign; shop by alias. */
    public ShopeeApiResponse<GetGmsItemPerformanceResult>
            getGmsItemPerformance(GetGmsItemPerformanceRequest request,
                                  String shopAlias) {
        return getGmsItemPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetGmsItemPerformanceResult>
            getGmsItemPerformance(GetGmsItemPerformanceRequest request,
                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_GET_GMS_ITEM_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetGmsItemPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_product_campaign_daily_performance
    // ------------------------------------------------------------------

    /** Get the daily performance of product campaigns (explicit token). */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignDailyPerformance(
                    GetProductCampaignDailyPerformanceRequest request,
                    long shopId, String accessToken) {
        return getProductCampaignDailyPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the daily performance of product campaigns; shop by shopId. */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignDailyPerformance(
                    GetProductCampaignDailyPerformanceRequest request,
                    long shopId) {
        return getProductCampaignDailyPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the daily performance of product campaigns; shop by alias. */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignDailyPerformance(
                    GetProductCampaignDailyPerformanceRequest request,
                    String shopAlias) {
        return getProductCampaignDailyPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignDailyPerformance(
                    GetProductCampaignDailyPerformanceRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PRODUCT_CAMPAIGN_DAILY_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                PRODUCT_CAMPAIGN_PERFORMANCE_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_product_campaign_hourly_performance
    // ------------------------------------------------------------------

    /** Get the hourly performance of product campaigns (explicit token). */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignHourlyPerformance(
                    GetProductCampaignHourlyPerformanceRequest request,
                    long shopId, String accessToken) {
        return getProductCampaignHourlyPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the hourly performance of product campaigns; shop by shopId. */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignHourlyPerformance(
                    GetProductCampaignHourlyPerformanceRequest request,
                    long shopId) {
        return getProductCampaignHourlyPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the hourly performance of product campaigns; shop by alias. */
    public ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignHourlyPerformance(
                    GetProductCampaignHourlyPerformanceRequest request,
                    String shopAlias) {
        return getProductCampaignHourlyPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<ProductCampaignPerformanceEntry>>
            getProductCampaignHourlyPerformance(
                    GetProductCampaignHourlyPerformanceRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PRODUCT_CAMPAIGN_HOURLY_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                PRODUCT_CAMPAIGN_PERFORMANCE_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_product_level_campaign_id_list
    // ------------------------------------------------------------------

    /** List product-level campaign ids (explicit token). */
    public ShopeeApiResponse<GetProductLevelCampaignIdListResult>
            getProductLevelCampaignIdList(
                    GetProductLevelCampaignIdListRequest request,
                    long shopId, String accessToken) {
        return getProductLevelCampaignIdList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List product-level campaign ids; shop by shopId. */
    public ShopeeApiResponse<GetProductLevelCampaignIdListResult>
            getProductLevelCampaignIdList(
                    GetProductLevelCampaignIdListRequest request, long shopId) {
        return getProductLevelCampaignIdList(
                request, client.registry().target(shopId));
    }

    /** List product-level campaign ids; shop by alias. */
    public ShopeeApiResponse<GetProductLevelCampaignIdListResult>
            getProductLevelCampaignIdList(
                    GetProductLevelCampaignIdListRequest request,
                    String shopAlias) {
        return getProductLevelCampaignIdList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetProductLevelCampaignIdListResult>
            getProductLevelCampaignIdList(
                    GetProductLevelCampaignIdListRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PRODUCT_LEVEL_CAMPAIGN_ID_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetProductLevelCampaignIdListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_product_level_campaign_setting_info
    // ------------------------------------------------------------------

    /** Get product-level campaign settings (explicit token). */
    public ShopeeApiResponse<GetProductLevelCampaignSettingInfoResult>
            getProductLevelCampaignSettingInfo(
                    GetProductLevelCampaignSettingInfoRequest request,
                    long shopId, String accessToken) {
        return getProductLevelCampaignSettingInfo(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get product-level campaign settings; shop by shopId. */
    public ShopeeApiResponse<GetProductLevelCampaignSettingInfoResult>
            getProductLevelCampaignSettingInfo(
                    GetProductLevelCampaignSettingInfoRequest request,
                    long shopId) {
        return getProductLevelCampaignSettingInfo(
                request, client.registry().target(shopId));
    }

    /** Get product-level campaign settings; shop by alias. */
    public ShopeeApiResponse<GetProductLevelCampaignSettingInfoResult>
            getProductLevelCampaignSettingInfo(
                    GetProductLevelCampaignSettingInfoRequest request,
                    String shopAlias) {
        return getProductLevelCampaignSettingInfo(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetProductLevelCampaignSettingInfoResult>
            getProductLevelCampaignSettingInfo(
                    GetProductLevelCampaignSettingInfoRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PRODUCT_LEVEL_CAMPAIGN_SETTING_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetProductLevelCampaignSettingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_product_recommended_roi_target
    // ------------------------------------------------------------------

    /** Get the recommended ROI target bands (explicit token). */
    public ShopeeApiResponse<GetProductRecommendedRoiTargetResult>
            getProductRecommendedRoiTarget(
                    GetProductRecommendedRoiTargetRequest request,
                    long shopId, String accessToken) {
        return getProductRecommendedRoiTarget(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the recommended ROI target bands; shop by shopId. */
    public ShopeeApiResponse<GetProductRecommendedRoiTargetResult>
            getProductRecommendedRoiTarget(
                    GetProductRecommendedRoiTargetRequest request, long shopId) {
        return getProductRecommendedRoiTarget(
                request, client.registry().target(shopId));
    }

    /** Get the recommended ROI target bands; shop by alias. */
    public ShopeeApiResponse<GetProductRecommendedRoiTargetResult>
            getProductRecommendedRoiTarget(
                    GetProductRecommendedRoiTargetRequest request,
                    String shopAlias) {
        return getProductRecommendedRoiTarget(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetProductRecommendedRoiTargetResult>
            getProductRecommendedRoiTarget(
                    GetProductRecommendedRoiTargetRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PRODUCT_RECOMMENDED_ROI_TARGET, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetProductRecommendedRoiTargetResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_recommended_item_list
    // ------------------------------------------------------------------

    /** List recommended items for ads (explicit token). The endpoint
     * takes no business parameters. */
    public ShopeeApiResponse<List<RecommendedItemEntry>>
            getRecommendedItemList(long shopId, String accessToken) {
        return getRecommendedItemList(ShopTarget.of(shopId, accessToken));
    }

    /** List recommended items for ads; shop by shopId. */
    public ShopeeApiResponse<List<RecommendedItemEntry>>
            getRecommendedItemList(long shopId) {
        return getRecommendedItemList(client.registry().target(shopId));
    }

    /** List recommended items for ads; shop by alias. */
    public ShopeeApiResponse<List<RecommendedItemEntry>>
            getRecommendedItemList(String shopAlias) {
        return getRecommendedItemList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<RecommendedItemEntry>>
            getRecommendedItemList(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_RECOMMENDED_ITEM_LIST, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest,
                RECOMMENDED_ITEM_LIST_TYPE);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_recommended_keyword_list
    // ------------------------------------------------------------------

    /** List recommended keywords for a product (explicit token). */
    public ShopeeApiResponse<GetRecommendedKeywordListResult>
            getRecommendedKeywordList(GetRecommendedKeywordListRequest request,
                                      long shopId, String accessToken) {
        return getRecommendedKeywordList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List recommended keywords for a product; shop by shopId. */
    public ShopeeApiResponse<GetRecommendedKeywordListResult>
            getRecommendedKeywordList(GetRecommendedKeywordListRequest request,
                                      long shopId) {
        return getRecommendedKeywordList(
                request, client.registry().target(shopId));
    }

    /** List recommended keywords for a product; shop by alias. */
    public ShopeeApiResponse<GetRecommendedKeywordListResult>
            getRecommendedKeywordList(GetRecommendedKeywordListRequest request,
                                      String shopAlias) {
        return getRecommendedKeywordList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetRecommendedKeywordListResult>
            getRecommendedKeywordList(GetRecommendedKeywordListRequest request,
                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_RECOMMENDED_KEYWORD_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetRecommendedKeywordListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_shop_toggle_info
    // ------------------------------------------------------------------

    /** Get the shop's ads toggle states (explicit token). The endpoint
     * takes no business parameters. */
    public ShopeeApiResponse<GetShopToggleInfoResult>
            getShopToggleInfo(long shopId, String accessToken) {
        return getShopToggleInfo(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop's ads toggle states; shop by shopId. */
    public ShopeeApiResponse<GetShopToggleInfoResult>
            getShopToggleInfo(long shopId) {
        return getShopToggleInfo(client.registry().target(shopId));
    }

    /** Get the shop's ads toggle states; shop by alias. */
    public ShopeeApiResponse<GetShopToggleInfoResult>
            getShopToggleInfo(String shopAlias) {
        return getShopToggleInfo(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopToggleInfoResult>
            getShopToggleInfo(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_SHOP_TOGGLE_INFO, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest,
                GetShopToggleInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.get_total_balance
    // ------------------------------------------------------------------

    /** Get the shop's ads credit balance (explicit token). The endpoint
     * takes no business parameters. */
    public ShopeeApiResponse<GetTotalBalanceResult>
            getTotalBalance(long shopId, String accessToken) {
        return getTotalBalance(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop's ads credit balance; shop by shopId. */
    public ShopeeApiResponse<GetTotalBalanceResult>
            getTotalBalance(long shopId) {
        return getTotalBalance(client.registry().target(shopId));
    }

    /** Get the shop's ads credit balance; shop by alias. */
    public ShopeeApiResponse<GetTotalBalanceResult>
            getTotalBalance(String shopAlias) {
        return getTotalBalance(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTotalBalanceResult>
            getTotalBalance(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_TOTAL_BALANCE, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest, GetTotalBalanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ads.list_gms_user_deleted_item
    // ------------------------------------------------------------------

    /** List items the user deleted from the GMS campaign (explicit token). */
    public ShopeeApiResponse<ListGmsUserDeletedItemResult>
            listGmsUserDeletedItem(ListGmsUserDeletedItemRequest request,
                                   long shopId, String accessToken) {
        return listGmsUserDeletedItem(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List items the user deleted from the GMS campaign; shop by shopId. */
    public ShopeeApiResponse<ListGmsUserDeletedItemResult>
            listGmsUserDeletedItem(ListGmsUserDeletedItemRequest request,
                                   long shopId) {
        return listGmsUserDeletedItem(
                request, client.registry().target(shopId));
    }

    /** List items the user deleted from the GMS campaign; shop by alias. */
    public ShopeeApiResponse<ListGmsUserDeletedItemResult>
            listGmsUserDeletedItem(ListGmsUserDeletedItemRequest request,
                                   String shopAlias) {
        return listGmsUserDeletedItem(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ListGmsUserDeletedItemResult>
            listGmsUserDeletedItem(ListGmsUserDeletedItemRequest request,
                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_LIST_GMS_USER_DELETED_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                ListGmsUserDeletedItemResult.class);
    }
}