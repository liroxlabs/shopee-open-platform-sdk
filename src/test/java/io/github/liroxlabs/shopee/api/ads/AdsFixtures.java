package io.github.liroxlabs.shopee.api.ads;

/**
 * Canned response fixtures for the Ads module tests. Each
 * constant is the official doc sample (response_sample[0]) of
 * the matching endpoint; doc placeholder envelopes ("-" or
 * description text) were normalized to the empty success
 * envelope, all payload values kept verbatim.
 */
public final class AdsFixtures {

    private AdsFixtures() {
    }

    public static final String CHECK_CREATE_GMS_PRODUCT_CAMPAIGN_ELIGIBILITY_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"is_eligible\": false,\n        \"reason\": \"exclusive_with_other_campaign\"\n    }\n}";

    public static final String CREATE_GMS_PRODUCT_CAMPAIGN_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 12343253\n    }\n}";

    public static final String CREATE_MANUAL_PRODUCT_ADS_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"campaign_id\": 123\n        }\n    ]\n}";

    public static final String EDIT_GMS_ITEM_PRODUCT_CAMPAIGN_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 0\n    }\n}";

    public static final String EDIT_GMS_PRODUCT_CAMPAIGN_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 12412412\n    }\n}";

    public static final String EDIT_MANUAL_PRODUCT_AD_KEYWORDS_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"campaign_id\": 123,\n            \"failed_edits\": [\n                {\n                    \"keyword\": \"keyword\",\n                    \"error\": \"\",\n                    \"message\": \"\"\n                }\n            ]\n        }\n    ]\n}";

    public static final String EDIT_MANUAL_PRODUCT_ADS_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"campaign_id\": 123\n        }\n    ]\n}";

    public static final String GET_ADS_FACIL_SHOP_RATE_OK =
            "{\n    \"rate\": 5.5,\n    \"update_at\": 1689052069\n}";

    public static final String GET_ALL_CPC_ADS_DAILY_PERFORMANCE_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"date\": \"17-03-2021\",\n            \"impression\": 123456,\n            \"clicks\": 123456,\n            \"ctr\": 1.23,\n            \"direct_order\": 123456,\n            \"broad_order\": 123456,\n            \"direct_conversions\": 1.23,\n            \"broad_conversions\": 1.23,\n            \"direct_item_sold\": 123,\n            \"broad_item_sold\": 123,\n            \"direct_gmv\": 1.23,\n            \"broad_gmv\": 1.23,\n            \"expense\": 1.23,\n            \"cost_per_conversion\": 1.23,\n            \"direct_roas\": 1.23,\n            \"broad_roas\": 1.23\n        }\n    ]\n}";

    public static final String GET_ALL_CPC_ADS_HOURLY_PERFORMANCE_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"hour\": 13,\n            \"date\": \"17-03-2021\",\n            \"impression\": 123456,\n            \"clicks\": 123456,\n            \"ctr\": 1.23,\n            \"direct_order\": 123456,\n            \"broad_order\": 123456,\n            \"direct_conversions\": 1.23,\n            \"broad_conversions\": 1.23,\n            \"direct_item_sold\": 123,\n            \"broad_item_sold\": 123,\n            \"direct_gmv\": 1.23,\n            \"broad_gmv\": 1.23,\n            \"expense\": 1.23,\n            \"cost_per_conversion\": 1.23,\n            \"direct_roas\": 1.23,\n            \"broad_roas\": 1.23\n        }\n    ]\n}";

    public static final String GET_CREATE_PRODUCT_AD_BUDGET_SUGGESTION_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"budget\": {\n            \"recommended_budget\": 20.5,\n            \"min_budget\": 15.2,\n            \"max_budget\": 30.1\n        }\n    }\n}";

    public static final String GET_GMS_CAMPAIGN_PERFORMANCE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 12412421,\n        \"report\": {\n            \"broad_cir\": 100.12,\n            \"broad_gmv\": 100.12,\n            \"broad_order\": 123,\n            \"broad_order_amount\": 123,\n            \"broad_roi\": 123.12,\n            \"clicks\": 123,\n            \"expense\": 123.12,\n            \"cpc\": 123.12,\n            \"cpdc\": 123.12,\n            \"cr\": 123.12,\n            \"direct_cr\": 123.12,\n            \"direct_cir\": 123.12,\n            \"direct_order\": 123,\n            \"direct_order_amount\": 123,\n            \"direct_roi\": 123.12,\n            \"impression\": 123.12\n        }\n    }\n}";

    public static final String GET_GMS_ITEM_PERFORMANCE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 0,\n        \"result_list\": [\n            {\n                \"item_id\": 12421412,\n                \"report\": {\n                    \"broad_cir\": 123.12,\n                    \"broad_gmv\": 123.12,\n                    \"broad_order\": 123,\n                    \"broad_order_amount\": 123,\n                    \"broad_roi\": 123.12,\n                    \"clicks\": 123,\n                    \"expense\": 123.12,\n                    \"cpc\": 123.12,\n                    \"cpdc\": 123.12,\n                    \"cr\": 123.12,\n                    \"direct_cr\": 123.12,\n                    \"direct_cir\": 123.12,\n                    \"direct_order\": 123,\n                    \"direct_order_amount\": 123,\n                    \"direct_roi\": 123.12,\n                    \"impression\": 123\n                }\n            }\n        ],\n        \"total\": 123,\n        \"has_next_page\": false\n    }\n}";

    public static final String GET_PRODUCT_CAMPAIGN_DAILY_PERFORMANCE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"shop_id\": 123,\n            \"region\": \"SG\",\n            \"campaign_list\": [\n                {\n                    \"campaign_id\": 12121,\n                    \"ad_type\": \"auto\",\n                    \"campaign_placement\": \"search\",\n                    \"ad_name\": \"name\",\n                    \"metrics_list\": [\n                        {\n                            \"date\": \"12-12-2023\",\n                            \"impression\": 111,\n                            \"clicks\": 222,\n                            \"ctr\": 12.23,\n                            \"expense\": 11.22,\n                            \"broad_gmv\": 1.2,\n                            \"broad_order\": 100,\n                            \"broad_order_amount\": 200,\n                            \"broad_roi\": 2.3,\n                            \"broad_cir\": 3.4,\n                            \"cr\": 4.5,\n                            \"cpc\": 5.6,\n                            \"direct_order\": 999,\n                            \"direct_order_amount\": 1111,\n                            \"direct_gmv\": 12.23,\n                            \"direct_roi\": 23.34,\n                            \"direct_cir\": 34.45,\n                            \"direct_cr\": 45.56,\n                            \"cpdc\": 56.67\n                        }\n                    ]\n                }\n            ]\n        }\n    ]\n}";

    public static final String GET_PRODUCT_CAMPAIGN_HOURLY_PERFORMANCE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"shop_id\": 123,\n            \"region\": \"SG\",\n            \"campaign_list\": [\n                {\n                    \"campaign_id\": 12121,\n                    \"ad_type\": \"auto\",\n                    \"campaign_placement\": \"search\",\n                    \"ad_name\": \"name\",\n                    \"metrics_list\": [\n                        {\n                            \"hour\": 14,\n                            \"date\": \"12-12-2023\",\n                            \"impression\": 111,\n                            \"clicks\": 222,\n                            \"ctr\": 12.23,\n                            \"expense\": 11.22,\n                            \"broad_gmv\": 1.2,\n                            \"broad_order\": 100,\n                            \"broad_order_amount\": 200,\n                            \"broad_roi\": 2.3,\n                            \"broad_cir\": 3.4,\n                            \"cr\": 4.5,\n                            \"cpc\": 5.6,\n                            \"direct_order\": 999,\n                            \"direct_order_amount\": 1111,\n                            \"direct_gmv\": 12.23,\n                            \"direct_roi\": 23.34,\n                            \"direct_cir\": 34.45,\n                            \"direct_cr\": 45.56,\n                            \"cpdc\": 56.67\n                        }\n                    ]\n                }\n            ]\n        }\n    ]\n}";

    public static final String GET_PRODUCT_LEVEL_CAMPAIGN_ID_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"shop_id\": 1234,\n        \"region\": \"SG\",\n        \"has_next_page\": true,\n        \"campaign_list\": [\n            {\n                \"ad_type\": \"auto\",\n                \"campaign_id\": 1234\n            }\n        ]\n    }\n}";

    public static final String GET_PRODUCT_LEVEL_CAMPAIGN_SETTING_INFO_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"shop_id\": 121212,\n        \"region\": \"SG\",\n        \"campaign_list\": [\n            {\n                \"campaign_id\": 11111,\n                \"common_info\": {\n                    \"ad_type\": \"auto\",\n                    \"ad_name\": \"name\",\n                    \"campaign_status\": \"ongoing\",\n                    \"bidding_method\": \"auto\",\n                    \"campaign_placement\": \"all\",\n                    \"campaign_budget\": 12.5,\n                    \"campaign_duration\": {\n                        \"start_time\": 1234567890,\n                        \"end_time\": 0\n                    },\n                    \"item_id_list\": [\n                        1\n                    ]\n                },\n                \"manual_bidding_info\": {\n                    \"enhanced_cpc\": true,\n                    \"selected_keywords\": [\n                        {\n                            \"keyword\": \"keyword\",\n                            \"status\": \"deleted\",\n                            \"match_type\": \"exact\",\n                            \"bid_price_per_click\": 10.5\n                        }\n                    ],\n                    \"discovery_ads_locations\": [\n                        {\n                            \"location\": \"daily_discover\",\n                            \"status\": \"active\",\n                            \"bid_price\": 11.5\n                        }\n                    ]\n                },\n                \"auto_bidding_info\": {\n                    \"roas_target\": 6.5\n                },\n                \"auto_product_ads_info\": [\n                    {\n                        \"product_name\": \"name1\",\n                        \"status\": \"learning\",\n                        \"item_id\": 1\n                    }\n                ]\n            }\n        ]\n    }\n}";

    public static final String GET_PRODUCT_RECOMMENDED_ROI_TARGET_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"exact\": {\n            \"percentile\": 50,\n            \"value\": 8.7\n        },\n        \"lower_bound\": {\n            \"percentile\": 80,\n            \"value\": 5.9\n        },\n        \"upper_bound\": {\n            \"percentile\": 20,\n            \"value\": 10.6\n        }\n    },\n    \"warning\": \"\"\n}";

    public static final String GET_RECOMMENDED_ITEM_LIST_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": [\n        {\n            \"item_id\": 1234,\n            \"item_status_list\": [\n                \"blocked\"\n            ],\n            \"sku_tag_list\": [\n                \"best selling\"\n            ],\n            \"ongoing_ad_type_list\": [\n                \"search ads\",\n                \"discovery ads\"\n            ]\n        }\n    ]\n}";

    public static final String GET_RECOMMENDED_KEYWORD_LIST_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"item_id\": 1111,\n        \"input_keyword\": \"keyword\",\n        \"suggested_keywords\": [\n            {\n                \"keyword\": \"keyword\",\n                \"quality_score\": 8,\n                \"search_volume\": 1234,\n                \"suggested_bid\": 12.34\n            }\n        ]\n    }\n}";

    public static final String GET_SHOP_TOGGLE_INFO_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"data_timestamp\": 1689052069,\n        \"auto_top_up\": true,\n        \"campaign_surge\": false\n    }\n}";

    public static final String GET_TOTAL_BALANCE_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"response\": {\n        \"data_timestamp\": 1689052069,\n        \"total_balance\": 123.55\n    }\n}";

    public static final String LIST_GMS_USER_DELETED_ITEM_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"campaign_id\": 12412412,\n        \"item_id_list\": [\n            112321324,\n            122323241,\n            2232142\n        ],\n        \"total\": 200\n    }\n}";

}
