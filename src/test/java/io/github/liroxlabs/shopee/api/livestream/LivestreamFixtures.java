package io.github.liroxlabs.shopee.api.livestream;

/**
 * Canned response fixtures for the Livestream module tests. Each
 * constant is the official doc sample (response_sample[0]) of
 * the matching endpoint; doc placeholder envelopes ("-" or
 * description text) were normalized to the empty success
 * envelope, all payload values kept verbatim.
 */
public final class LivestreamFixtures {

    private LivestreamFixtures() {
    }

    public static final String ADD_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String APPLY_ITEM_SET_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String BAN_USER_COMMENT_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String CREATE_SESSION_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"session_id\": 636732\n    }\n}";

    public static final String DELETE_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String DELETE_SHOW_ITEM_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String END_SESSION_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String GET_ITEM_COUNT_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"item_count\": 10,\n        \"max_item_count\": 100\n    }\n}";

    public static final String GET_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 0,\n        \"list\": [\n            {\n                \"item_no\": 1,\n                \"item_id\": 123,\n                \"shop_id\": 123,\n                \"name\": \"test\",\n                \"image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7\",\n                \"price_info\": {\n                    \"currency\": \"SGD\",\n                    \"current_price\": 100,\n                    \"original_price\": 120\n                },\n                \"affiliate_info\": {\n                    \"commission_rate\": 0.1,\n                    \"is_campaign\": true,\n                    \"campaign_mcn_name\": \"test\",\n                    \"campaign_start_time\": 1735870969,\n                    \"campaign_end_time\": 1735870969\n                }\n            }\n        ]\n    }\n}";

    public static final String GET_ITEM_SET_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 10,\n        \"list\": [\n            {\n                \"item_id\": 1,\n                \"shop_id\": 1,\n                \"name\": \"test\",\n                \"image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7\",\n                \"price_info\": {\n                    \"currency\": \"SGD\",\n                    \"current_price\": 100,\n                    \"original_price\": 120\n                },\n                \"affiliate_info\": {\n                    \"commission_rate\": 0.1,\n                    \"is_campaign\": true,\n                    \"campaign_mcn_name\": \"test\",\n                    \"campaign_start_time\": 1735870969,\n                    \"campaign_end_time\": 1735870969\n                }\n            }\n        ]\n    }\n}";

    public static final String GET_ITEM_SET_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 10,\n        \"list\": [\n            {\n                \"item_set_id\": 1,\n                \"item_set_name\": \"set\",\n                \"item_count\": 10\n            }\n        ]\n    }\n}";

    public static final String GET_LATEST_COMMENT_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"next_offset\": 321231,\n        \"list\": [\n            {\n                \"comment_id\": 273887178,\n                \"content\": \"hello\",\n                \"timestamp\": 1747744785,\n                \"user_id\": 123,\n                \"username\": \"user1\"\n            }\n        ]\n    }\n}";

    public static final String GET_LIKE_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 0,\n        \"list\": [\n            {\n                \"item_id\": 0,\n                \"shop_id\": 0,\n                \"name\": \"-\",\n                \"image_url\": \"-\",\n                \"price_info\": {\n                    \"currency\": \"-\",\n                    \"current_price\": 0.1,\n                    \"original_price\": 0.1\n                },\n                \"affiliate_info\": {\n                    \"commission_rate\": 0.1,\n                    \"is_campaign\": true,\n                    \"campaign_mcn_name\": \"-\",\n                    \"campaign_start_time\": 0,\n                    \"campaign_end_time\": 0\n                }\n            }\n        ]\n    }\n}";

    public static final String GET_RECENT_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 10,\n        \"list\": [\n            {\n                \"item_id\": 1,\n                \"shop_id\": 1,\n                \"name\": \"test\",\n                \"image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7\",\n                \"price_info\": {\n                    \"currency\": \"SGD\",\n                    \"current_price\": 100,\n                    \"original_price\": 110\n                },\n                \"affiliate_info\": {\n                    \"commission_rate\": 0.1,\n                    \"is_campaign\": true,\n                    \"campaign_mcn_name\": \"mcn\",\n                    \"campaign_start_time\": 1735870969,\n                    \"campaign_end_time\": 1735870969\n                }\n            }\n        ]\n    }\n}";

    public static final String GET_SESSION_DETAIL_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"session_id\": 6236215,\n        \"title\": \"test title\",\n        \"description\": \"test description\",\n        \"cover_image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9y7ly25ngg927\",\n        \"status\": 1,\n        \"share_url\": \"https://live.test.shopee.co.id/share?from=live&session=6905656\",\n        \"is_test\": false,\n        \"create_time\": 1747651742003,\n        \"update_time\": 1747651742003,\n        \"start_time\": 1747651742003,\n        \"end_time\": 1747651742003,\n        \"stream_url_list\": {\n            \"push_url\": \"rtmp://push-zl.lvb.test.shopee.co.id/live\",\n            \"push_key\": \"id-test-1987885338002432-6905656?zlSecret=61ef843a6d8e48357ac3d94db52447bf&zlTime=682FF4B1&pushDomain=push-zl.lvb.test.shopee.co.id&cdnID=ZENLAYER&session_id=6905656\",\n            \"play_url\": \"http://play-zl.livestream.test.shopee.co.id/live/id-test-1987885338002432-6905656.flv?auditkey=1.0~9EzaSlc1o3iNfkh_yixD-7yKuXaLPvJNR3CXbUw_8mN08xmA2QEcpACaVOBSP61kDO4cbhwVwM5B10kAms4mgKsTQJS-ji50MBDkH-m81cE~e298bae2599bf1447f21131e2d73a6baf97bd9edcbe460a17e09cdce2c80c40d&cdnID=ZENLAYER&expire_ts=1747714157\",\n            \"domain_id\": 57\n        }\n    }\n}";

    public static final String GET_SESSION_ITEM_METRIC_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"more\": true,\n        \"next_offset\": 10,\n        \"list\": [\n            {\n                \"item\": {\n                    \"item_id\": 1,\n                    \"shop_id\": 1,\n                    \"name\": \"test item\",\n                    \"image_url\": \"-\",\n                    \"price_info\": {\n                        \"currency\": \"SGD\",\n                        \"current_price\": 100,\n                        \"original_price\": 120\n                    }\n                },\n                \"metric\": {\n                    \"item_clicks\": 1,\n                    \"atc\": 1,\n                    \"sold_items\": 1\n                }\n            }\n        ]\n    }\n}";

    public static final String GET_SESSION_METRIC_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"gmv\": 1,\n        \"atc\": 1,\n        \"ctr\": 0.1,\n        \"co\": 0.1,\n        \"orders\": 1,\n        \"ccu\": 1,\n        \"engage_ccu_1m\": 1,\n        \"peak_ccu\": 1,\n        \"likes\": 1,\n        \"comments\": 1,\n        \"shares\": 1,\n        \"views\": 1,\n        \"avg_viewing_duration\": 1\n    }\n}";

    public static final String GET_SHOW_ITEM_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"has_show_item\": true,\n        \"item\": {\n            \"item_no\": 1,\n            \"item_id\": 123,\n            \"shop_id\": 123,\n            \"name\": \"test\",\n            \"image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7\",\n            \"price_info\": {\n                \"currency\": \"SGD\",\n                \"current_price\": 100,\n                \"original_price\": 120\n            }\n        }\n    }\n}";

    public static final String POST_COMMENT_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String START_SESSION_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String UNBAN_USER_COMMENT_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String UPDATE_ITEM_LIST_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String UPDATE_SESSION_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String UPDATE_SHOW_ITEM_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {}\n}";

    public static final String UPLOAD_IMAGE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9y7ly25ngg927\"\n    }\n}";

}
