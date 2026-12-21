package io.github.liroxlabs.shopee.api.ams;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the AMS module against a local {@link HttpServer}.
 * All fixtures come from the official doc samples (with the doc's
 * {@code "-"} placeholders normalized to {@code ""}).
 */
class ShopeeAmsApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    private static final String REQUEST_ID = "b937c04e554847789cbf3fe33a0ad5f1";
    private static final String TASK_ID = "abcd-abcd-abcd";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String ADD_ALL_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"task_type\":\"batch_add_open_campaigns\","
                    + "\"task_id\":\"" + TASK_ID + "\"}}";

    private static final String BATCH_ADD_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"failed_list\":["
                    + "{\"item_id\":124,\"fail_error\":\"item_not_eligible\","
                    + "\"fail_message\":\"item is not eligible for open campaign\"}],"
                    + "\"success_list\":[123]}}";

    private static final String BATCH_EDIT_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"failed_list\":[],\"success_list\":[123]}}";

    private static final String EDIT_ALL_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"task_type\":\"batch_update_open_campaigns\","
                    + "\"task_id\":\"" + TASK_ID + "\"}}";

    private static final String BATCH_REMOVE_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"failed_list\":[],\"success_list\":[123]}}";

    private static final String REMOVE_ALL_PRODUCTS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"task_type\":\"batch_remove_open_campaigns\","
                    + "\"task_id\":\"" + TASK_ID + "\"}}";

    private static final String GET_OPEN_CAMPAIGN_ADDED_PRODUCT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"item_list\":[{\"item_id\":123,\"item_name\":\"test\","
                    + "\"campaign_id\":123,\"campaign_status\":\"Ongoing\","
                    + "\"commission_rate\":1.11,\"period_start_time\":1735660800,"
                    + "\"period_end_time\":1735660800,\"pending_terminated_time\":1735660800,"
                    + "\"commission_protection_list\":[{\"commission_rate\":1.21,"
                    + "\"protection_period_end_time\":1735660800}],"
                    + "\"max_commission_rate_current_day\":1.21}],"
                    + "\"total_count\":1000,\"cursor\":\"1234,5678\",\"has_more\":true}}";

    private static final String GET_OPEN_CAMPAIGN_NOT_ADDED_PRODUCT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"item_list\":[{\"item_id\":123,\"item_name\":\"test\","
                    + "\"sales\":123,\"display_price\":\"29.12\",\"stock\":19999,"
                    + "\"is_in_blacklist\":false,\"with_open_campaign\":true}],"
                    + "\"total_count\":100,\"cursor\":\"1234,5678\",\"has_more\":true}}";

    private static final String GET_OPEN_CAMPAIGN_BATCH_TASK_RESULT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"status\":\"Doing\",\"progress_rate\":80,"
                    + "\"fail_reason\":\"\"}}";

    private static final String GET_OPTIMIZATION_SUGGESTION_PRODUCT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"item_list\":[{\"item_id\":123,\"item_name\":\"test\","
                    + "\"rcmd_reason\":[\"severe_shortage\",\"high_popularity\"],"
                    + "\"campaign_id\":123,\"commission_rate\":1.1,"
                    + "\"period_start_time\":1735660800,\"period_end_time\":1735660800,"
                    + "\"affiliate_count\":123,\"item_sold\":123,"
                    + "\"campaign_status\":\"Ongoing\",\"l2_category_order_count\":123,"
                    + "\"suggest_min_rate\":1.1,\"suggest_max_rate\":1.2,"
                    + "\"prefill_rate\":1.1,\"prefill_subsidy_rate\":1.2,"
                    + "\"display_price\":\"1.23\",\"has_subsidy_data\":true}],"
                    + "\"total\":1000,\"has_more\":true}}";

    private static final String BATCH_GET_PRODUCTS_SUGGESTED_RATE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"rates\":[{\"item_id\":123,\"min_rate\":1.1,"
                    + "\"max_rate\":1.2}]}}";

    private static final String GET_SHOP_SUGGESTED_RATE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"min_rate\":1.1,\"max_rate\":1.2}}";

    private static final String GET_AUTO_ADD_NEW_PRODUCT_TOGGLE_STATUS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"is_open\":true,\"commission_rate\":1.11}}";

    private static final String OK_VOID =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\"}";

    private static final String GET_TARGETED_CAMPAIGN_ADDABLE_PRODUCT_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"item_list\":[{\"item_id\":101,"
                    + "\"item_name\":\"item a\",\"sales\":1554,"
                    + "\"display_price\":\"95250\",\"stock\":20,"
                    + "\"is_in_blacklist\":false}],\"total_count\":20,"
                    + "\"cursor\":\"abcd\"}}";

    private static final String GET_RECOMMENDED_AFFILIATE_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"total_count\":200,\"affiliate_list\":[{"
                    + "\"affiliate_id\":12345678,\"affiliate_name\":\"affiliate a\","
                    + "\"user_name\":\"ss\",\"portrait_url\":\"\","
                    + "\"popular_social_media\":{\"platform\":\"meta\","
                    + "\"follower_count\":0},"
                    + "\"social_medias\":[{\"platform\":\"shopee live\","
                    + "\"follower_count\":1000,\"social_media_user_name\":\"dafffd\"}],"
                    + "\"total_click\":12000,\"order_range\":[200,400],"
                    + "\"gmv_range\":[1000000000000,5000000000000],"
                    + "\"is_orange_tick_kol\":true,\"is_good_fulfillment\":true,"
                    + "\"promote_category_ids\":[100013,100644,100010],"
                    + "\"top_popular_contents\":[{\"platform\":\"shopee live\","
                    + "\"comment_count\":100,\"like_count\":300,\"view_count\":1000,"
                    + "\"cover_url\":\"https://123456\",\"media_url\":\"\"}],"
                    + "\"top_selling_products\":[{\"item_id\":12345678}]}]}}";

    private static final String GET_MANAGED_AFFILIATE_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"total_count\":1000,\"affiliate_list\":[{"
                    + "\"affiliate_id\":12345678,\"affiliate_name\":\"affiliate b\","
                    + "\"user_name\":\"aads\",\"portrait_url\":\"\","
                    + "\"popular_social_media\":{\"platform\":\"meta\","
                    + "\"follower_count\":1000},"
                    + "\"social_medias\":[{\"platform\":\"shopee live\","
                    + "\"follower_count\":1000,\"social_media_user_name\":\"aads\"}],"
                    + "\"total_click\":10000,\"order_range\":[200,400],"
                    + "\"gmv_range\":[1000000000000,5000000000000],"
                    + "\"is_orange_tick_kol\":true,\"is_good_fulfillment\":true,"
                    + "\"promote_category_ids\":[100013,100644,100010],"
                    + "\"top_popular_contents\":[{\"platform\":\"shopee live\","
                    + "\"comment_count\":100,\"like_count\":300,\"view_count\":1000,"
                    + "\"cover_url\":\"\",\"media_url\":\"\"}],"
                    + "\"top_selling_products\":[{\"item_id\":12345678}]}]}}";

    private static final String QUERY_AFFILIATE_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"total_count\":200,\"affiliate_list\":{"
                    + "\"affiliate_id\":12345678,\"affiliate_name\":\"affiliate a\","
                    + "\"user_name\":\"ss\",\"portrait_url\":\"\","
                    + "\"popular_social_media\":{\"platform\":\"meta\","
                    + "\"follower_count\":0},"
                    + "\"social_medias\":[{\"platform\":\"shopee live\","
                    + "\"follower_count\":1000,\"social_media_user_name\":\"dafffd\"}],"
                    + "\"total_click\":12000,\"order_range\":[200,400],"
                    + "\"gmv_range\":[1000000000000,5000000000000],"
                    + "\"is_orange_tick_kol\":true,\"is_good_fulfillment\":true,"
                    + "\"promote_category_ids\":[100013,100644,100010],"
                    + "\"top_popular_contents\":[{\"platform\":\"shopee live\","
                    + "\"comment_count\":100,\"like_count\":300,\"view_count\":1000,"
                    + "\"cover_url\":\"https://123456\",\"media_url\":\"\"}],"
                    + "\"top_selling_products\":[{\"item_id\":12345678}]}}}";

    private static final String CREATE_NEW_TARGETED_CAMPAIGN_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"campaign_id\":101,\"fail_item_list\":[{"
                    + "\"item_id\":102,\"fail_error\":\"rate_too_low\","
                    + "\"fail_message\":\"rate is below the minimum\"}],"
                    + "\"fail_affiliate_list\":[]}}";

    private static final String GET_TARGETED_CAMPAIGN_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"total_count\":30,\"campaign_list\":[{"
                    + "\"campaign_id\":101,\"campaign_name\":\"campaign a\","
                    + "\"campaign_status\":\"Ongoing\",\"campaign_source\":\"Seller\","
                    + "\"period_start_time\":1735660800,"
                    + "\"period_end_time\":32503651199,"
                    + "\"last_editor\":\"example@example.com\","
                    + "\"last_edit_time\":1735660800,\"affiliate_count\":20,"
                    + "\"item_count\":20,\"min_rate\":10,\"max_rate\":25}]}}";

    private static final String GET_TARGETED_CAMPAIGN_SETTINGS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"campaign_name\":\"campaign name\","
                    + "\"commission_status\":\"Ongoing\","
                    + "\"period_start_time\":1735660800,"
                    + "\"period_end_time\":32503651199,\"is_set_budget\":true,"
                    + "\"budget\":10000,\"budget_cost\":500.5,"
                    + "\"seller_message\":\"Hello, pleasant cooperation.\","
                    + "\"pending_terminated_time\":1735660800,"
                    + "\"affiliate_list\":[{\"affiliate_id\":11301234567}],"
                    + "\"item_list\":[{\"item_id\":101,\"item_name\":\"item a\","
                    + "\"rate\":1.1,\"max_commission_rate_current_day\":1.1,"
                    + "\"commission_protection_list\":[{\"commission_rate\":1.1,"
                    + "\"protection_period_end_time\":1735660800}]}]}}";

    private static final String EDIT_PRODUCT_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"fail_item_list\":[{\"item_id\":102,"
                    + "\"fail_error\":\"item_not_in_campaign\","
                    + "\"fail_message\":\"item is not in the campaign\"}]}}";

    private static final String EDIT_AFFILIATE_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"fail_affiliate_list\":[{\"affiliate_id\":11301234568,"
                    + "\"fail_error\":\"affiliate_not_managed\","
                    + "\"fail_message\":\"affiliate is not managed\"}]}}";

    private static final String GET_PERFORMANCE_DATA_UPDATE_TIME_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"last_report_date\":\"2025-08-19\"}}";

    private static final String GET_SHOP_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"sales\":\"15000\",\"gross_item_sold\":9684221,"
                    + "\"orders\":68,\"clicks\":1564852,\"est_commission\":\"2000\","
                    + "\"roi\":\"18.8\",\"total_buyers\":894,\"new_buyers\":260,"
                    + "\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_PRODUCT_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"item_id\":14016184405,"
                    + "\"item_name\":\"SKIN1004 Madagascar Centella Tone Brightening "
                    + "Capsule Ampoule 100ml\",\"sales\":\"150000\","
                    + "\"items_sold\":4895,\"orders\":575,\"clicks\":78542,"
                    + "\"est_commission\":\"5898\",\"roi\":\"18.8\","
                    + "\"total_buyers\":589,\"new_buyers\":260}],"
                    + "\"total_count\":589,\"has_more\":false,"
                    + "\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_AFFILIATE_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"affiliate_id\":11146330000,"
                    + "\"affiliate_name\":\"id0807.9\","
                    + "\"affiliate_username\":\"interspaceindonesia\","
                    + "\"sales\":\"47190\",\"items_sold\":365,\"orders\":269,"
                    + "\"clicks\":3372,\"est_commission\":\"947253\",\"roi\":\"46.8\","
                    + "\"total_buyers\":589,\"new_buyers\":260}],"
                    + "\"total_count\":589,\"has_more\":true,"
                    + "\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_CONTENT_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"content_id\":\"2056471137109586\","
                    + "\"content_title\":\"Have been buying from this brand since 2 "
                    + "years ago and still loving it\",\"post_time\":1753376400,"
                    + "\"affiliate_name\":\"id0807.9\","
                    + "\"affiliate_username\":\"interspaceindonesia\",\"products\":11,"
                    + "\"views\":114812,\"likes\":93,\"comments\":45,"
                    + "\"sales\":\"78445100\",\"orders\":78952,\"items_sold\":27,"
                    + "\"channel\":\"ShopeeVideo\"}],\"total_count\":789,"
                    + "\"has_more\":true,\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_CAMPAIGN_KEY_METRICS_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"open_campaign_key_metircs\":{\"affiliates\":34,"
                    + "\"items_sold\":44,\"sales\":\"3233454\","
                    + "\"est_commission\":\"5675675\"},"
                    + "\"targeted_campaign_key_metircs\":{\"affiliates\":34,"
                    + "\"items_sold\":56,\"sales\":\"6767\","
                    + "\"est_commission\":\"46775\"},"
                    + "\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_OPEN_CAMPAIGN_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"item_id\":22256739793,"
                    + "\"item_name\":\"SKIN1004 Madagascar Centella Tone Brightening "
                    + "Capsule Ampoule 100ml\",\"affiliates\":15,"
                    + "\"sales\":\"87255952\",\"item_sold\":4587,"
                    + "\"est_commission\":\"5881\"}],\"total_count\":987,"
                    + "\"has_more\":true,\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_TARGETED_CAMPAIGN_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"campaign_id\":25109087,"
                    + "\"affiliates\":199,\"sales\":\"4851\",\"item_sold\":6,"
                    + "\"est_commission\":\"56\",\"campaign_name\":\"sysy\"}],"
                    + "\"total_count\":589,\"has_more\":true,"
                    + "\"fetched_date_range\":\"20250801-20250831\"}}";

    private static final String GET_CONVERSION_REPORT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"order_sn\":\"YSWVY8D7OU\","
                    + "\"order_status\":\"Pending\",\"verified_status\":\"Unverified\","
                    + "\"place_order_time\":\"2025/8/10 15:36:22\","
                    + "\"order_completed_time\":\"2025/8/10 13:10:00\","
                    + "\"conversion_completed_time\":\"2025/8/9 17:38:54\","
                    + "\"affiliate_id\":11393990003,\"affiliate_name\":\"Yoyi popup\","
                    + "\"affiliate_username\":\"yiyi.test.0206.19\","
                    + "\"linked_mcn\":\"auto.id.108\","
                    + "\"order_brand_commission\":\"2999.7\",\"channel\":\"Telegram\","
                    + "\"order_type\":\"Direct Order\",\"buyer_status\":\"Existing\","
                    + "\"items\":[{\"item_id\":3903624400,\"item_name\":\"item1\","
                    + "\"model_id\":1232348722,\"l1_category_id\":104136,"
                    + "\"l2_category_id\":204136,\"l3_category_id\":404136,"
                    + "\"promotion_id\":\"36262963_0_0\",\"price\":9090,\"qty\":1,"
                    + "\"seller_campaign_type\":\"Seller Open Campaign\","
                    + "\"attr_campaign_id\":1130273167000412,"
                    + "\"purchase_value\":9099,\"refund_amount\":\"50\","
                    + "\"item_brand_commission\":\"899.91\","
                    + "\"item_brand_commission_rate_to_affiliate\":\"10%\","
                    + "\"item_brand_commission_to_affiliate\":\"899.91\","
                    + "\"item_brand_commission_rate_to_mcn\":\"33%\","
                    + "\"item_brand_commission_to_mcn\":\"2999.7\","
                    + "\"seller_service_fee_rate\":\"14%\","
                    + "\"seller_service_fee\":\"125.98\"}],"
                    + "\"campaign_partner\":\"testid.mcn.0\"}],"
                    + "\"total_count\":345,\"has_more\":true}}";

    private static final String GET_VALIDATION_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"validation_list\":[{\"validation_id\":"
                    + "\"363636002508\",\"payment_method\":1,"
                    + "\"validation_month\":202508,"
                    + "\"campaign_source\":\"ShopeeManaged\","
                    + "\"online_bill\":{\"total_amount\":300,\"bill_status\":2,"
                    + "\"deducted_amount\":300,\"ams_credit_deducted_amount\":200,"
                    + "\"pending_amount\":0},"
                    + "\"offline_bills\":[{\"order_place_month\":202507,"
                    + "\"total_amount\":420.5,\"commission_amount\":200,"
                    + "\"commission_amount_after_tax\":220,"
                    + "\"ams_credit_deducted_amount\":200.5}]}]}}";

    private static final String GET_VALIDATION_REPORT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"" + REQUEST_ID + "\","
                    + "\"response\":{\"list\":[{\"order_sn\":\"YSWVY8D7OU\","
                    + "\"order_status\":\"Pending\",\"verified_status\":\"Unverified\","
                    + "\"place_order_time\":\"2025/8/10 15:36:22\","
                    + "\"order_completed_time\":\"2025/8/10 13:10:00\","
                    + "\"conversion_completed_time\":\"2025/8/9 17:38:54\","
                    + "\"affiliate_name\":\"Yoyi popup\","
                    + "\"affiliate_username\":\"yiyi.test.0206.19\","
                    + "\"linked_mcn\":\"auto.id.108\","
                    + "\"campaign_partner\":\"testid.mcn.0\","
                    + "\"order_type\":\"Direct Order\","
                    + "\"order_brand_commission\":\"2999.7\","
                    + "\"channel\":\"Shopeevideo\",\"affiliate_id\":11393990003,"
                    + "\"buyer_status\":\"Existing\","
                    + "\"items\":[{\"item_id\":3903624400,\"item_name\":\"item1\","
                    + "\"model_id\":1232348722,\"l1_category_id\":104136,"
                    + "\"l2_category_id\":204136,\"l3_category_id\":404136,"
                    + "\"promotion_id\":\"36262963_0_0\",\"price\":90,\"qty\":1,"
                    + "\"seller_campaign_type\":\"Seller Open Campaign\","
                    + "\"attr_campaign_id\":1130273167000412,"
                    + "\"purchase_value\":9099,\"refund_amount\":\"50\","
                    + "\"item_brand_commission\":\"899.91\","
                    + "\"item_brand_commission_rate_to_affiliate\":\"10%\","
                    + "\"item_brand_commission_to_affiliate\":\"899.98\","
                    + "\"item_brand_commission_rate_to_mcn\":\"33%\","
                    + "\"item_brand_commission_to_mcn\":\"233.8\","
                    + "\"seller_service_fee_rate\":\"14%\","
                    + "\"seller_service_fee\":\"125.98\"}]}],"
                    + "\"total_count\":345,\"has_more\":true}}";

    // ------------------------------------------------------------------
    // local mock server
    // ------------------------------------------------------------------

    private static final class CapturedRequest {
        String method;
        String path;
        String query;
        String body;
        String contentType;
    }

    private HttpServer server;
    private String host;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/ams/add_all_products_to_open_campaign",
                ADD_ALL_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/batch_add_products_to_open_campaign",
                BATCH_ADD_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/batch_edit_products_open_campaign_setting",
                BATCH_EDIT_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/edit_all_products_open_campaign_setting",
                EDIT_ALL_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/batch_remove_products_open_campaign_setting",
                BATCH_REMOVE_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/remove_all_products_open_campaign_setting",
                REMOVE_ALL_PRODUCTS_OK);
        cannedBodies.put("/api/v2/ams/get_open_campaign_added_product",
                GET_OPEN_CAMPAIGN_ADDED_PRODUCT_OK);
        cannedBodies.put("/api/v2/ams/get_open_campaign_not_added_product",
                GET_OPEN_CAMPAIGN_NOT_ADDED_PRODUCT_OK);
        cannedBodies.put("/api/v2/ams/get_open_campaign_batch_task_result",
                GET_OPEN_CAMPAIGN_BATCH_TASK_RESULT_OK);
        cannedBodies.put("/api/v2/ams/get_optimization_suggestion_product",
                GET_OPTIMIZATION_SUGGESTION_PRODUCT_OK);
        cannedBodies.put("/api/v2/ams/batch_get_products_suggested_rate",
                BATCH_GET_PRODUCTS_SUGGESTED_RATE_OK);
        cannedBodies.put("/api/v2/ams/get_shop_suggested_rate",
                GET_SHOP_SUGGESTED_RATE_OK);
        cannedBodies.put("/api/v2/ams/get_auto_add_new_product_toggle_status",
                GET_AUTO_ADD_NEW_PRODUCT_TOGGLE_STATUS_OK);
        cannedBodies.put("/api/v2/ams/update_auto_add_new_product_setting", OK_VOID);
        cannedBodies.put("/api/v2/ams/get_targeted_campaign_addable_product_list",
                GET_TARGETED_CAMPAIGN_ADDABLE_PRODUCT_LIST_OK);
        cannedBodies.put("/api/v2/ams/get_recommended_affiliate_list",
                GET_RECOMMENDED_AFFILIATE_LIST_OK);
        cannedBodies.put("/api/v2/ams/get_managed_affiliate_list",
                GET_MANAGED_AFFILIATE_LIST_OK);
        cannedBodies.put("/api/v2/ams/query_affiliate_list", QUERY_AFFILIATE_LIST_OK);
        cannedBodies.put("/api/v2/ams/create_new_targeted_campaign",
                CREATE_NEW_TARGETED_CAMPAIGN_OK);
        cannedBodies.put("/api/v2/ams/get_targeted_campaign_list",
                GET_TARGETED_CAMPAIGN_LIST_OK);
        cannedBodies.put("/api/v2/ams/get_targeted_campaign_settings",
                GET_TARGETED_CAMPAIGN_SETTINGS_OK);
        cannedBodies.put("/api/v2/ams/update_basic_info_of_targeted_campaign", OK_VOID);
        cannedBodies.put("/api/v2/ams/edit_product_list_of_targeted_campaign",
                EDIT_PRODUCT_LIST_OK);
        cannedBodies.put("/api/v2/ams/edit_affiliate_list_of_targeted_campaign",
                EDIT_AFFILIATE_LIST_OK);
        cannedBodies.put("/api/v2/ams/terminate_targeted_campaign", OK_VOID);
        cannedBodies.put("/api/v2/ams/get_performance_data_update_time",
                GET_PERFORMANCE_DATA_UPDATE_TIME_OK);
        cannedBodies.put("/api/v2/ams/get_shop_performance", GET_SHOP_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_product_performance",
                GET_PRODUCT_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_affiliate_performance",
                GET_AFFILIATE_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_content_performance",
                GET_CONTENT_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_campaign_key_metrics_performance",
                GET_CAMPAIGN_KEY_METRICS_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_open_campaign_performance",
                GET_OPEN_CAMPAIGN_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_targeted_campaign_performance",
                GET_TARGETED_CAMPAIGN_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ams/get_conversion_report", GET_CONVERSION_REPORT_OK);
        cannedBodies.put("/api/v2/ams/get_validation_list", GET_VALIDATION_LIST_OK);
        cannedBodies.put("/api/v2/ams/get_validation_report", GET_VALIDATION_REPORT_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length == 0 ? -1 : resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private CapturedRequest capture(HttpExchange ex) throws IOException {
        CapturedRequest c = new CapturedRequest();
        c.method = ex.getRequestMethod();
        c.path = ex.getRequestURI().getPath();
        c.query = ex.getRequestURI().getQuery();
        c.contentType = ex.getRequestHeaders().getFirst("Content-Type");
        StringBuilder sb = new StringBuilder();
        InputStream in = ex.getRequestBody();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) > 0) {
            sb.append(new String(buf, 0, n, "UTF-8"));
        }
        c.body = sb.toString();
        captured.add(c);
        return c;
    }

    private ShopeeClient newClient() {
        return new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
    }

    private ShopeeAmsApi api() {
        return new ShopeeAmsApi(newClient());
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), decode(pair.substring(i + 1)));
            }
        }
        return m;
    }

    private static String decode(String value) {
        try {
            return URLDecoder.decode(value, "UTF-8");
        } catch (IOException e) {
            throw new IllegalStateException("UTF-8 must be supported", e);
        }
    }

    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // open campaign management
    // ------------------------------------------------------------------

    @Test
    void addAllProductsToOpenCampaignEndToEnd() {
        AddAllProductsToOpenCampaignRequest req =
                AddAllProductsToOpenCampaignRequest.builder()
                        .commissionRate(1.1f)
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build();
        ShopeeApiResponse<OpenCampaignTaskResult> resp =
                api().addAllProductsToOpenCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("batch_add_open_campaigns", resp.requireData().getTaskType());
        assertEquals(TASK_ID, resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/add_all_products_to_open_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"commission_rate\":1.1"), c.body);
        assertTrue(c.body.contains("\"period_start_time\":1735660800"), c.body);
        assertTrue(c.body.contains("\"period_end_time\":32503651199"), c.body);
    }

    @Test
    void batchAddProductsToOpenCampaignEndToEnd() {
        BatchAddProductsToOpenCampaignRequest req =
                BatchAddProductsToOpenCampaignRequest.builder()
                        .itemIdList(Arrays.asList(123L, 124L))
                        .commissionRate(1.11f)
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build();
        ShopeeApiResponse<BatchAddProductsToOpenCampaignResult> resp =
                api().batchAddProductsToOpenCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BatchAddProductsToOpenCampaignResult data = resp.requireData();
        assertEquals(Arrays.asList(123L), data.getSuccessList());
        assertEquals(1, data.getFailedList().size());
        assertEquals(Long.valueOf(124L), data.getFailedList().get(0).getItemId());
        assertEquals("item_not_eligible", data.getFailedList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/batch_add_products_to_open_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"item_id_list\":[123,124]"), c.body);
        assertTrue(c.body.contains("\"commission_rate\":1.11"), c.body);
    }

    @Test
    void batchEditProductsOpenCampaignSettingEndToEnd() {
        BatchEditProductsOpenCampaignSettingRequest req =
                BatchEditProductsOpenCampaignSettingRequest.builder()
                        .campaignIds(Arrays.asList(123L, 124L))
                        .commissionRate(1.2f)
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build();
        ShopeeApiResponse<BatchEditProductsOpenCampaignSettingResult> resp =
                api().batchEditProductsOpenCampaignSetting(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Arrays.asList(123L), resp.requireData().getSuccessList());
        assertTrue(resp.requireData().getFailedList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/batch_edit_products_open_campaign_setting", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_ids\":[123,124]"), c.body);
    }

    @Test
    void editAllProductsOpenCampaignSettingEndToEnd() {
        EditAllProductsOpenCampaignSettingRequest req =
                EditAllProductsOpenCampaignSettingRequest.builder()
                        .commissionRate(1.3f)
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build();
        ShopeeApiResponse<OpenCampaignTaskResult> resp =
                api().editAllProductsOpenCampaignSetting(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("batch_update_open_campaigns",
                resp.requireData().getTaskType());
        assertEquals(TASK_ID, resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/edit_all_products_open_campaign_setting", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"commission_rate\":1.3"), c.body);
    }

    @Test
    void batchRemoveProductsOpenCampaignSettingEndToEnd() {
        BatchRemoveProductsOpenCampaignSettingRequest req =
                BatchRemoveProductsOpenCampaignSettingRequest.builder()
                        .campaignIds(Arrays.asList(123L, 124L))
                        .build();
        ShopeeApiResponse<BatchRemoveProductsOpenCampaignSettingResult> resp =
                api().batchRemoveProductsOpenCampaignSetting(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Arrays.asList(123L), resp.requireData().getSuccessList());
        assertTrue(resp.requireData().getFailedList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/batch_remove_products_open_campaign_setting", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_ids\":[123,124]"), c.body);
    }

    @Test
    void removeAllProductsOpenCampaignSettingEndToEnd() {
        ShopeeApiResponse<OpenCampaignTaskResult> resp =
                api().removeAllProductsOpenCampaignSetting(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("batch_remove_open_campaigns",
                resp.requireData().getTaskType());
        assertEquals(TASK_ID, resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/remove_all_products_open_campaign_setting", c.path);
        commonParams(splitQuery(c.query));
        assertEquals("{}", c.body);
    }

    @Test
    void getOpenCampaignAddedProductEndToEnd() {
        GetOpenCampaignAddedProductRequest req =
                GetOpenCampaignAddedProductRequest.builder()
                        .pageSize(20)
                        .cursor("1234,5678")
                        .sortBy("commission_rate")
                        .searchType("ITEM_NAME")
                        .searchContent("test")
                        .build();
        ShopeeApiResponse<OpenCampaignAddedProductResult> resp =
                api().getOpenCampaignAddedProduct(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        OpenCampaignAddedProductResult data = resp.requireData();
        assertEquals(Integer.valueOf(1000), data.getTotalCount());
        assertEquals("1234,5678", data.getCursor());
        assertTrue(data.getHasMore());
        OpenCampaignAddedProductResult.ItemEntry item = data.getItemList().get(0);
        assertEquals(Long.valueOf(123L), item.getItemId());
        assertEquals("Ongoing", item.getCampaignStatus());
        assertEquals(Float.valueOf(1.11f), item.getCommissionRate());
        assertEquals(Float.valueOf(1.21f), item.getMaxCommissionRateCurrentDay());
        assertEquals(1, item.getCommissionProtectionList().size());
        assertEquals(Float.valueOf(1.21f),
                item.getCommissionProtectionList().get(0).getCommissionRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_open_campaign_added_product", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("20", q.get("page_size"));
        assertEquals("1234,5678", q.get("cursor"));
        assertEquals("commission_rate", q.get("sort_by"));
        assertEquals("ITEM_NAME", q.get("search_type"));
        assertEquals("test", q.get("search_content"));
    }

    @Test
    void getOpenCampaignNotAddedProductEndToEnd() {
        GetOpenCampaignNotAddedProductRequest req =
                GetOpenCampaignNotAddedProductRequest.builder()
                        .pageSize(20)
                        .sortBy("-sales")
                        .searchType("ITEM_NAME")
                        .searchContent("test")
                        .build();
        ShopeeApiResponse<OpenCampaignNotAddedProductResult> resp =
                api().getOpenCampaignNotAddedProduct(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        OpenCampaignNotAddedProductResult data = resp.requireData();
        assertEquals(Integer.valueOf(100), data.getTotalCount());
        assertTrue(data.getHasMore());
        OpenCampaignNotAddedProductResult.ItemEntry item =
                data.getItemList().get(0);
        assertEquals(Long.valueOf(123L), item.getItemId());
        assertEquals(Long.valueOf(123L), item.getSales());
        assertEquals("29.12", item.getDisplayPrice());
        assertEquals(Long.valueOf(19999L), item.getStock());
        assertEquals(Boolean.FALSE, item.getIsInBlacklist());
        assertEquals(Boolean.TRUE, item.getWithOpenCampaign());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_open_campaign_not_added_product", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("-sales", q.get("sort_by"));
    }

    @Test
    void getOpenCampaignBatchTaskResultEndToEnd() {
        GetOpenCampaignBatchTaskResultRequest req =
                GetOpenCampaignBatchTaskResultRequest.builder().taskId(TASK_ID).build();
        ShopeeApiResponse<OpenCampaignBatchTaskResult> resp =
                api().getOpenCampaignBatchTaskResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        OpenCampaignBatchTaskResult data = resp.requireData();
        assertEquals("Doing", data.getStatus());
        assertEquals(Integer.valueOf(80), data.getProgressRate());
        assertEquals("", data.getFailReason());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_open_campaign_batch_task_result", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(TASK_ID, q.get("task_id"));
    }

    @Test
    void getOptimizationSuggestionProductEndToEnd() {
        GetOptimizationSuggestionProductRequest req =
                GetOptimizationSuggestionProductRequest.builder()
                        .pageNo(1)
                        .pageSize(20)
                        .rcmdReasonFilter("product_opportunities")
                        .build();
        ShopeeApiResponse<OptimizationSuggestionProductResult> resp =
                api().getOptimizationSuggestionProduct(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        OptimizationSuggestionProductResult data = resp.requireData();
        assertEquals(Integer.valueOf(1000), data.getTotal());
        assertTrue(data.getHasMore());
        OptimizationSuggestionProductResult.ItemEntry item =
                data.getItemList().get(0);
        assertEquals(Long.valueOf(123L), item.getItemId());
        assertEquals(Arrays.asList("severe_shortage", "high_popularity"),
                item.getRcmdReason());
        assertEquals(Float.valueOf(1.1f), item.getSuggestMinRate());
        assertEquals(Float.valueOf(1.2f), item.getPrefillSubsidyRate());
        assertEquals("1.23", item.getDisplayPrice());
        assertEquals(Boolean.TRUE, item.getHasSubsidyData());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_optimization_suggestion_product", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("product_opportunities", q.get("rcmd_reason_filter"));
    }

    @Test
    void batchGetProductsSuggestedRateEndToEnd() {
        BatchGetProductsSuggestedRateRequest req =
                BatchGetProductsSuggestedRateRequest.builder()
                        .itemIdList("1,12,123")
                        .build();
        ShopeeApiResponse<ProductsSuggestedRateResult> resp =
                api().batchGetProductsSuggestedRate(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ProductsSuggestedRateResult data = resp.requireData();
        assertEquals(1, data.getRates().size());
        assertEquals(Long.valueOf(123L), data.getRates().get(0).getItemId());
        assertEquals(Float.valueOf(1.1f), data.getRates().get(0).getMinRate());
        assertEquals(Float.valueOf(1.2f), data.getRates().get(0).getMaxRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/batch_get_products_suggested_rate", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1,12,123", q.get("item_id_list"));
    }

    @Test
    void getShopSuggestedRateEndToEnd() {
        ShopeeApiResponse<ShopSuggestedRateResult> resp =
                api().getShopSuggestedRate(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Float.valueOf(1.1f), resp.requireData().getMinRate());
        assertEquals(Float.valueOf(1.2f), resp.requireData().getMaxRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_shop_suggested_rate", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getAutoAddNewProductToggleStatusEndToEnd() {
        ShopeeApiResponse<AutoAddNewProductToggleStatusResult> resp =
                api().getAutoAddNewProductToggleStatus(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AutoAddNewProductToggleStatusResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getIsOpen());
        assertEquals(Float.valueOf(1.11f), data.getCommissionRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_auto_add_new_product_toggle_status", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void updateAutoAddNewProductSettingEndToEnd() {
        UpdateAutoAddNewProductSettingRequest req =
                UpdateAutoAddNewProductSettingRequest.builder()
                        .open(true)
                        .commissionRate(1.11f)
                        .build();
        ShopeeApiResponse<Void> resp =
                api().updateAutoAddNewProductSetting(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/update_auto_add_new_product_setting", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"open\":true"), c.body);
        assertTrue(c.body.contains("\"commission_rate\":1.11"), c.body);
    }

    // ------------------------------------------------------------------
    // targeted campaigns + affiliates
    // ------------------------------------------------------------------

    @Test
    void getTargetedCampaignAddableProductListEndToEnd() {
        GetTargetedCampaignAddableProductListRequest req =
                GetTargetedCampaignAddableProductListRequest.builder()
                        .pageSize(20)
                        .cursor("abcd")
                        .sortBy("-sales")
                        .searchType("ITEM_ID")
                        .searchContent("101,102")
                        .build();
        ShopeeApiResponse<TargetedCampaignAddableProductListResult> resp =
                api().getTargetedCampaignAddableProductList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        TargetedCampaignAddableProductListResult data = resp.requireData();
        assertEquals(Integer.valueOf(20), data.getTotalCount());
        assertEquals("abcd", data.getCursor());
        TargetedCampaignAddableProductListResult.ItemEntry item =
                data.getItemList().get(0);
        assertEquals(Long.valueOf(101L), item.getItemId());
        assertEquals("item a", item.getItemName());
        assertEquals(Long.valueOf(1554L), item.getSales());
        assertEquals("95250", item.getDisplayPrice());
        assertEquals(Long.valueOf(20L), item.getStock());
        assertEquals(Boolean.FALSE, item.getIsInBlacklist());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_targeted_campaign_addable_product_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("ITEM_ID", q.get("search_type"));
        assertEquals("101,102", q.get("search_content"));
    }

    @Test
    void getRecommendedAffiliateListEndToEnd() {
        GetRecommendedAffiliateListRequest req =
                GetRecommendedAffiliateListRequest.builder().pageSize(50).build();
        ShopeeApiResponse<RecommendedAffiliateListResult> resp =
                api().getRecommendedAffiliateList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        RecommendedAffiliateListResult data = resp.requireData();
        assertEquals(Integer.valueOf(200), data.getTotalCount());
        assertEquals(1, data.getAffiliateList().size());
        io.github.liroxlabs.shopee.api.ams.model.response.AffiliateEntry affiliate =
                data.getAffiliateList().get(0);
        assertEquals(Long.valueOf(12345678L), affiliate.getAffiliateId());
        assertEquals("affiliate a", affiliate.getAffiliateName());
        assertEquals("ss", affiliate.getUserName());
        assertEquals("", affiliate.getPortraitUrl());
        assertEquals("meta", affiliate.getPopularSocialMedia().getPlatform());
        assertEquals(Long.valueOf(0L),
                affiliate.getPopularSocialMedia().getFollowerCount());
        assertEquals("dafffd",
                affiliate.getSocialMedias().get(0).getSocialMediaUserName());
        assertEquals(Long.valueOf(12000L), affiliate.getTotalClick());
        assertEquals(Arrays.asList(200L, 400L), affiliate.getOrderRange());
        assertEquals(Arrays.asList(1000000000000L, 5000000000000L),
                affiliate.getGmvRange());
        assertEquals(Boolean.TRUE, affiliate.getIsOrangeTickKol());
        assertEquals(Arrays.asList(100013L, 100644L, 100010L),
                affiliate.getPromoteCategoryIds());
        io.github.liroxlabs.shopee.api.ams.model.response.AffiliateEntry
                .TopPopularContentEntry content =
                affiliate.getTopPopularContents().get(0);
        assertEquals("https://123456", content.getCoverUrl());
        assertEquals("", content.getMediaUrl());
        assertEquals(Long.valueOf(12345678L),
                affiliate.getTopSellingProducts().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_recommended_affiliate_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("50", q.get("page_size"));
    }

    @Test
    void getManagedAffiliateListEndToEnd() {
        GetManagedAffiliateListRequest req = GetManagedAffiliateListRequest.builder()
                .pageNo(1)
                .pageSize(20)
                .build();
        ShopeeApiResponse<ManagedAffiliateListResult> resp =
                api().getManagedAffiliateList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ManagedAffiliateListResult data = resp.requireData();
        assertEquals(Integer.valueOf(1000), data.getTotalCount());
        io.github.liroxlabs.shopee.api.ams.model.response.AffiliateEntry affiliate =
                data.getAffiliateList().get(0);
        assertEquals("affiliate b", affiliate.getAffiliateName());
        assertEquals("aads", affiliate.getUserName());
        assertEquals(Long.valueOf(1000L),
                affiliate.getPopularSocialMedia().getFollowerCount());
        assertEquals(Long.valueOf(10000L), affiliate.getTotalClick());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_managed_affiliate_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("20", q.get("page_size"));
    }

    @Test
    void queryAffiliateListEndToEnd() {
        QueryAffiliateListRequest req = QueryAffiliateListRequest.builder()
                .queryType(1)
                .affiliateIdList("1,2,3")
                .build();
        ShopeeApiResponse<QueryAffiliateListResult> resp =
                api().queryAffiliateList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryAffiliateListResult data = resp.requireData();
        assertEquals(Integer.valueOf(200), data.getTotalCount());
        // The doc sample carries affiliate_list as a single object; the SDK
        // normalizes it to a list.
        assertEquals(1, data.getAffiliateList().size());
        assertEquals(Long.valueOf(12345678L),
                data.getAffiliateList().get(0).getAffiliateId());
        assertEquals("dafffd",
                data.getAffiliateList().get(0).getSocialMedias().get(0)
                        .getSocialMediaUserName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/query_affiliate_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("query_type"));
        assertEquals("1,2,3", q.get("affiliate_id_list"));
    }

    @Test
    void createNewTargetedCampaignEndToEnd() {
        CreateNewTargetedCampaignRequest.ItemRateEntry item =
                new CreateNewTargetedCampaignRequest.ItemRateEntry(101L, 1.1f);
        CreateNewTargetedCampaignRequest.AffiliateIdEntry affiliate =
                new CreateNewTargetedCampaignRequest.AffiliateIdEntry(11301234567L);
        CreateNewTargetedCampaignRequest req =
                CreateNewTargetedCampaignRequest.builder()
                        .campaignName("CAMPAIGN_NAME")
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .isSetBudget(true)
                        .budget(500000.0f)
                        .sellerMessage("Hello, pleasant cooperation.")
                        .itemList(Arrays.asList(item))
                        .affiliateList(Arrays.asList(affiliate))
                        .build();
        ShopeeApiResponse<CreateNewTargetedCampaignResult> resp =
                api().createNewTargetedCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CreateNewTargetedCampaignResult data = resp.requireData();
        assertEquals(Long.valueOf(101L), data.getCampaignId());
        assertEquals(1, data.getFailItemList().size());
        assertEquals(Long.valueOf(102L), data.getFailItemList().get(0).getItemId());
        assertTrue(data.getFailAffiliateList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/create_new_targeted_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_name\":\"CAMPAIGN_NAME\""), c.body);
        assertTrue(c.body.contains("\"budget\":500000.0"), c.body);
        assertTrue(c.body.contains("\"item_id\":101"), c.body);
        assertTrue(c.body.contains("\"rate\":1.1"), c.body);
        assertTrue(c.body.contains("\"affiliate_id\":11301234567"), c.body);
    }

    @Test
    void getTargetedCampaignListEndToEnd() {
        GetTargetedCampaignListRequest req = GetTargetedCampaignListRequest.builder()
                .pageNo(1)
                .pageSize(20)
                .campaignIdList("101,102,103")
                .campaignName("campaign a")
                .campaignStatus("Upcoming")
                .periodStartTime(1735660800L)
                .periodEndTime(32503651199L)
                .itemId(101L)
                .itemName("product a")
                .build();
        ShopeeApiResponse<TargetedCampaignListResult> resp =
                api().getTargetedCampaignList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        TargetedCampaignListResult data = resp.requireData();
        assertEquals(Integer.valueOf(30), data.getTotalCount());
        TargetedCampaignListResult.CampaignEntry campaign =
                data.getCampaignList().get(0);
        assertEquals(Long.valueOf(101L), campaign.getCampaignId());
        assertEquals("campaign a", campaign.getCampaignName());
        assertEquals("Ongoing", campaign.getCampaignStatus());
        assertEquals("Seller", campaign.getCampaignSource());
        assertEquals("example@example.com", campaign.getLastEditor());
        assertEquals(Integer.valueOf(20), campaign.getAffiliateCount());
        assertEquals(Float.valueOf(10.0f), campaign.getMinRate());
        assertEquals(Float.valueOf(25.0f), campaign.getMaxRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_targeted_campaign_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("101,102,103", q.get("campaign_id_list"));
        assertEquals("Upcoming", q.get("campaign_status"));
        assertEquals("101", q.get("item_id"));
    }

    @Test
    void getTargetedCampaignSettingsEndToEnd() {
        GetTargetedCampaignSettingsRequest req =
                GetTargetedCampaignSettingsRequest.builder().campaignId(101L).build();
        ShopeeApiResponse<TargetedCampaignSettingsResult> resp =
                api().getTargetedCampaignSettings(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        TargetedCampaignSettingsResult data = resp.requireData();
        assertEquals("campaign name", data.getCampaignName());
        assertEquals("Ongoing", data.getCommissionStatus());
        assertEquals(Boolean.TRUE, data.getIsSetBudget());
        assertEquals(Float.valueOf(10000.0f), data.getBudget());
        assertEquals(Float.valueOf(500.5f), data.getBudgetCost());
        assertEquals("Hello, pleasant cooperation.", data.getSellerMessage());
        assertEquals(1, data.getAffiliateList().size());
        assertEquals(Long.valueOf(11301234567L),
                data.getAffiliateList().get(0).getAffiliateId());
        TargetedCampaignSettingsResult.ItemEntry item = data.getItemList().get(0);
        assertEquals(Long.valueOf(101L), item.getItemId());
        assertEquals(Float.valueOf(1.1f), item.getRate());
        assertEquals(1, item.getCommissionProtectionList().size());
        assertEquals(Float.valueOf(1.1f),
                item.getCommissionProtectionList().get(0).getCommissionRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_targeted_campaign_settings", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("101", q.get("campaign_id"));
    }

    @Test
    void updateBasicInfoOfTargetedCampaignEndToEnd() {
        UpdateBasicInfoOfTargetedCampaignRequest req =
                UpdateBasicInfoOfTargetedCampaignRequest.builder()
                        .campaignId(101L)
                        .campaignName("campaign a")
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .isSetBudget(true)
                        .budget(10000.0f)
                        .build();
        ShopeeApiResponse<Void> resp =
                api().updateBasicInfoOfTargetedCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/update_basic_info_of_targeted_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":101"), c.body);
        assertTrue(c.body.contains("\"is_set_budget\":true"), c.body);
        assertTrue(c.body.contains("\"budget\":10000.0"), c.body);
    }

    @Test
    void editProductListOfTargetedCampaignEndToEnd() {
        CreateNewTargetedCampaignRequest.ItemRateEntry item =
                new CreateNewTargetedCampaignRequest.ItemRateEntry(101L, 1.1f);
        EditProductListOfTargetedCampaignRequest req =
                EditProductListOfTargetedCampaignRequest.builder()
                        .campaignId(101L)
                        .editType("add")
                        .itemList(Arrays.asList(item))
                        .build();
        ShopeeApiResponse<EditProductListOfTargetedCampaignResult> resp =
                api().editProductListOfTargetedCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        EditProductListOfTargetedCampaignResult data = resp.requireData();
        assertEquals(1, data.getFailItemList().size());
        assertEquals(Long.valueOf(102L), data.getFailItemList().get(0).getItemId());
        assertEquals("item_not_in_campaign",
                data.getFailItemList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/edit_product_list_of_targeted_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"edit_type\":\"add\""), c.body);
        assertTrue(c.body.contains("\"item_id\":101"), c.body);
    }

    @Test
    void editAffiliateListOfTargetedCampaignEndToEnd() {
        CreateNewTargetedCampaignRequest.AffiliateIdEntry affiliate =
                new CreateNewTargetedCampaignRequest.AffiliateIdEntry(11301234567L);
        EditAffiliateListOfTargetedCampaignRequest req =
                EditAffiliateListOfTargetedCampaignRequest.builder()
                        .campaignId(101L)
                        .editType("add")
                        .affiliateList(Arrays.asList(affiliate))
                        .build();
        ShopeeApiResponse<EditAffiliateListOfTargetedCampaignResult> resp =
                api().editAffiliateListOfTargetedCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        EditAffiliateListOfTargetedCampaignResult data = resp.requireData();
        assertEquals(1, data.getFailAffiliateList().size());
        assertEquals(Long.valueOf(11301234568L),
                data.getFailAffiliateList().get(0).getAffiliateId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/edit_affiliate_list_of_targeted_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"edit_type\":\"add\""), c.body);
        assertTrue(c.body.contains("\"affiliate_id\":11301234567"), c.body);
    }

    @Test
    void terminateTargetedCampaignEndToEnd() {
        TerminateTargetedCampaignRequest req =
                TerminateTargetedCampaignRequest.builder().campaignId(101L).build();
        ShopeeApiResponse<Void> resp =
                api().terminateTargetedCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ams/terminate_targeted_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":101"), c.body);
    }

    // ------------------------------------------------------------------
    // performance + reports
    // ------------------------------------------------------------------

    @Test
    void getPerformanceDataUpdateTimeEndToEnd() {
        GetPerformanceDataUpdateTimeRequest req =
                GetPerformanceDataUpdateTimeRequest.builder()
                        .markerType("AmsMarker")
                        .build();
        ShopeeApiResponse<PerformanceDataUpdateTimeResult> resp =
                api().getPerformanceDataUpdateTime(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("2025-08-19", resp.requireData().getLastReportDate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_performance_data_update_time", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("AmsMarker", q.get("marker_type"));
    }

    @Test
    void getShopPerformanceEndToEnd() {
        GetShopPerformanceRequest req = GetShopPerformanceRequest.builder()
                .periodType("Last30d")
                .startDate("20250801")
                .endDate("20250831")
                .orderType("ConfirmedOrder")
                .channel("AllChannel")
                .build();
        ShopeeApiResponse<ShopPerformanceResult> resp =
                api().getShopPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ShopPerformanceResult data = resp.requireData();
        assertEquals("15000", data.getSales());
        assertEquals(Long.valueOf(9684221L), data.getGrossItemSold());
        assertEquals(Long.valueOf(68L), data.getOrders());
        assertEquals(Long.valueOf(1564852L), data.getClicks());
        assertEquals("2000", data.getEstCommission());
        assertEquals("18.8", data.getRoi());
        assertEquals(Long.valueOf(894L), data.getTotalBuyers());
        assertEquals(Long.valueOf(260L), data.getNewBuyers());
        assertEquals("20250801-20250831", data.getFetchedDateRange());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_shop_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Last30d", q.get("period_type"));
        assertEquals("20250801", q.get("start_date"));
        assertEquals("ConfirmedOrder", q.get("order_type"));
        assertEquals("AllChannel", q.get("channel"));
    }

    @Test
    void getProductPerformanceEndToEnd() {
        GetProductPerformanceRequest req = GetProductPerformanceRequest.builder()
                .periodType("Last30d")
                .startDate("20250801")
                .endDate("20250831")
                .pageNo(1)
                .pageSize(20)
                .orderType("ConfirmedOrder")
                .channel("AllChannel")
                .itemId(123L)
                .build();
        ShopeeApiResponse<ProductPerformanceResult> resp =
                api().getProductPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ProductPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(589L), data.getTotalCount());
        assertEquals(Boolean.FALSE, data.getHasMore());
        ProductPerformanceResult.PerformanceEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(14016184405L), entry.getItemId());
        assertEquals("150000", entry.getSales());
        assertEquals(Long.valueOf(4895L), entry.getItemsSold());
        assertEquals("5898", entry.getEstCommission());
        assertEquals("18.8", entry.getRoi());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_product_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("123", q.get("item_id"));
    }

    @Test
    void getAffiliatePerformanceEndToEnd() {
        GetAffiliatePerformanceRequest req = GetAffiliatePerformanceRequest.builder()
                .periodType("Last30d")
                .startDate("20250801")
                .endDate("20250831")
                .pageNo(1)
                .pageSize(20)
                .orderType("ConfirmedOrder")
                .channel("AllChannel")
                .affiliateId(16142330000L)
                .build();
        ShopeeApiResponse<AffiliatePerformanceResult> resp =
                api().getAffiliatePerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AffiliatePerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(589L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        AffiliatePerformanceResult.PerformanceEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(11146330000L), entry.getAffiliateId());
        assertEquals("id0807.9", entry.getAffiliateName());
        assertEquals("interspaceindonesia", entry.getAffiliateUsername());
        assertEquals("47190", entry.getSales());
        assertEquals("46.8", entry.getRoi());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_affiliate_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("16142330000", q.get("affiliate_id"));
    }

    @Test
    void getContentPerformanceEndToEnd() {
        GetContentPerformanceRequest req = GetContentPerformanceRequest.builder()
                .periodType("Last30d")
                .startDate("20250801")
                .endDate("20250831")
                .pageNo(1)
                .pageSize(20)
                .orderType("ConfirmedOrder")
                .channel("ShopeeVideo")
                .affiliateId(11146330000L)
                .itemId(14016184405L)
                .build();
        ShopeeApiResponse<ContentPerformanceResult> resp =
                api().getContentPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ContentPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(789L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        ContentPerformanceResult.PerformanceEntry entry = data.getList().get(0);
        assertEquals("2056471137109586", entry.getContentId());
        assertEquals(Long.valueOf(1753376400L), entry.getPostTime());
        assertEquals(Integer.valueOf(114812), entry.getViews());
        assertEquals(Integer.valueOf(93), entry.getLikes());
        assertEquals(Integer.valueOf(45), entry.getComments());
        assertEquals("78445100", entry.getSales());
        assertEquals("ShopeeVideo", entry.getChannel());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_content_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("ShopeeVideo", q.get("channel"));
        assertEquals("14016184405", q.get("item_id"));
    }

    @Test
    void getCampaignKeyMetricsPerformanceEndToEnd() {
        GetCampaignKeyMetricsPerformanceRequest req =
                GetCampaignKeyMetricsPerformanceRequest.builder()
                        .periodType("Last30d")
                        .startDate("20250801")
                        .endDate("20250831")
                        .build();
        ShopeeApiResponse<CampaignKeyMetricsPerformanceResult> resp =
                api().getCampaignKeyMetricsPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CampaignKeyMetricsPerformanceResult data = resp.requireData();
        CampaignKeyMetricsPerformanceResult.KeyMetricsEntry open =
                data.getOpenCampaignKeyMetircs();
        assertEquals(Long.valueOf(34L), open.getAffiliates());
        assertEquals(Long.valueOf(44L), open.getItemsSold());
        assertEquals("3233454", open.getSales());
        assertEquals("5675675", open.getEstCommission());
        CampaignKeyMetricsPerformanceResult.KeyMetricsEntry targeted =
                data.getTargetedCampaignKeyMetircs();
        assertEquals(Long.valueOf(56L), targeted.getItemsSold());
        assertEquals("46775", targeted.getEstCommission());
        assertEquals("20250801-20250831", data.getFetchedDateRange());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_campaign_key_metrics_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Last30d", q.get("period_type"));
    }

    @Test
    void getOpenCampaignPerformanceEndToEnd() {
        GetOpenCampaignPerformanceRequest req =
                GetOpenCampaignPerformanceRequest.builder()
                        .periodType("Last30d")
                        .startDate("20250801")
                        .endDate("20250831")
                        .pageNo(1)
                        .pageSize(20)
                        .itemId(0L)
                        .build();
        ShopeeApiResponse<OpenCampaignPerformanceResult> resp =
                api().getOpenCampaignPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        OpenCampaignPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(987L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        OpenCampaignPerformanceResult.PerformanceEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(22256739793L), entry.getItemId());
        assertEquals(Long.valueOf(15L), entry.getAffiliates());
        assertEquals("87255952", entry.getSales());
        assertEquals(Long.valueOf(4587L), entry.getItemSold());
        assertEquals("5881", entry.getEstCommission());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_open_campaign_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("item_id"));
    }

    @Test
    void getTargetedCampaignPerformanceEndToEnd() {
        GetTargetedCampaignPerformanceRequest req =
                GetTargetedCampaignPerformanceRequest.builder()
                        .periodType("Last30d")
                        .startDate("20250801")
                        .endDate("20250831")
                        .pageNo(1)
                        .pageSize(20)
                        .campaignId(0L)
                        .build();
        ShopeeApiResponse<TargetedCampaignPerformanceResult> resp =
                api().getTargetedCampaignPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        TargetedCampaignPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(589L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        TargetedCampaignPerformanceResult.PerformanceEntry entry =
                data.getList().get(0);
        assertEquals(Long.valueOf(25109087L), entry.getCampaignId());
        assertEquals(Long.valueOf(199L), entry.getAffiliates());
        assertEquals("4851", entry.getSales());
        assertEquals("sysy", entry.getCampaignName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_targeted_campaign_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("campaign_id"));
    }

    @Test
    void getConversionReportEndToEnd() {
        GetConversionReportRequest req = GetConversionReportRequest.builder()
                .pageNo(1)
                .pageSize(20)
                .orderSn("YSWVY8D7OU")
                .affiliateId(11346460002L)
                .itemId(3903624400L)
                .itemName("item1")
                .l1CategoryId(104136L)
                .l2CategoryId(241360L)
                .l3CategoryId(404136L)
                .orderStatus("Unpaid")
                .verifiedStatus("Unverified")
                .buyerStatus("New")
                .attrCampaignId(18017L)
                .campaignPartner("auto.1")
                .sellerCampaignType("TargetCampaign")
                .deductionStatus("PendingDeduction")
                .deductionMethod("OrderEscrow")
                .placeOrderTimeStart(1753459200L)
                .placeOrderTimeEnd(1756051199L)
                .orderCompletedTimeStart(1753459200L)
                .orderCompletedTimeEnd(1756051199L)
                .conversionCompletedTimeStart(1753459200L)
                .conversionCompletedTimeEnd(1756051199L)
                .amsDeductionTimeStart(1753459200L)
                .amsDeductionTimeEnd(1756051199L)
                .build();
        ShopeeApiResponse<ConversionReportResult> resp =
                api().getConversionReport(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ConversionReportResult data = resp.requireData();
        assertEquals(Long.valueOf(345L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        io.github.liroxlabs.shopee.api.ams.model.response.OrderReportEntry order =
                data.getList().get(0);
        assertEquals("YSWVY8D7OU", order.getOrderSn());
        assertEquals("Pending", order.getOrderStatus());
        assertEquals("2025/8/10 15:36:22", order.getPlaceOrderTime());
        assertEquals(Long.valueOf(11393990003L), order.getAffiliateId());
        assertEquals("auto.id.108", order.getLinkedMcn());
        assertEquals("2999.7", order.getOrderBrandCommission());
        assertEquals("testid.mcn.0", order.getCampaignPartner());
        io.github.liroxlabs.shopee.api.ams.model.response.OrderReportEntry
                .OrderItemEntry item = order.getItems().get(0);
        assertEquals(Long.valueOf(3903624400L), item.getItemId());
        assertEquals(Long.valueOf(1232348722L), item.getModelId());
        assertEquals("36262963_0_0", item.getPromotionId());
        assertEquals(Long.valueOf(9090L), item.getPrice());
        assertEquals("Seller Open Campaign", item.getSellerCampaignType());
        assertEquals(Long.valueOf(1130273167000412L), item.getAttrCampaignId());
        assertEquals("50", item.getRefundAmount());
        assertEquals("899.91", item.getItemBrandCommission());
        assertEquals("10%", item.getItemBrandCommissionRateToAffiliate());
        assertEquals("33%", item.getItemBrandCommissionRateToMcn());
        assertEquals("125.98", item.getSellerServiceFee());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_conversion_report", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("YSWVY8D7OU", q.get("order_sn"));
        assertEquals("11346460002", q.get("affiliate_id"));
        assertEquals("Unpaid", q.get("order_status"));
        assertEquals("auto.1", q.get("campaign_partner"));
        assertEquals("1753459200", q.get("place_order_time_start"));
        assertEquals("1756051199", q.get("ams_deduction_time_end"));
    }

    @Test
    void getValidationListEndToEnd() {
        ShopeeApiResponse<ValidationListResult> resp =
                api().getValidationList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ValidationListResult data = resp.requireData();
        assertEquals(1, data.getValidationList().size());
        ValidationListResult.ValidationEntry entry =
                data.getValidationList().get(0);
        assertEquals("363636002508", entry.getValidationId());
        assertEquals(Integer.valueOf(1), entry.getPaymentMethod());
        assertEquals(Integer.valueOf(202508), entry.getValidationMonth());
        assertEquals("ShopeeManaged", entry.getCampaignSource());
        assertEquals(Float.valueOf(300.0f), entry.getOnlineBill().getTotalAmount());
        assertEquals(Integer.valueOf(2), entry.getOnlineBill().getBillStatus());
        assertEquals(Long.valueOf(0L), entry.getOnlineBill().getPendingAmount());
        ValidationListResult.OfflineBillEntry offline =
                entry.getOfflineBills().get(0);
        assertEquals(Integer.valueOf(202507), offline.getOrderPlaceMonth());
        assertEquals(Float.valueOf(420.5f), offline.getTotalAmount());
        assertEquals(Float.valueOf(200.0f), offline.getCommissionAmount());
        assertEquals(Float.valueOf(220.0f), offline.getCommissionAmountAfterTax());
        assertEquals(Float.valueOf(200.5f), offline.getAmsCreditDeductedAmount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_validation_list", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getValidationReportEndToEnd() {
        GetValidationReportRequest req = GetValidationReportRequest.builder()
                .pageNo(1)
                .pageSize(20)
                .validationId("602516439202502")
                .validationMonth(202502)
                .campaignSource("ShopeeManaged")
                .orderSn("CWTUQ80EF9")
                .l1CategoryId(104136L)
                .l2CategoryId(241360L)
                .l3CategoryId(404136L)
                .itemId(3702824955L)
                .itemName("item1")
                .verifiedStatus("Valid")
                .attrCampaignId(18071L)
                .placeOrderTimeStart(1753459200L)
                .placeOrderTimeEnd(1756051199L)
                .build();
        ShopeeApiResponse<ValidationReportResult> resp =
                api().getValidationReport(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ValidationReportResult data = resp.requireData();
        assertEquals(Long.valueOf(345L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        io.github.liroxlabs.shopee.api.ams.model.response.OrderReportEntry order =
                data.getList().get(0);
        assertEquals("YSWVY8D7OU", order.getOrderSn());
        assertEquals("Shopeevideo", order.getChannel());
        assertEquals("testid.mcn.0", order.getCampaignPartner());
        io.github.liroxlabs.shopee.api.ams.model.response.OrderReportEntry
                .OrderItemEntry item = order.getItems().get(0);
        assertEquals(Long.valueOf(90L), item.getPrice());
        assertEquals("899.98", item.getItemBrandCommissionToAffiliate());
        assertEquals("233.8", item.getItemBrandCommissionToMcn());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ams/get_validation_report", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("602516439202502", q.get("validation_id"));
        assertEquals("202502", q.get("validation_month"));
        assertEquals("ShopeeManaged", q.get("campaign_source"));
        assertEquals("CWTUQ80EF9", q.get("order_sn"));
        assertEquals("Valid", q.get("verified_status"));
        assertEquals("18071", q.get("attr_campaign_id"));
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void addAllProductsRejectsMissingCommissionRate() {
        assertThrows(IllegalArgumentException.class, () ->
                AddAllProductsToOpenCampaignRequest.builder()
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build());
    }

    @Test
    void batchAddProductsRejectsOversizedList() {
        List<Long> tooMany = new ArrayList<Long>();
        for (long i = 0; i < BatchAddProductsToOpenCampaignRequest.MAX_ITEM_IDS + 1; i++) {
            tooMany.add(i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                BatchAddProductsToOpenCampaignRequest.builder()
                        .itemIdList(tooMany)
                        .commissionRate(1.1f)
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .build());
    }

    @Test
    void batchRemoveRejectsEmptyCampaignIds() {
        assertThrows(IllegalArgumentException.class, () ->
                BatchRemoveProductsOpenCampaignSettingRequest.builder()
                        .campaignIds(new ArrayList<Long>())
                        .build());
    }

    @Test
    void getOpenCampaignAddedProductRejectsInvalidSearchType() {
        assertThrows(IllegalArgumentException.class, () ->
                GetOpenCampaignAddedProductRequest.builder()
                        .pageSize(20)
                        .searchType("BOGUS")
                        .build());
    }

    @Test
    void getOpenCampaignBatchTaskResultRejectsMissingTaskId() {
        assertThrows(IllegalArgumentException.class, () ->
                GetOpenCampaignBatchTaskResultRequest.builder()
                        .taskId("  ")
                        .build());
    }

    @Test
    void batchGetProductsSuggestedRateRejectsOversizedList() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < BatchGetProductsSuggestedRateRequest.MAX_ITEM_IDS + 1; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                BatchGetProductsSuggestedRateRequest.builder()
                        .itemIdList(sb.toString())
                        .build());
    }

    @Test
    void updateAutoAddRejectsMissingToggle() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateAutoAddNewProductSettingRequest.builder()
                        .commissionRate(1.1f)
                        .build());
    }

    @Test
    void getTargetedCampaignListRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                GetTargetedCampaignListRequest.builder()
                        .pageNo(1)
                        .pageSize(20)
                        .campaignStatus("Bogus")
                        .build());
    }

    @Test
    void queryAffiliateListRejectsInvalidQueryType() {
        assertThrows(IllegalArgumentException.class, () ->
                QueryAffiliateListRequest.builder()
                        .queryType(3)
                        .build());
    }

    @Test
    void queryAffiliateListType1RequiresIdList() {
        assertThrows(IllegalArgumentException.class, () ->
                QueryAffiliateListRequest.builder()
                        .queryType(1)
                        .build());
    }

    @Test
    void queryAffiliateListType2RequiresName() {
        assertThrows(IllegalArgumentException.class, () ->
                QueryAffiliateListRequest.builder()
                        .queryType(2)
                        .build());
    }

    @Test
    void getManagedAffiliateListRejectsOversizedPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetManagedAffiliateListRequest.builder()
                        .pageNo(1)
                        .pageSize(GetManagedAffiliateListRequest.MAX_PAGE_SIZE + 1)
                        .build());
    }

    @Test
    void createNewTargetedCampaignRejectsEmptyItemList() {
        CreateNewTargetedCampaignRequest.AffiliateIdEntry affiliate =
                new CreateNewTargetedCampaignRequest.AffiliateIdEntry(11301234567L);
        assertThrows(IllegalArgumentException.class, () ->
                CreateNewTargetedCampaignRequest.builder()
                        .campaignName("CAMPAIGN_NAME")
                        .periodStartTime(1735660800L)
                        .periodEndTime(32503651199L)
                        .isSetBudget(true)
                        .budget(100.0f)
                        .sellerMessage("hi")
                        .itemList(new ArrayList<CreateNewTargetedCampaignRequest.ItemRateEntry>())
                        .affiliateList(Arrays.asList(affiliate))
                        .build());
    }

    @Test
    void editProductListRejectsInvalidEditType() {
        CreateNewTargetedCampaignRequest.ItemRateEntry item =
                new CreateNewTargetedCampaignRequest.ItemRateEntry(101L, 1.1f);
        assertThrows(IllegalArgumentException.class, () ->
                EditProductListOfTargetedCampaignRequest.builder()
                        .campaignId(101L)
                        .editType("replace")
                        .itemList(Arrays.asList(item))
                        .build());
    }

    @Test
    void editAffiliateListRejectsInvalidEditType() {
        CreateNewTargetedCampaignRequest.AffiliateIdEntry affiliate =
                new CreateNewTargetedCampaignRequest.AffiliateIdEntry(11301234567L);
        assertThrows(IllegalArgumentException.class, () ->
                EditAffiliateListOfTargetedCampaignRequest.builder()
                        .campaignId(101L)
                        .editType("update")
                        .affiliateList(Arrays.asList(affiliate))
                        .build());
    }

    @Test
    void getPerformanceDataUpdateTimeRejectsInvalidMarker() {
        assertThrows(IllegalArgumentException.class, () ->
                GetPerformanceDataUpdateTimeRequest.builder()
                        .markerType("BogusMarker")
                        .build());
    }

    @Test
    void getShopPerformanceRejectsInvalidPeriodType() {
        assertThrows(IllegalArgumentException.class, () ->
                GetShopPerformanceRequest.builder()
                        .periodType("Quarter")
                        .startDate("20250801")
                        .endDate("20250831")
                        .orderType("ConfirmedOrder")
                        .channel("AllChannel")
                        .build());
    }

    @Test
    void getShopPerformanceRejectsInvalidDateFormat() {
        assertThrows(IllegalArgumentException.class, () ->
                GetShopPerformanceRequest.builder()
                        .periodType("Last30d")
                        .startDate("2025-08-01")
                        .endDate("20250831")
                        .orderType("ConfirmedOrder")
                        .channel("AllChannel")
                        .build());
    }

    @Test
    void getContentPerformanceRejectsAllChannel() {
        assertThrows(IllegalArgumentException.class, () ->
                GetContentPerformanceRequest.builder()
                        .periodType("Last30d")
                        .startDate("20250801")
                        .endDate("20250831")
                        .pageNo(1)
                        .pageSize(20)
                        .orderType("ConfirmedOrder")
                        .channel("AllChannel")
                        .affiliateId(1L)
                        .itemId(2L)
                        .build());
    }

    @Test
    void getConversionReportRejectsOversizedPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetConversionReportRequest.builder()
                        .pageNo(1)
                        .pageSize(GetConversionReportRequest.MAX_PAGE_SIZE + 1)
                        .build());
    }

    @Test
    void getConversionReportRejectsPageProductOverflow() {
        assertThrows(IllegalArgumentException.class, () ->
                GetConversionReportRequest.builder()
                        .pageNo(10001)
                        .pageSize(1)
                        .build());
    }

    @Test
    void getValidationReportRejectsInvalidCampaignSource() {
        assertThrows(IllegalArgumentException.class, () ->
                GetValidationReportRequest.builder()
                        .pageNo(1)
                        .pageSize(20)
                        .campaignSource("Bogus")
                        .build());
    }
}