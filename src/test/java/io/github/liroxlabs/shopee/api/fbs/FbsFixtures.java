package io.github.liroxlabs.shopee.api.fbs;

/**
 * Canned response fixtures for the FBS module tests.
 *
 * <p>The official docs of the four v2.fbs.query_br_* endpoints carry
 * response parameter definitions but <b>no response samples</b>; the
 * fixtures below are synthetic envelopes that follow the documented
 * parameter shapes exactly (field names and types verbatim).
 */
public final class FbsFixtures {

    private FbsFixtures() {
    }

    public static final String QUERY_BR_SHOP_ENROLLMENT_STATUS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"shop_id\": 1001094,\n        \"enrollment_status\": 3,\n        \"enable_enrollment_time\": 1621844677\n    }\n}";

    public static final String QUERY_BR_SHOP_INVOICE_ERROR_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"total\": 1,\n        \"list\": [\n            {\n                \"shop_id\": 1001094,\n                \"biz_request_type\": 1,\n                \"biz_request_id\": \"FBS123456\",\n                \"fail_reason\": \"sku tax info error\",\n                \"fail_type\": 1,\n                \"invoice_deadline_time\": 1622449477,\n                \"shop_sku_list\": [\n                    {\n                        \"shop_item_id\": 123,\n                        \"shop_model_id\": 234,\n                        \"shop_item_name\": \"Item A\",\n                        \"shop_model_name\": \"Model A\",\n                        \"fail_reason\": \"tax info error\"\n                    }\n                ],\n                \"invoice_id\": \"INV001\",\n                \"reminder_desc\": \"Please solve the issue before the deadline\"\n            }\n        ]\n    }\n}";

    public static final String QUERY_BR_SHOP_BLOCK_STATUS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"shop_id\": 1001094,\n        \"is_block\": false\n    }\n}";

    public static final String QUERY_BR_SKU_BLOCK_STATUS_OK =
            "{\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"error\": \"\",\n    \"message\": \"\",\n    \"response\": {\n        \"shop_sku_id\": \"123_234\",\n        \"is_block\": true,\n        \"shop_item_id\": 123,\n        \"shop_model_id\": 234,\n        \"shop_item_name\": \"Item A\",\n        \"shop_model_name\": \"Model A\"\n    }\n}";

}