package io.github.liroxlabs.shopee.api.publicapi;

/**
 * Canned response fixtures for the Public module tests.
 * Each constant is the official doc sample (response_sample[0])
 * of the matching endpoint; doc placeholder envelopes ("-")
 * were normalized to the empty success envelope, all payload
 * values kept verbatim. All public responses are flat (no
 * response wrapper).
 */
public final class PublicFixtures {

    private PublicFixtures() {
    }

    public static final String GET_ACCESS_TOKEN_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"shop_id_list\": [\n        368765100,\n        368765098,\n        368765097\n    ],\n    \"access_token\": \"6b5a46716e474d6f6e6e59777659459849\",\n    \"refresh_token\": \"4c7259534969484e71734d695a6e0d55\",\n    \"expire_in\": 1767001812\n}";

    public static final String GET_MERCHANTS_BY_PARTNER_OK =
            "{\n    \"authed_merchant_list\": [\n        {\n            \"region\": \"KR\",\n            \"merchant_id\": 1,\n            \"auth_time\": 123,\n            \"expire_time\": 12312\n        }\n    ],\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"more\": true\n}";

    public static final String GET_SHOPS_BY_PARTNER_OK =
            "{\n    \"authed_shop_list\": [\n        {\n            \"shop_id\": 123,\n            \"region\": \"TW\",\n            \"sip_affi_shops\": [\n                {\n                    \"affi_shop_id\": 261373,\n                    \"region\": \"MY\"\n                },\n                {\n                    \"affi_shop_id\": 261374,\n                    \"region\": \"ID\"\n                },\n                {\n                    \"affi_shop_id\": 261375,\n                    \"region\": \"TH\"\n                },\n                {\n                    \"affi_shop_id\": 261376,\n                    \"region\": \"PH\"\n                },\n                {\n                    \"affi_shop_id\": 261377,\n                    \"region\": \"SG\"\n                },\n                {\n                    \"affi_shop_id\": 261378,\n                    \"region\": \"VN\"\n                }\n            ],\n            \"auth_time\": 1610533441,\n            \"expire_time\": 1642069441\n        }\n    ],\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"more\": false\n}";

    public static final String GET_TOKEN_BY_RESEND_CODE_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"shop_id_list\": [\n        123\n    ],\n    \"refresh_token\": \"abcd\",\n    \"access_token\": \"abcd\",\n    \"expire_in\": 3600\n}";

    public static final String GET_SHOPEE_IP_RANGES_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"ip_list\": [\n        \"1.1.1.1/24\",\n        \"2.2.2.212/24\"\n    ]\n}";

    public static final String REFRESH_ACCESS_TOKEN_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"partner_id\": 2001887,\n    \"shop_id\": 322300222,\n    \"access_token\": \"71594a4c54537649697341796363674a\",\n    \"refresh_token\": \"516c6b577753554375764a63704d7245\",\n    \"expire_in\": 14400\n}";

}
