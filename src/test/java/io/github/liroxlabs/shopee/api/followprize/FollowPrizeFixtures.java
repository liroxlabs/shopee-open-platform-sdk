package io.github.liroxlabs.shopee.api.followprize;

/**
 * Canned response fixtures for the FollowPrize module tests.
 * Each constant is the official doc sample (response_sample[0])
 * of the matching endpoint; doc placeholder envelopes ("-")
 * were normalized to the empty success envelope, all payload
 * values kept verbatim (including the campagin_id key typo of
 * the add endpoint).
 */
public final class FollowPrizeFixtures {

    private FollowPrizeFixtures() {
    }

    public static final String ADD_FOLLOW_PRIZE_OK =
            "{\n    \"response\": {\n        \"campagin_id\": 2365452\n    },\n    \"error\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"message\": \"\"\n}";

    public static final String DELETE_FOLLOW_PRIZE_OK =
            "{\n    \"response\": {\n        \"campaign_id\": 24255\n    },\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\"\n}";

    public static final String END_FOLLOW_PRIZE_OK =
            "{\n    \"response\": {\n        \"campaign_id\": 324343\n    },\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\"\n}";

    public static final String GET_FOLLOW_PRIZE_DETAIL_OK =
            "{\n    \"response\": {\n        \"campaign_status\": \"ongoing\",\n        \"campaign_id\": 1551,\n        \"usage_quantity\": 100,\n        \"start_time\": 1655891400,\n        \"end_time\": 1656581220,\n        \"min_spend\": 100,\n        \"reward_type\": 3,\n        \"follow_prize_name\": \"follow prize01\",\n        \"percentage\": 1,\n        \"max_price\": 20\n    },\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\"\n}";

    public static final String GET_FOLLOW_PRIZE_LIST_OK =
            "{\n    \"response\": {\n        \"more\": false,\n        \"follow_prize_list\": [\n            {\n                \"campaign_id\": 27,\n                \"campaign_status\": \"upcoming\",\n                \"follow_prize_name\": \"shop_follow_prize3\",\n                \"start_time\": 1655341211,\n                \"end_time\": 1657760411,\n                \"usage_quantity\": 2000,\n                \"claimed\": 0\n            }\n        ]\n    },\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\"\n}";

    public static final String UPDATE_FOLLOW_PRIZE_OK =
            "{\n    \"response\": {\n        \"campaign_id\": 123344\n    },\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\"\n}";

}
