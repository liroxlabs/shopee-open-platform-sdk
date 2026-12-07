package io.github.liroxlabs.shopee.api.ams;

import java.util.Collections;

import io.github.liroxlabs.shopee.api.ams.model.request.AddAllProductsToOpenCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.BatchAddProductsToOpenCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.BatchEditProductsOpenCampaignSettingRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.BatchGetProductsSuggestedRateRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.BatchRemoveProductsOpenCampaignSettingRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.CreateNewTargetedCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.EditAffiliateListOfTargetedCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.EditAllProductsOpenCampaignSettingRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.EditProductListOfTargetedCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetCampaignKeyMetricsPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetContentPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetConversionReportRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetManagedAffiliateListRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetOpenCampaignAddedProductRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetOpenCampaignBatchTaskResultRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetOpenCampaignNotAddedProductRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetOpenCampaignPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetOptimizationSuggestionProductRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetPerformanceDataUpdateTimeRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetProductPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetRecommendedAffiliateListRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetShopPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetTargetedCampaignAddableProductListRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetTargetedCampaignListRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetTargetedCampaignPerformanceRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetTargetedCampaignSettingsRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.GetValidationReportRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.QueryAffiliateListRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.TerminateTargetedCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.UpdateAutoAddNewProductSettingRequest;
import io.github.liroxlabs.shopee.api.ams.model.request.UpdateBasicInfoOfTargetedCampaignRequest;
import io.github.liroxlabs.shopee.api.ams.model.response.AffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.AutoAddNewProductToggleStatusResult;
import io.github.liroxlabs.shopee.api.ams.model.response.BatchAddProductsToOpenCampaignResult;
import io.github.liroxlabs.shopee.api.ams.model.response.BatchEditProductsOpenCampaignSettingResult;
import io.github.liroxlabs.shopee.api.ams.model.response.BatchRemoveProductsOpenCampaignSettingResult;
import io.github.liroxlabs.shopee.api.ams.model.response.CampaignKeyMetricsPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ContentPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ConversionReportResult;
import io.github.liroxlabs.shopee.api.ams.model.response.CreateNewTargetedCampaignResult;
import io.github.liroxlabs.shopee.api.ams.model.response.EditAffiliateListOfTargetedCampaignResult;
import io.github.liroxlabs.shopee.api.ams.model.response.EditProductListOfTargetedCampaignResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ManagedAffiliateListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OpenCampaignAddedProductResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OpenCampaignBatchTaskResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OpenCampaignNotAddedProductResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OpenCampaignPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OpenCampaignTaskResult;
import io.github.liroxlabs.shopee.api.ams.model.response.OptimizationSuggestionProductResult;
import io.github.liroxlabs.shopee.api.ams.model.response.PerformanceDataUpdateTimeResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ProductPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ProductsSuggestedRateResult;
import io.github.liroxlabs.shopee.api.ams.model.response.QueryAffiliateListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.RecommendedAffiliateListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ShopPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ShopSuggestedRateResult;
import io.github.liroxlabs.shopee.api.ams.model.response.TargetedCampaignAddableProductListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.TargetedCampaignListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.TargetedCampaignPerformanceResult;
import io.github.liroxlabs.shopee.api.ams.model.response.TargetedCampaignSettingsResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ValidationListResult;
import io.github.liroxlabs.shopee.api.ams.model.response.ValidationReportResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.ams.*} (Affiliate Marketing Solution) endpoints
 * of the Shopee Open Platform: open campaign management (add/edit/remove
 * products, task results, suggested rates, auto add, optimization
 * suggestions), targeted campaign management (create/list/settings/edit/
 * terminate), affiliate discovery (recommended / managed / query) and the
 * performance + conversion/validation reporting endpoints.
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
 * <p>Implements the following 36 endpoints:
 * <ul>
 *   <li>{@code v2.ams.add_all_products_to_open_campaign}</li>
 *   <li>{@code v2.ams.batch_add_products_to_open_campaign}</li>
 *   <li>{@code v2.ams.batch_edit_products_open_campaign_setting}</li>
 *   <li>{@code v2.ams.edit_all_products_open_campaign_setting}</li>
 *   <li>{@code v2.ams.batch_remove_products_open_campaign_setting}</li>
 *   <li>{@code v2.ams.remove_all_products_open_campaign_setting}</li>
 *   <li>{@code v2.ams.get_open_campaign_added_product}</li>
 *   <li>{@code v2.ams.get_open_campaign_not_added_product}</li>
 *   <li>{@code v2.ams.get_open_campaign_batch_task_result}</li>
 *   <li>{@code v2.ams.get_optimization_suggestion_product}</li>
 *   <li>{@code v2.ams.batch_get_products_suggested_rate}</li>
 *   <li>{@code v2.ams.get_shop_suggested_rate}</li>
 *   <li>{@code v2.ams.get_auto_add_new_product_toggle_status}</li>
 *   <li>{@code v2.ams.update_auto_add_new_product_setting}</li>
 *   <li>{@code v2.ams.get_targeted_campaign_addable_product_list}</li>
 *   <li>{@code v2.ams.get_recommended_affiliate_list}</li>
 *   <li>{@code v2.ams.get_managed_affiliate_list}</li>
 *   <li>{@code v2.ams.query_affiliate_list}</li>
 *   <li>{@code v2.ams.create_new_targeted_campaign}</li>
 *   <li>{@code v2.ams.get_targeted_campaign_list}</li>
 *   <li>{@code v2.ams.get_targeted_campaign_settings}</li>
 *   <li>{@code v2.ams.update_basic_info_of_targeted_campaign}</li>
 *   <li>{@code v2.ams.edit_product_list_of_targeted_campaign}</li>
 *   <li>{@code v2.ams.edit_affiliate_list_of_targeted_campaign}</li>
 *   <li>{@code v2.ams.terminate_targeted_campaign}</li>
 *   <li>{@code v2.ams.get_performance_data_update_time}</li>
 *   <li>{@code v2.ams.get_shop_performance}</li>
 *   <li>{@code v2.ams.get_product_performance}</li>
 *   <li>{@code v2.ams.get_affiliate_performance}</li>
 *   <li>{@code v2.ams.get_content_performance}</li>
 *   <li>{@code v2.ams.get_campaign_key_metrics_performance}</li>
 *   <li>{@code v2.ams.get_open_campaign_performance}</li>
 *   <li>{@code v2.ams.get_targeted_campaign_performance}</li>
 *   <li>{@code v2.ams.get_conversion_report}</li>
 *   <li>{@code v2.ams.get_validation_list}</li>
 *   <li>{@code v2.ams.get_validation_report}</li>
 * </ul>
 */
public class ShopeeAmsApi {

    private static final String PATH_ADD_ALL_PRODUCTS_TO_OPEN_CAMPAIGN =
            "/api/v2/ams/add_all_products_to_open_campaign";
    private static final String PATH_BATCH_ADD_PRODUCTS_TO_OPEN_CAMPAIGN =
            "/api/v2/ams/batch_add_products_to_open_campaign";
    private static final String PATH_BATCH_EDIT_PRODUCTS_OPEN_CAMPAIGN_SETTING =
            "/api/v2/ams/batch_edit_products_open_campaign_setting";
    private static final String PATH_EDIT_ALL_PRODUCTS_OPEN_CAMPAIGN_SETTING =
            "/api/v2/ams/edit_all_products_open_campaign_setting";
    private static final String PATH_BATCH_REMOVE_PRODUCTS_OPEN_CAMPAIGN_SETTING =
            "/api/v2/ams/batch_remove_products_open_campaign_setting";
    private static final String PATH_REMOVE_ALL_PRODUCTS_OPEN_CAMPAIGN_SETTING =
            "/api/v2/ams/remove_all_products_open_campaign_setting";
    private static final String PATH_GET_OPEN_CAMPAIGN_ADDED_PRODUCT =
            "/api/v2/ams/get_open_campaign_added_product";
    private static final String PATH_GET_OPEN_CAMPAIGN_NOT_ADDED_PRODUCT =
            "/api/v2/ams/get_open_campaign_not_added_product";
    private static final String PATH_GET_OPEN_CAMPAIGN_BATCH_TASK_RESULT =
            "/api/v2/ams/get_open_campaign_batch_task_result";
    private static final String PATH_GET_OPTIMIZATION_SUGGESTION_PRODUCT =
            "/api/v2/ams/get_optimization_suggestion_product";
    private static final String PATH_BATCH_GET_PRODUCTS_SUGGESTED_RATE =
            "/api/v2/ams/batch_get_products_suggested_rate";
    private static final String PATH_GET_SHOP_SUGGESTED_RATE =
            "/api/v2/ams/get_shop_suggested_rate";
    private static final String PATH_GET_AUTO_ADD_NEW_PRODUCT_TOGGLE_STATUS =
            "/api/v2/ams/get_auto_add_new_product_toggle_status";
    private static final String PATH_UPDATE_AUTO_ADD_NEW_PRODUCT_SETTING =
            "/api/v2/ams/update_auto_add_new_product_setting";
    private static final String PATH_GET_TARGETED_CAMPAIGN_ADDABLE_PRODUCT_LIST =
            "/api/v2/ams/get_targeted_campaign_addable_product_list";
    private static final String PATH_GET_RECOMMENDED_AFFILIATE_LIST =
            "/api/v2/ams/get_recommended_affiliate_list";
    private static final String PATH_GET_MANAGED_AFFILIATE_LIST =
            "/api/v2/ams/get_managed_affiliate_list";
    private static final String PATH_QUERY_AFFILIATE_LIST =
            "/api/v2/ams/query_affiliate_list";
    private static final String PATH_CREATE_NEW_TARGETED_CAMPAIGN =
            "/api/v2/ams/create_new_targeted_campaign";
    private static final String PATH_GET_TARGETED_CAMPAIGN_LIST =
            "/api/v2/ams/get_targeted_campaign_list";
    private static final String PATH_GET_TARGETED_CAMPAIGN_SETTINGS =
            "/api/v2/ams/get_targeted_campaign_settings";
    private static final String PATH_UPDATE_BASIC_INFO_OF_TARGETED_CAMPAIGN =
            "/api/v2/ams/update_basic_info_of_targeted_campaign";
    private static final String PATH_EDIT_PRODUCT_LIST_OF_TARGETED_CAMPAIGN =
            "/api/v2/ams/edit_product_list_of_targeted_campaign";
    private static final String PATH_EDIT_AFFILIATE_LIST_OF_TARGETED_CAMPAIGN =
            "/api/v2/ams/edit_affiliate_list_of_targeted_campaign";
    private static final String PATH_TERMINATE_TARGETED_CAMPAIGN =
            "/api/v2/ams/terminate_targeted_campaign";
    private static final String PATH_GET_PERFORMANCE_DATA_UPDATE_TIME =
            "/api/v2/ams/get_performance_data_update_time";
    private static final String PATH_GET_SHOP_PERFORMANCE =
            "/api/v2/ams/get_shop_performance";
    private static final String PATH_GET_PRODUCT_PERFORMANCE =
            "/api/v2/ams/get_product_performance";
    private static final String PATH_GET_AFFILIATE_PERFORMANCE =
            "/api/v2/ams/get_affiliate_performance";
    private static final String PATH_GET_CONTENT_PERFORMANCE =
            "/api/v2/ams/get_content_performance";
    private static final String PATH_GET_CAMPAIGN_KEY_METRICS_PERFORMANCE =
            "/api/v2/ams/get_campaign_key_metrics_performance";
    private static final String PATH_GET_OPEN_CAMPAIGN_PERFORMANCE =
            "/api/v2/ams/get_open_campaign_performance";
    private static final String PATH_GET_TARGETED_CAMPAIGN_PERFORMANCE =
            "/api/v2/ams/get_targeted_campaign_performance";
    private static final String PATH_GET_CONVERSION_REPORT =
            "/api/v2/ams/get_conversion_report";
    private static final String PATH_GET_VALIDATION_LIST =
            "/api/v2/ams/get_validation_list";
    private static final String PATH_GET_VALIDATION_REPORT =
            "/api/v2/ams/get_validation_report";

    private final ShopeeClient client;

    public ShopeeAmsApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.ams.add_all_products_to_open_campaign
    // ------------------------------------------------------------------

    /** Add all eligible products to an open campaign (explicit token). */
    public ShopeeApiResponse<OpenCampaignTaskResult> addAllProductsToOpenCampaign(
            AddAllProductsToOpenCampaignRequest request, long shopId, String accessToken) {
        return addAllProductsToOpenCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Add all eligible products to an open campaign; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignTaskResult> addAllProductsToOpenCampaign(
            AddAllProductsToOpenCampaignRequest request, long shopId) {
        return addAllProductsToOpenCampaign(
                request, client.registry().target(shopId));
    }

    /** Add all eligible products to an open campaign; shop by alias. */
    public ShopeeApiResponse<OpenCampaignTaskResult> addAllProductsToOpenCampaign(
            AddAllProductsToOpenCampaignRequest request, String shopAlias) {
        return addAllProductsToOpenCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignTaskResult> addAllProductsToOpenCampaign(
            AddAllProductsToOpenCampaignRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_ADD_ALL_PRODUCTS_TO_OPEN_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, OpenCampaignTaskResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.batch_add_products_to_open_campaign
    // ------------------------------------------------------------------

    /** Add a batch of products to an open campaign (explicit token). */
    public ShopeeApiResponse<BatchAddProductsToOpenCampaignResult>
            batchAddProductsToOpenCampaign(BatchAddProductsToOpenCampaignRequest request,
                                           long shopId, String accessToken) {
        return batchAddProductsToOpenCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Add a batch of products to an open campaign; shop by shopId. */
    public ShopeeApiResponse<BatchAddProductsToOpenCampaignResult>
            batchAddProductsToOpenCampaign(BatchAddProductsToOpenCampaignRequest request,
                                           long shopId) {
        return batchAddProductsToOpenCampaign(
                request, client.registry().target(shopId));
    }

    /** Add a batch of products to an open campaign; shop by alias. */
    public ShopeeApiResponse<BatchAddProductsToOpenCampaignResult>
            batchAddProductsToOpenCampaign(BatchAddProductsToOpenCampaignRequest request,
                                           String shopAlias) {
        return batchAddProductsToOpenCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchAddProductsToOpenCampaignResult>
            batchAddProductsToOpenCampaign(BatchAddProductsToOpenCampaignRequest request,
                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_BATCH_ADD_PRODUCTS_TO_OPEN_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                BatchAddProductsToOpenCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.batch_edit_products_open_campaign_setting
    // ------------------------------------------------------------------

    /** Update the setting of a batch of open campaigns (explicit token). */
    public ShopeeApiResponse<BatchEditProductsOpenCampaignSettingResult>
            batchEditProductsOpenCampaignSetting(
                    BatchEditProductsOpenCampaignSettingRequest request,
                    long shopId, String accessToken) {
        return batchEditProductsOpenCampaignSetting(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the setting of a batch of open campaigns; shop by shopId. */
    public ShopeeApiResponse<BatchEditProductsOpenCampaignSettingResult>
            batchEditProductsOpenCampaignSetting(
                    BatchEditProductsOpenCampaignSettingRequest request,
                    long shopId) {
        return batchEditProductsOpenCampaignSetting(
                request, client.registry().target(shopId));
    }

    /** Update the setting of a batch of open campaigns; shop by alias. */
    public ShopeeApiResponse<BatchEditProductsOpenCampaignSettingResult>
            batchEditProductsOpenCampaignSetting(
                    BatchEditProductsOpenCampaignSettingRequest request,
                    String shopAlias) {
        return batchEditProductsOpenCampaignSetting(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchEditProductsOpenCampaignSettingResult>
            batchEditProductsOpenCampaignSetting(
                    BatchEditProductsOpenCampaignSettingRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_BATCH_EDIT_PRODUCTS_OPEN_CAMPAIGN_SETTING, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                BatchEditProductsOpenCampaignSettingResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.edit_all_products_open_campaign_setting
    // ------------------------------------------------------------------

    /** Update the setting of all open campaign products (explicit token). */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            editAllProductsOpenCampaignSetting(
                    EditAllProductsOpenCampaignSettingRequest request,
                    long shopId, String accessToken) {
        return editAllProductsOpenCampaignSetting(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the setting of all open campaign products; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            editAllProductsOpenCampaignSetting(
                    EditAllProductsOpenCampaignSettingRequest request,
                    long shopId) {
        return editAllProductsOpenCampaignSetting(
                request, client.registry().target(shopId));
    }

    /** Update the setting of all open campaign products; shop by alias. */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            editAllProductsOpenCampaignSetting(
                    EditAllProductsOpenCampaignSettingRequest request,
                    String shopAlias) {
        return editAllProductsOpenCampaignSetting(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignTaskResult>
            editAllProductsOpenCampaignSetting(
                    EditAllProductsOpenCampaignSettingRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_ALL_PRODUCTS_OPEN_CAMPAIGN_SETTING, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, OpenCampaignTaskResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.batch_remove_products_open_campaign_setting
    // ------------------------------------------------------------------

    /** Remove a batch of products from open campaigns (explicit token). */
    public ShopeeApiResponse<BatchRemoveProductsOpenCampaignSettingResult>
            batchRemoveProductsOpenCampaignSetting(
                    BatchRemoveProductsOpenCampaignSettingRequest request,
                    long shopId, String accessToken) {
        return batchRemoveProductsOpenCampaignSetting(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Remove a batch of products from open campaigns; shop by shopId. */
    public ShopeeApiResponse<BatchRemoveProductsOpenCampaignSettingResult>
            batchRemoveProductsOpenCampaignSetting(
                    BatchRemoveProductsOpenCampaignSettingRequest request,
                    long shopId) {
        return batchRemoveProductsOpenCampaignSetting(
                request, client.registry().target(shopId));
    }

    /** Remove a batch of products from open campaigns; shop by alias. */
    public ShopeeApiResponse<BatchRemoveProductsOpenCampaignSettingResult>
            batchRemoveProductsOpenCampaignSetting(
                    BatchRemoveProductsOpenCampaignSettingRequest request,
                    String shopAlias) {
        return batchRemoveProductsOpenCampaignSetting(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchRemoveProductsOpenCampaignSettingResult>
            batchRemoveProductsOpenCampaignSetting(
                    BatchRemoveProductsOpenCampaignSettingRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_BATCH_REMOVE_PRODUCTS_OPEN_CAMPAIGN_SETTING, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                BatchRemoveProductsOpenCampaignSettingResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.remove_all_products_open_campaign_setting
    // ------------------------------------------------------------------

    /**
     * Remove all products from their open campaigns (explicit token). The
     * endpoint takes no business parameters.
     */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            removeAllProductsOpenCampaignSetting(long shopId, String accessToken) {
        return removeAllProductsOpenCampaignSetting(
                ShopTarget.of(shopId, accessToken));
    }

    /** Remove all products from open campaigns; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            removeAllProductsOpenCampaignSetting(long shopId) {
        return removeAllProductsOpenCampaignSetting(
                client.registry().target(shopId));
    }

    /** Remove all products from open campaigns; shop by alias. */
    public ShopeeApiResponse<OpenCampaignTaskResult>
            removeAllProductsOpenCampaignSetting(String shopAlias) {
        return removeAllProductsOpenCampaignSetting(
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignTaskResult>
            removeAllProductsOpenCampaignSetting(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_REMOVE_ALL_PRODUCTS_OPEN_CAMPAIGN_SETTING)
                .apiType(ApiType.SHOP).method(HttpMethod.POST)
                .scopeId(target.getScopeId())
                .payload(Collections.<String, Object>emptyMap())
                .build();
        return client.execute(target, apiRequest, OpenCampaignTaskResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_open_campaign_added_product
    // ------------------------------------------------------------------

    /** List the products already added to open campaigns (explicit token). */
    public ShopeeApiResponse<OpenCampaignAddedProductResult>
            getOpenCampaignAddedProduct(GetOpenCampaignAddedProductRequest request,
                                        long shopId, String accessToken) {
        return getOpenCampaignAddedProduct(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List the products already added to open campaigns; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignAddedProductResult>
            getOpenCampaignAddedProduct(GetOpenCampaignAddedProductRequest request,
                                        long shopId) {
        return getOpenCampaignAddedProduct(
                request, client.registry().target(shopId));
    }

    /** List the products already added to open campaigns; shop by alias. */
    public ShopeeApiResponse<OpenCampaignAddedProductResult>
            getOpenCampaignAddedProduct(GetOpenCampaignAddedProductRequest request,
                                        String shopAlias) {
        return getOpenCampaignAddedProduct(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignAddedProductResult>
            getOpenCampaignAddedProduct(GetOpenCampaignAddedProductRequest request,
                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_OPEN_CAMPAIGN_ADDED_PRODUCT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, OpenCampaignAddedProductResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_open_campaign_not_added_product
    // ------------------------------------------------------------------

    /** List the products not added to open campaigns (explicit token). */
    public ShopeeApiResponse<OpenCampaignNotAddedProductResult>
            getOpenCampaignNotAddedProduct(GetOpenCampaignNotAddedProductRequest request,
                                           long shopId, String accessToken) {
        return getOpenCampaignNotAddedProduct(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List the products not added to open campaigns; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignNotAddedProductResult>
            getOpenCampaignNotAddedProduct(GetOpenCampaignNotAddedProductRequest request,
                                           long shopId) {
        return getOpenCampaignNotAddedProduct(
                request, client.registry().target(shopId));
    }

    /** List the products not added to open campaigns; shop by alias. */
    public ShopeeApiResponse<OpenCampaignNotAddedProductResult>
            getOpenCampaignNotAddedProduct(GetOpenCampaignNotAddedProductRequest request,
                                           String shopAlias) {
        return getOpenCampaignNotAddedProduct(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignNotAddedProductResult>
            getOpenCampaignNotAddedProduct(GetOpenCampaignNotAddedProductRequest request,
                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_OPEN_CAMPAIGN_NOT_ADDED_PRODUCT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, OpenCampaignNotAddedProductResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_open_campaign_batch_task_result
    // ------------------------------------------------------------------

    /** Query an open campaign batch task (explicit token). */
    public ShopeeApiResponse<OpenCampaignBatchTaskResult>
            getOpenCampaignBatchTaskResult(GetOpenCampaignBatchTaskResultRequest request,
                                           long shopId, String accessToken) {
        return getOpenCampaignBatchTaskResult(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Query an open campaign batch task; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignBatchTaskResult>
            getOpenCampaignBatchTaskResult(GetOpenCampaignBatchTaskResultRequest request,
                                           long shopId) {
        return getOpenCampaignBatchTaskResult(
                request, client.registry().target(shopId));
    }

    /** Query an open campaign batch task; shop by alias. */
    public ShopeeApiResponse<OpenCampaignBatchTaskResult>
            getOpenCampaignBatchTaskResult(GetOpenCampaignBatchTaskResultRequest request,
                                           String shopAlias) {
        return getOpenCampaignBatchTaskResult(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignBatchTaskResult>
            getOpenCampaignBatchTaskResult(GetOpenCampaignBatchTaskResultRequest request,
                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_OPEN_CAMPAIGN_BATCH_TASK_RESULT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, OpenCampaignBatchTaskResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_optimization_suggestion_product
    // ------------------------------------------------------------------

    /** List the products with optimization suggestions (explicit token). */
    public ShopeeApiResponse<OptimizationSuggestionProductResult>
            getOptimizationSuggestionProduct(GetOptimizationSuggestionProductRequest request,
                                             long shopId, String accessToken) {
        return getOptimizationSuggestionProduct(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List the products with optimization suggestions; shop by shopId. */
    public ShopeeApiResponse<OptimizationSuggestionProductResult>
            getOptimizationSuggestionProduct(GetOptimizationSuggestionProductRequest request,
                                             long shopId) {
        return getOptimizationSuggestionProduct(
                request, client.registry().target(shopId));
    }

    /** List the products with optimization suggestions; shop by alias. */
    public ShopeeApiResponse<OptimizationSuggestionProductResult>
            getOptimizationSuggestionProduct(GetOptimizationSuggestionProductRequest request,
                                             String shopAlias) {
        return getOptimizationSuggestionProduct(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OptimizationSuggestionProductResult>
            getOptimizationSuggestionProduct(GetOptimizationSuggestionProductRequest request,
                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_OPTIMIZATION_SUGGESTION_PRODUCT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                OptimizationSuggestionProductResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.batch_get_products_suggested_rate
    // ------------------------------------------------------------------

    /** Fetch suggested rates of a batch of products (explicit token). */
    public ShopeeApiResponse<ProductsSuggestedRateResult>
            batchGetProductsSuggestedRate(BatchGetProductsSuggestedRateRequest request,
                                          long shopId, String accessToken) {
        return batchGetProductsSuggestedRate(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Fetch suggested rates of a batch of products; shop by shopId. */
    public ShopeeApiResponse<ProductsSuggestedRateResult>
            batchGetProductsSuggestedRate(BatchGetProductsSuggestedRateRequest request,
                                          long shopId) {
        return batchGetProductsSuggestedRate(
                request, client.registry().target(shopId));
    }

    /** Fetch suggested rates of a batch of products; shop by alias. */
    public ShopeeApiResponse<ProductsSuggestedRateResult>
            batchGetProductsSuggestedRate(BatchGetProductsSuggestedRateRequest request,
                                          String shopAlias) {
        return batchGetProductsSuggestedRate(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ProductsSuggestedRateResult>
            batchGetProductsSuggestedRate(BatchGetProductsSuggestedRateRequest request,
                                          ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_BATCH_GET_PRODUCTS_SUGGESTED_RATE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ProductsSuggestedRateResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_shop_suggested_rate
    // ------------------------------------------------------------------

    /** Fetch the shop-level suggested rate (explicit token). No business
     * parameters. */
    public ShopeeApiResponse<ShopSuggestedRateResult> getShopSuggestedRate(
            long shopId, String accessToken) {
        return getShopSuggestedRate(ShopTarget.of(shopId, accessToken));
    }

    /** Fetch the shop-level suggested rate; shop by shopId. */
    public ShopeeApiResponse<ShopSuggestedRateResult> getShopSuggestedRate(
            long shopId) {
        return getShopSuggestedRate(client.registry().target(shopId));
    }

    /** Fetch the shop-level suggested rate; shop by alias. */
    public ShopeeApiResponse<ShopSuggestedRateResult> getShopSuggestedRate(
            String shopAlias) {
        return getShopSuggestedRate(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ShopSuggestedRateResult> getShopSuggestedRate(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_SHOP_SUGGESTED_RATE, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest, ShopSuggestedRateResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_auto_add_new_product_toggle_status
    // ------------------------------------------------------------------

    /** Get the auto add new product status (explicit token). No business
     * parameters. */
    public ShopeeApiResponse<AutoAddNewProductToggleStatusResult>
            getAutoAddNewProductToggleStatus(long shopId, String accessToken) {
        return getAutoAddNewProductToggleStatus(
                ShopTarget.of(shopId, accessToken));
    }

    /** Get the auto add new product status; shop by shopId. */
    public ShopeeApiResponse<AutoAddNewProductToggleStatusResult>
            getAutoAddNewProductToggleStatus(long shopId) {
        return getAutoAddNewProductToggleStatus(client.registry().target(shopId));
    }

    /** Get the auto add new product status; shop by alias. */
    public ShopeeApiResponse<AutoAddNewProductToggleStatusResult>
            getAutoAddNewProductToggleStatus(String shopAlias) {
        return getAutoAddNewProductToggleStatus(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AutoAddNewProductToggleStatusResult>
            getAutoAddNewProductToggleStatus(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_AUTO_ADD_NEW_PRODUCT_TOGGLE_STATUS, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest,
                AutoAddNewProductToggleStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.update_auto_add_new_product_setting
    // ------------------------------------------------------------------

    /** Toggle the auto add new product feature (explicit token). */
    public ShopeeApiResponse<Void> updateAutoAddNewProductSetting(
            UpdateAutoAddNewProductSettingRequest request, long shopId,
            String accessToken) {
        return updateAutoAddNewProductSetting(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Toggle the auto add new product feature; shop by shopId. */
    public ShopeeApiResponse<Void> updateAutoAddNewProductSetting(
            UpdateAutoAddNewProductSettingRequest request, long shopId) {
        return updateAutoAddNewProductSetting(
                request, client.registry().target(shopId));
    }

    /** Toggle the auto add new product feature; shop by alias. */
    public ShopeeApiResponse<Void> updateAutoAddNewProductSetting(
            UpdateAutoAddNewProductSettingRequest request, String shopAlias) {
        return updateAutoAddNewProductSetting(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateAutoAddNewProductSetting(
            UpdateAutoAddNewProductSettingRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_AUTO_ADD_NEW_PRODUCT_SETTING, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_targeted_campaign_addable_product_list
    // ------------------------------------------------------------------

    /** List the products addable to a targeted campaign (explicit token). */
    public ShopeeApiResponse<TargetedCampaignAddableProductListResult>
            getTargetedCampaignAddableProductList(
                    GetTargetedCampaignAddableProductListRequest request,
                    long shopId, String accessToken) {
        return getTargetedCampaignAddableProductList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List the products addable to a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<TargetedCampaignAddableProductListResult>
            getTargetedCampaignAddableProductList(
                    GetTargetedCampaignAddableProductListRequest request,
                    long shopId) {
        return getTargetedCampaignAddableProductList(
                request, client.registry().target(shopId));
    }

    /** List the products addable to a targeted campaign; shop by alias. */
    public ShopeeApiResponse<TargetedCampaignAddableProductListResult>
            getTargetedCampaignAddableProductList(
                    GetTargetedCampaignAddableProductListRequest request,
                    String shopAlias) {
        return getTargetedCampaignAddableProductList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<TargetedCampaignAddableProductListResult>
            getTargetedCampaignAddableProductList(
                    GetTargetedCampaignAddableProductListRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_TARGETED_CAMPAIGN_ADDABLE_PRODUCT_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                TargetedCampaignAddableProductListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_recommended_affiliate_list
    // ------------------------------------------------------------------

    /** List the recommended affiliates (explicit token). */
    public ShopeeApiResponse<RecommendedAffiliateListResult>
            getRecommendedAffiliateList(GetRecommendedAffiliateListRequest request,
                                        long shopId, String accessToken) {
        return getRecommendedAffiliateList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** List the recommended affiliates; shop by shopId. */
    public ShopeeApiResponse<RecommendedAffiliateListResult>
            getRecommendedAffiliateList(GetRecommendedAffiliateListRequest request,
                                        long shopId) {
        return getRecommendedAffiliateList(
                request, client.registry().target(shopId));
    }

    /** List the recommended affiliates; shop by alias. */
    public ShopeeApiResponse<RecommendedAffiliateListResult>
            getRecommendedAffiliateList(GetRecommendedAffiliateListRequest request,
                                        String shopAlias) {
        return getRecommendedAffiliateList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<RecommendedAffiliateListResult>
            getRecommendedAffiliateList(GetRecommendedAffiliateListRequest request,
                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_RECOMMENDED_AFFILIATE_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, RecommendedAffiliateListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_managed_affiliate_list
    // ------------------------------------------------------------------

    /** List the managed affiliates (explicit token). */
    public ShopeeApiResponse<ManagedAffiliateListResult>
            getManagedAffiliateList(GetManagedAffiliateListRequest request,
                                    long shopId, String accessToken) {
        return getManagedAffiliateList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the managed affiliates; shop by shopId. */
    public ShopeeApiResponse<ManagedAffiliateListResult>
            getManagedAffiliateList(GetManagedAffiliateListRequest request,
                                    long shopId) {
        return getManagedAffiliateList(request, client.registry().target(shopId));
    }

    /** List the managed affiliates; shop by alias. */
    public ShopeeApiResponse<ManagedAffiliateListResult>
            getManagedAffiliateList(GetManagedAffiliateListRequest request,
                                    String shopAlias) {
        return getManagedAffiliateList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ManagedAffiliateListResult>
            getManagedAffiliateList(GetManagedAffiliateListRequest request,
                                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_MANAGED_AFFILIATE_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ManagedAffiliateListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.query_affiliate_list
    // ------------------------------------------------------------------

    /** Query affiliate details by id or name (explicit token). */
    public ShopeeApiResponse<QueryAffiliateListResult> queryAffiliateList(
            QueryAffiliateListRequest request, long shopId, String accessToken) {
        return queryAffiliateList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query affiliate details by id or name; shop by shopId. */
    public ShopeeApiResponse<QueryAffiliateListResult> queryAffiliateList(
            QueryAffiliateListRequest request, long shopId) {
        return queryAffiliateList(request, client.registry().target(shopId));
    }

    /** Query affiliate details by id or name; shop by alias. */
    public ShopeeApiResponse<QueryAffiliateListResult> queryAffiliateList(
            QueryAffiliateListRequest request, String shopAlias) {
        return queryAffiliateList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryAffiliateListResult> queryAffiliateList(
            QueryAffiliateListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_QUERY_AFFILIATE_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, QueryAffiliateListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.create_new_targeted_campaign
    // ------------------------------------------------------------------

    /** Create a new targeted campaign (explicit token). */
    public ShopeeApiResponse<CreateNewTargetedCampaignResult>
            createNewTargetedCampaign(CreateNewTargetedCampaignRequest request,
                                      long shopId, String accessToken) {
        return createNewTargetedCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a new targeted campaign; shop by shopId. */
    public ShopeeApiResponse<CreateNewTargetedCampaignResult>
            createNewTargetedCampaign(CreateNewTargetedCampaignRequest request,
                                      long shopId) {
        return createNewTargetedCampaign(request, client.registry().target(shopId));
    }

    /** Create a new targeted campaign; shop by alias. */
    public ShopeeApiResponse<CreateNewTargetedCampaignResult>
            createNewTargetedCampaign(CreateNewTargetedCampaignRequest request,
                                      String shopAlias) {
        return createNewTargetedCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CreateNewTargetedCampaignResult>
            createNewTargetedCampaign(CreateNewTargetedCampaignRequest request,
                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_CREATE_NEW_TARGETED_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreateNewTargetedCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_targeted_campaign_list
    // ------------------------------------------------------------------

    /** List the targeted campaigns (explicit token). */
    public ShopeeApiResponse<TargetedCampaignListResult> getTargetedCampaignList(
            GetTargetedCampaignListRequest request, long shopId, String accessToken) {
        return getTargetedCampaignList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the targeted campaigns; shop by shopId. */
    public ShopeeApiResponse<TargetedCampaignListResult> getTargetedCampaignList(
            GetTargetedCampaignListRequest request, long shopId) {
        return getTargetedCampaignList(request, client.registry().target(shopId));
    }

    /** List the targeted campaigns; shop by alias. */
    public ShopeeApiResponse<TargetedCampaignListResult> getTargetedCampaignList(
            GetTargetedCampaignListRequest request, String shopAlias) {
        return getTargetedCampaignList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<TargetedCampaignListResult> getTargetedCampaignList(
            GetTargetedCampaignListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TARGETED_CAMPAIGN_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, TargetedCampaignListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_targeted_campaign_settings
    // ------------------------------------------------------------------

    /** Get the details of a targeted campaign (explicit token). */
    public ShopeeApiResponse<TargetedCampaignSettingsResult>
            getTargetedCampaignSettings(GetTargetedCampaignSettingsRequest request,
                                        long shopId, String accessToken) {
        return getTargetedCampaignSettings(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the details of a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<TargetedCampaignSettingsResult>
            getTargetedCampaignSettings(GetTargetedCampaignSettingsRequest request,
                                        long shopId) {
        return getTargetedCampaignSettings(
                request, client.registry().target(shopId));
    }

    /** Get the details of a targeted campaign; shop by alias. */
    public ShopeeApiResponse<TargetedCampaignSettingsResult>
            getTargetedCampaignSettings(GetTargetedCampaignSettingsRequest request,
                                        String shopAlias) {
        return getTargetedCampaignSettings(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<TargetedCampaignSettingsResult>
            getTargetedCampaignSettings(GetTargetedCampaignSettingsRequest request,
                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_TARGETED_CAMPAIGN_SETTINGS, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, TargetedCampaignSettingsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.update_basic_info_of_targeted_campaign
    // ------------------------------------------------------------------

    /** Update the basic info of a targeted campaign (explicit token). */
    public ShopeeApiResponse<Void> updateBasicInfoOfTargetedCampaign(
            UpdateBasicInfoOfTargetedCampaignRequest request, long shopId,
            String accessToken) {
        return updateBasicInfoOfTargetedCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the basic info of a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<Void> updateBasicInfoOfTargetedCampaign(
            UpdateBasicInfoOfTargetedCampaignRequest request, long shopId) {
        return updateBasicInfoOfTargetedCampaign(
                request, client.registry().target(shopId));
    }

    /** Update the basic info of a targeted campaign; shop by alias. */
    public ShopeeApiResponse<Void> updateBasicInfoOfTargetedCampaign(
            UpdateBasicInfoOfTargetedCampaignRequest request, String shopAlias) {
        return updateBasicInfoOfTargetedCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateBasicInfoOfTargetedCampaign(
            UpdateBasicInfoOfTargetedCampaignRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_BASIC_INFO_OF_TARGETED_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.edit_product_list_of_targeted_campaign
    // ------------------------------------------------------------------

    /** Edit the items of a targeted campaign (explicit token). */
    public ShopeeApiResponse<EditProductListOfTargetedCampaignResult>
            editProductListOfTargetedCampaign(
                    EditProductListOfTargetedCampaignRequest request, long shopId,
                    String accessToken) {
        return editProductListOfTargetedCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Edit the items of a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<EditProductListOfTargetedCampaignResult>
            editProductListOfTargetedCampaign(
                    EditProductListOfTargetedCampaignRequest request, long shopId) {
        return editProductListOfTargetedCampaign(
                request, client.registry().target(shopId));
    }

    /** Edit the items of a targeted campaign; shop by alias. */
    public ShopeeApiResponse<EditProductListOfTargetedCampaignResult>
            editProductListOfTargetedCampaign(
                    EditProductListOfTargetedCampaignRequest request, String shopAlias) {
        return editProductListOfTargetedCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<EditProductListOfTargetedCampaignResult>
            editProductListOfTargetedCampaign(
                    EditProductListOfTargetedCampaignRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_PRODUCT_LIST_OF_TARGETED_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                EditProductListOfTargetedCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.edit_affiliate_list_of_targeted_campaign
    // ------------------------------------------------------------------

    /** Edit the affiliates of a targeted campaign (explicit token). */
    public ShopeeApiResponse<EditAffiliateListOfTargetedCampaignResult>
            editAffiliateListOfTargetedCampaign(
                    EditAffiliateListOfTargetedCampaignRequest request, long shopId,
                    String accessToken) {
        return editAffiliateListOfTargetedCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Edit the affiliates of a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<EditAffiliateListOfTargetedCampaignResult>
            editAffiliateListOfTargetedCampaign(
                    EditAffiliateListOfTargetedCampaignRequest request, long shopId) {
        return editAffiliateListOfTargetedCampaign(
                request, client.registry().target(shopId));
    }

    /** Edit the affiliates of a targeted campaign; shop by alias. */
    public ShopeeApiResponse<EditAffiliateListOfTargetedCampaignResult>
            editAffiliateListOfTargetedCampaign(
                    EditAffiliateListOfTargetedCampaignRequest request, String shopAlias) {
        return editAffiliateListOfTargetedCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<EditAffiliateListOfTargetedCampaignResult>
            editAffiliateListOfTargetedCampaign(
                    EditAffiliateListOfTargetedCampaignRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_EDIT_AFFILIATE_LIST_OF_TARGETED_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                EditAffiliateListOfTargetedCampaignResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.terminate_targeted_campaign
    // ------------------------------------------------------------------

    /** Terminate a targeted campaign (explicit token). */
    public ShopeeApiResponse<Void> terminateTargetedCampaign(
            TerminateTargetedCampaignRequest request, long shopId,
            String accessToken) {
        return terminateTargetedCampaign(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Terminate a targeted campaign; shop by shopId. */
    public ShopeeApiResponse<Void> terminateTargetedCampaign(
            TerminateTargetedCampaignRequest request, long shopId) {
        return terminateTargetedCampaign(request, client.registry().target(shopId));
    }

    /** Terminate a targeted campaign; shop by alias. */
    public ShopeeApiResponse<Void> terminateTargetedCampaign(
            TerminateTargetedCampaignRequest request, String shopAlias) {
        return terminateTargetedCampaign(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> terminateTargetedCampaign(
            TerminateTargetedCampaignRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_TERMINATE_TARGETED_CAMPAIGN, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_performance_data_update_time
    // ------------------------------------------------------------------

    /** Get the AMS metrics update date (explicit token). */
    public ShopeeApiResponse<PerformanceDataUpdateTimeResult>
            getPerformanceDataUpdateTime(GetPerformanceDataUpdateTimeRequest request,
                                         long shopId, String accessToken) {
        return getPerformanceDataUpdateTime(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the AMS metrics update date; shop by shopId. */
    public ShopeeApiResponse<PerformanceDataUpdateTimeResult>
            getPerformanceDataUpdateTime(GetPerformanceDataUpdateTimeRequest request,
                                         long shopId) {
        return getPerformanceDataUpdateTime(
                request, client.registry().target(shopId));
    }

    /** Get the AMS metrics update date; shop by alias. */
    public ShopeeApiResponse<PerformanceDataUpdateTimeResult>
            getPerformanceDataUpdateTime(GetPerformanceDataUpdateTimeRequest request,
                                         String shopAlias) {
        return getPerformanceDataUpdateTime(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<PerformanceDataUpdateTimeResult>
            getPerformanceDataUpdateTime(GetPerformanceDataUpdateTimeRequest request,
                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PERFORMANCE_DATA_UPDATE_TIME, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                PerformanceDataUpdateTimeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_shop_performance
    // ------------------------------------------------------------------

    /** Get the shop-level AMS performance (explicit token). */
    public ShopeeApiResponse<ShopPerformanceResult> getShopPerformance(
            GetShopPerformanceRequest request, long shopId, String accessToken) {
        return getShopPerformance(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop-level AMS performance; shop by shopId. */
    public ShopeeApiResponse<ShopPerformanceResult> getShopPerformance(
            GetShopPerformanceRequest request, long shopId) {
        return getShopPerformance(request, client.registry().target(shopId));
    }

    /** Get the shop-level AMS performance; shop by alias. */
    public ShopeeApiResponse<ShopPerformanceResult> getShopPerformance(
            GetShopPerformanceRequest request, String shopAlias) {
        return getShopPerformance(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ShopPerformanceResult> getShopPerformance(
            GetShopPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_PERFORMANCE,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ShopPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_product_performance
    // ------------------------------------------------------------------

    /** Get one product's AMS performance (explicit token). */
    public ShopeeApiResponse<ProductPerformanceResult> getProductPerformance(
            GetProductPerformanceRequest request, long shopId, String accessToken) {
        return getProductPerformance(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get one product's AMS performance; shop by shopId. */
    public ShopeeApiResponse<ProductPerformanceResult> getProductPerformance(
            GetProductPerformanceRequest request, long shopId) {
        return getProductPerformance(request, client.registry().target(shopId));
    }

    /** Get one product's AMS performance; shop by alias. */
    public ShopeeApiResponse<ProductPerformanceResult> getProductPerformance(
            GetProductPerformanceRequest request, String shopAlias) {
        return getProductPerformance(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ProductPerformanceResult> getProductPerformance(
            GetProductPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PRODUCT_PERFORMANCE,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ProductPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_affiliate_performance
    // ------------------------------------------------------------------

    /** Get one affiliate's AMS performance (explicit token). */
    public ShopeeApiResponse<AffiliatePerformanceResult> getAffiliatePerformance(
            GetAffiliatePerformanceRequest request, long shopId, String accessToken) {
        return getAffiliatePerformance(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get one affiliate's AMS performance; shop by shopId. */
    public ShopeeApiResponse<AffiliatePerformanceResult> getAffiliatePerformance(
            GetAffiliatePerformanceRequest request, long shopId) {
        return getAffiliatePerformance(request, client.registry().target(shopId));
    }

    /** Get one affiliate's AMS performance; shop by alias. */
    public ShopeeApiResponse<AffiliatePerformanceResult> getAffiliatePerformance(
            GetAffiliatePerformanceRequest request, String shopAlias) {
        return getAffiliatePerformance(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AffiliatePerformanceResult> getAffiliatePerformance(
            GetAffiliatePerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_AFFILIATE_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, AffiliatePerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_content_performance
    // ------------------------------------------------------------------

    /** Get the content performance of an affiliate (explicit token). */
    public ShopeeApiResponse<ContentPerformanceResult> getContentPerformance(
            GetContentPerformanceRequest request, long shopId, String accessToken) {
        return getContentPerformance(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the content performance of an affiliate; shop by shopId. */
    public ShopeeApiResponse<ContentPerformanceResult> getContentPerformance(
            GetContentPerformanceRequest request, long shopId) {
        return getContentPerformance(request, client.registry().target(shopId));
    }

    /** Get the content performance of an affiliate; shop by alias. */
    public ShopeeApiResponse<ContentPerformanceResult> getContentPerformance(
            GetContentPerformanceRequest request, String shopAlias) {
        return getContentPerformance(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ContentPerformanceResult> getContentPerformance(
            GetContentPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CONTENT_PERFORMANCE,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ContentPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_campaign_key_metrics_performance
    // ------------------------------------------------------------------

    /** Get the open/targeted campaign key metrics (explicit token). */
    public ShopeeApiResponse<CampaignKeyMetricsPerformanceResult>
            getCampaignKeyMetricsPerformance(
                    GetCampaignKeyMetricsPerformanceRequest request, long shopId,
                    String accessToken) {
        return getCampaignKeyMetricsPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the open/targeted campaign key metrics; shop by shopId. */
    public ShopeeApiResponse<CampaignKeyMetricsPerformanceResult>
            getCampaignKeyMetricsPerformance(
                    GetCampaignKeyMetricsPerformanceRequest request, long shopId) {
        return getCampaignKeyMetricsPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the open/targeted campaign key metrics; shop by alias. */
    public ShopeeApiResponse<CampaignKeyMetricsPerformanceResult>
            getCampaignKeyMetricsPerformance(
                    GetCampaignKeyMetricsPerformanceRequest request, String shopAlias) {
        return getCampaignKeyMetricsPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CampaignKeyMetricsPerformanceResult>
            getCampaignKeyMetricsPerformance(
                    GetCampaignKeyMetricsPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_CAMPAIGN_KEY_METRICS_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                CampaignKeyMetricsPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_open_campaign_performance
    // ------------------------------------------------------------------

    /** Get the open campaign performance of a product (explicit token). */
    public ShopeeApiResponse<OpenCampaignPerformanceResult>
            getOpenCampaignPerformance(GetOpenCampaignPerformanceRequest request,
                                       long shopId, String accessToken) {
        return getOpenCampaignPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the open campaign performance of a product; shop by shopId. */
    public ShopeeApiResponse<OpenCampaignPerformanceResult>
            getOpenCampaignPerformance(GetOpenCampaignPerformanceRequest request,
                                       long shopId) {
        return getOpenCampaignPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the open campaign performance of a product; shop by alias. */
    public ShopeeApiResponse<OpenCampaignPerformanceResult>
            getOpenCampaignPerformance(GetOpenCampaignPerformanceRequest request,
                                       String shopAlias) {
        return getOpenCampaignPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<OpenCampaignPerformanceResult>
            getOpenCampaignPerformance(GetOpenCampaignPerformanceRequest request,
                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_OPEN_CAMPAIGN_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, OpenCampaignPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_targeted_campaign_performance
    // ------------------------------------------------------------------

    /** Get the targeted campaign performance (explicit token). */
    public ShopeeApiResponse<TargetedCampaignPerformanceResult>
            getTargetedCampaignPerformance(
                    GetTargetedCampaignPerformanceRequest request, long shopId,
                    String accessToken) {
        return getTargetedCampaignPerformance(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the targeted campaign performance; shop by shopId. */
    public ShopeeApiResponse<TargetedCampaignPerformanceResult>
            getTargetedCampaignPerformance(
                    GetTargetedCampaignPerformanceRequest request, long shopId) {
        return getTargetedCampaignPerformance(
                request, client.registry().target(shopId));
    }

    /** Get the targeted campaign performance; shop by alias. */
    public ShopeeApiResponse<TargetedCampaignPerformanceResult>
            getTargetedCampaignPerformance(
                    GetTargetedCampaignPerformanceRequest request, String shopAlias) {
        return getTargetedCampaignPerformance(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<TargetedCampaignPerformanceResult>
            getTargetedCampaignPerformance(
                    GetTargetedCampaignPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_TARGETED_CAMPAIGN_PERFORMANCE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                TargetedCampaignPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_conversion_report
    // ------------------------------------------------------------------

    /** Query the AMS order conversion records (explicit token). */
    public ShopeeApiResponse<ConversionReportResult> getConversionReport(
            GetConversionReportRequest request, long shopId, String accessToken) {
        return getConversionReport(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the AMS order conversion records; shop by shopId. */
    public ShopeeApiResponse<ConversionReportResult> getConversionReport(
            GetConversionReportRequest request, long shopId) {
        return getConversionReport(request, client.registry().target(shopId));
    }

    /** Query the AMS order conversion records; shop by alias. */
    public ShopeeApiResponse<ConversionReportResult> getConversionReport(
            GetConversionReportRequest request, String shopAlias) {
        return getConversionReport(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ConversionReportResult> getConversionReport(
            GetConversionReportRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CONVERSION_REPORT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ConversionReportResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_validation_list
    // ------------------------------------------------------------------

    /** List the AMS billing entries (explicit token). No business
     * parameters. */
    public ShopeeApiResponse<ValidationListResult> getValidationList(long shopId,
                                                                      String accessToken) {
        return getValidationList(ShopTarget.of(shopId, accessToken));
    }

    /** List the AMS billing entries; shop by shopId. */
    public ShopeeApiResponse<ValidationListResult> getValidationList(long shopId) {
        return getValidationList(client.registry().target(shopId));
    }

    /** List the AMS billing entries; shop by alias. */
    public ShopeeApiResponse<ValidationListResult> getValidationList(String shopAlias) {
        return getValidationList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ValidationListResult> getValidationList(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VALIDATION_LIST,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, ValidationListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.ams.get_validation_report
    // ------------------------------------------------------------------

    /** Query the order records of a billing entry (explicit token). */
    public ShopeeApiResponse<ValidationReportResult> getValidationReport(
            GetValidationReportRequest request, long shopId, String accessToken) {
        return getValidationReport(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the order records of a billing entry; shop by shopId. */
    public ShopeeApiResponse<ValidationReportResult> getValidationReport(
            GetValidationReportRequest request, long shopId) {
        return getValidationReport(request, client.registry().target(shopId));
    }

    /** Query the order records of a billing entry; shop by alias. */
    public ShopeeApiResponse<ValidationReportResult> getValidationReport(
            GetValidationReportRequest request, String shopAlias) {
        return getValidationReport(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ValidationReportResult> getValidationReport(
            GetValidationReportRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VALIDATION_REPORT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, ValidationReportResult.class);
    }
}