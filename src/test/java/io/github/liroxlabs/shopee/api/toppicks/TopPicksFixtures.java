package io.github.liroxlabs.shopee.api.toppicks;

/**
 * Canned response fixtures for the TopPicks module tests.
 * Each constant is the official doc sample (response_sample[0])
 * of the matching endpoint; doc placeholder envelopes ("-")
 * were normalized to the empty success envelope, all payload
 * values kept verbatim (price fields stay the doc string
 * form, e.g. "2000.00").
 */
public final class TopPicksFixtures {

    private TopPicksFixtures() {
    }

    public static final String ADD_TOP_PICKS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"collection_list\": [\n            {\n                \"is_activated\": false,\n                \"item_list\": [\n                    {\n                        \"item_name\": \"tools Sep 28 2020 16:57:068\",\n                        \"item_id\": 3400134771,\n                        \"current_price\": \"2000.00\",\n                        \"inflated_price_of_current_price\": \"3000.00\",\n                        \"sales\": 0\n                    }\n                ],\n                \"top_picks_id\": 62,\n                \"name\": \"test1234\"\n            }\n        ]\n    }\n}";

    public static final String DELETE_TOP_PICKS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"top_picks_id\": 62\n    }\n}";

    public static final String GET_TOP_PICKS_LIST_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"collection_list\": [\n            {\n                \"is_activated\": false,\n                \"item_list\": [\n                    {\n                        \"item_name\": \"tools Sep 28 2020 16:57:068\",\n                        \"item_id\": 3400134771,\n                        \"current_price\": \"2000.00\",\n                        \"inflated_price_of_current_price\": \"2100.00\",\n                        \"sales\": 0\n                    }\n                ],\n                \"top_picks_id\": 62,\n                \"name\": \"test1234\"\n            }\n        ]\n    }\n}";

    public static final String UPDATE_TOP_PICKS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"collection_list\": [\n            {\n                \"is_activated\": false,\n                \"item_list\": [\n                    {\n                        \"item_name\": \"tools Sep 28 2020 16:57:068\",\n                        \"item_id\": 3400134771,\n                        \"current_price\": \"2000.00\",\n                        \"inflated_price_of_current_price\": \"2000.00\",\n                        \"sales\": 0\n                    }\n                ],\n                \"top_picks_id\": 62,\n                \"name\": \"test1234\"\n            }\n        ]\n    }\n}";

}
