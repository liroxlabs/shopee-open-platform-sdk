package io.github.liroxlabs.shopee.api.push.inbound;

import io.github.liroxlabs.shopee.api.push.inbound.payload.OrderStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.PackageInfoPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ReservedStockChangePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShopAuthorizationPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.V2SspUpdatePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.WebchatPushData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.LongSupplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link PushReceiver} — signature verification, envelope routing by
 * mechanism code and payload parsing for all 35 push topics.
 *
 * <p>Fixtures: where the open.shopee.com documentation provides a sample
 * payload, the sample values are used; where the doc sample is truncated
 * (12 topics have none, a further 8 are cut off in the source docs), the
 * fixture is synthesised from the topic's Push Parameters table — same
 * approach as the FBS module. All values are fake/test-only.
 */
class PushReceiverTest {

    private static final String PARTNER_KEY = "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final String CALLBACK_URL = "https://example.com/push/callback";
    private static final Long SHOP_ID = 1001094L;

    private final PushReceiver receiver = new PushReceiver(PARTNER_KEY);

    // ------------------------------------------------------------------
    // envelope + fixture helpers
    // ------------------------------------------------------------------

    /** Build a signed, well-formed envelope for one topic and process it. */
    private PushResult<Object> handleEnvelope(int code, String dataJson, Long shopId, Long partnerId) {
        StringBuilder env = new StringBuilder("{");
        env.append("\"data\":").append(dataJson == null ? "null" : dataJson);
        if (shopId != null) {
            env.append(",\"shop_id\":").append(shopId);
        }
        if (partnerId != null) {
            env.append(",\"partner_id\":").append(partnerId);
        }
        env.append(",\"code\":").append(code).append(",\"timestamp\":1660123127}");
        String body = env.toString();
        String sig = PushVerifier.sign(CALLBACK_URL, body, PARTNER_KEY);
        return receiver.handle(CALLBACK_URL, body, sig);
    }

    /** Convenience overload for the common shop-scoped case. */
    private <T> PushResult<T> signedData(PushTopic topic, String dataJson) {
        return (PushResult<T>) handleEnvelope(topic.getCode(), dataJson, SHOP_ID, null);
    }

    /** The {@code data} node fixture per topic name (35 entries). */
    private static final Map<String, String> FIXTURES = new HashMap<String, String>();

    static {
        // --- Shopee Push ---
        FIXTURES.put("shop_authorization_push",
                "{\"shop_id\":60011111,\"shop_id_list\":[60011111],\"merchant_id\":70001,\"merchant_id_list\":[70001],"
                        + "\"authorize_type\":\"shop authorization by user\","
                        + "\"extra\":\"shop id 60011111 (SG) has been authorized successfully\","
                        + "\"main_account_id\":80001,\"success\":1}");
        FIXTURES.put("shop_authorization_canceled_push",
                "{\"shop_id_list\":[22000000],\"merchant_id_list\":[70001],\"user_id_list\":[90001],"
                        + "\"authorize_type\":\"user cancel shop authorization\","
                        + "\"extra\":\"shop id 22000000 (VN) has been cancelled its authorization\",\"success\":1}");
        FIXTURES.put("shopee_updates",
                "{\"actions\":[{\"content\":\"Boost your growth with Shopee-endorsed enablers\","
                        + "\"update_time\":1610000000,\"title\":\"Find a Shopee-endorsed enabler\","
                        + "\"url\":\"https://shopee.sg/m/shopee-certified-enablers-q2-2022\"}]}");
        FIXTURES.put("open_api_authorization_expiry",
                "{\"merchant_expire_soon\":[123123,4342],\"shop_expire_soon\":[23213,243242],"
                        + "\"user_expire_soon\":[368765104],\"expire_before\":1619740800,\"page_no\":1,\"total_page\":2}");
        FIXTURES.put("shop_penalty_update_push",
                "{\"action_type\":1,\"points_issued_data\":{\"issued_points\":2,\"violation_type\":1},"
                        + "\"points_removed_data\":{\"removed_points\":1,\"violation_type\":1,\"removed_reason\":1},"
                        + "\"tier_update_data\":{\"old_tier\":2,\"new_tier\":3},\"update_time\":1660123127}");
        FIXTURES.put("video_upload_result_push",
                "{\"video_upload_id\":\"sg-11110201-6kh48-mepm7a0ttcw3c3\",\"status\":\"SUCCEEDED\",\"reason\":\"\","
                        + "\"video_info\":{\"video_url\":\"http://play-src.vod.shopee.com/video.mp4\","
                        + "\"video_thumbnail_url\":\"http://img.sp.mms.shopee.sg/thumb.jpg\",\"thumbnail_width\":1920,"
                        + "\"thumbnail_height\":1080,\"duration\":105,\"resolution\":\"960x540\"},"
                        + "\"update_time\":1758018336}");

        // --- Order Push ---
        FIXTURES.put("order_status_push",
                "{\"items\":[],\"ordersn\":\"220810QSK8S7BX\",\"status\":\"PROCESSED\",\"completed_scenario\":\"\","
                        + "\"update_time\":1660123127}");
        FIXTURES.put("order_trackingno_push",
                "{\"ordersn\":\"220809MDBFYFT2\",\"forder_id\":\"4965804244309504855\","
                        + "\"package_number\":\"OFG113701539238152\",\"tracking_no\":\"BR222263688572VSPXLM71894\"}");
        FIXTURES.put("shipping_document_status_push",
                "{\"ordersn\":\"220809MDBFYFT2\",\"status\":\"READY\"}");
        FIXTURES.put("booking_status_push",
                "{\"booking_sn\":\"220810QSK8S7BX\",\"booking_status\":\"PROCESSED\",\"update_time\":1660123127}");
        FIXTURES.put("booking_trackingno_push",
                "{\"booking_sn\":\"220809MDBFYFT2\",\"tracking_number\":\"BR222263688572VSPXLM71894\"}");
        FIXTURES.put("booking_shipping_document_status_push",
                "{\"booking_sn\":\"201118BCKPJQQ8\",\"status\":\"READY\"}");
        FIXTURES.put("package_fulfillment_status_push",
                "{\"ordersn\":\"220810QSK8S7BX\",\"package_number\":\"OFG113701539238152\","
                        + "\"fulfillment_status\":\"DELIVERED\",\"update_time\":1660123089}");
        FIXTURES.put("courier_delivery_binding_status_push",
                "{\"binding_id\":\"DCN249237197572VU\",\"first_mile_tracking_number\":\"DCN249237197572VU\","
                        + "\"status\":\"ORDER_RECEIVED\",\"update_time\":1660123089}");
        FIXTURES.put("package_info_push",
                "{\"order_sn\":\"2512017TFPB0HF\",\"package_number\":\"OFG218268963204539\","
                        + "\"changed_fields\":[\"ship_by_date\"],"
                        + "\"old\":{\"logistics_channel_id\":70124,\"ship_by_date\":1764746165,\"return_code\":\"\","
                        + "\"pickup_time\":1660123127},"
                        + "\"new\":{\"logistics_channel_id\":70124,\"ship_by_date\":1764573365,\"return_code\":\"1234\","
                        + "\"pickup_time\":1660123127},\"update_time\":1764569831}");

        // --- Return Push ---
        FIXTURES.put("return_updates_push",
                "{\"order_sn\":\"241128EDQ9YKJ0\",\"return_sn\":\"2411280EDT4JRV5\","
                        + "\"updated_values\":[{\"update_field\":\"return_status\",\"old_value\":\"JUDGING\","
                        + "\"new_value\":\"PROCESSING\",\"update_time\":1732796767}]}");

        // --- Marketing Push ---
        FIXTURES.put("item_promotion_push",
                "{\"shop_id\":46641242,\"item_id\":14946910660,\"variation_id\":58301485734,"
                        + "\"promotion_type\":\"flash_sale\",\"promotion_id\":669260829761778,"
                        + "\"action\":\"promo_lock_stock\",\"update_time\":1660123421,"
                        + "\"start_time\":1660453200,\"end_time\":1660474800,\"reserved_stock\":100}");
        FIXTURES.put("promotion_update_push",
                "{\"shop_id\":722406687,\"promotion_id\":665808642693807,\"promotion_type\":\"seller_discount\","
                        + "\"start_time\":1659950371,\"end_time\":1660123171,\"action\":\"promo_time_updated\","
                        + "\"item_id\":19526059511,\"variation_id\":163767197734}");

        // --- Product Push ---
        FIXTURES.put("reserved_stock_change_push",
                "{\"shop_id\":46641242,\"item_id\":14946910660,\"variation_id\":58301485734,"
                        + "\"changed_values\":[{\"name\":\"reserved_stock\",\"old\":100,\"new\":99}],"
                        + "\"promotion_type\":\"flash_sale\",\"promotion_id\":669260829761778,"
                        + "\"action\":\"stock_changed\",\"ordersn\":\"220810QSK8S7BX\",\"update_time\":1660123421}");
        FIXTURES.put("video_upload_push",
                "{\"video_upload_id\":\"sg_a106a162-8a60-4a3e-9eba-7844d7a6f4f2_000197\",\"status\":\"FAILED\","
                        + "\"message\":\"Video is too short\"}");
        FIXTURES.put("brand_register_result",
                "{\"shop_id\":46641242,\"register_brand\":{\"brand_id\":1234,\"brand_name\":\"Nike\"},"
                        + "\"register_result\":{\"result\":\"success\",\"reason\":\"\"},"
                        + "\"combined_brand\":{\"brand_id\":5678,\"brand_name\":\"Adidas\"}}");
        FIXTURES.put("violation_item_push",
                "{\"item_id\":3400133011,\"item_name\":\"Test product\",\"item_status\":\"BANNED\",\"deboost\":true,"
                        + "\"item_status_details\":[{\"violation_type\":\"Prohibited Listing\","
                        + "\"violation_reason\":\"License Reason\",\"suggestion\":\"Upload license or fix the listing\","
                        + "\"fix_deadline_time\":1705227588,\"update_time\":1705054788}],"
                        + "\"deboost_details\":[{\"violation_type\":\"Prohibited Listing\","
                        + "\"violation_reason\":\"Wrong Category\",\"suggestion\":\"Change to the suggested category\","
                        + "\"suggested_category\":[{\"category_id\":107478,\"category_name\":\"Personal Care\"}],"
                        + "\"fix_deadline_time\":1705202227,\"update_time\":1704943027}]}");
        FIXTURES.put("item_price_update_push",
                "{\"item_id\":1861418518,\"model_id\":8791278571,\"update_field\":\"original_price\","
                        + "\"old_value\":119.99,\"new_value\":99.99,\"update_time\":1660124246}");
        FIXTURES.put("item_scheduled_publish_failed_push",
                "{\"shop_id\":220904434,\"item_id\":885138337,\"scheduled_publish_time\":1725922200}");
        FIXTURES.put("v2.ssp_update_push",
                "{\"event_type\":3,\"item_id\":123456789,"
                        + "\"model_cssp_pairs\":[{\"model_id\":111,\"cssp_id\":222,\"ssp_id\":333}]}");

        // --- Webchat Push ---
        FIXTURES.put("webchat_push",
                "{\"type\":\"text\",\"region\":\"sg\",\"content\":{\"user_id\":\"20796602737\","
                        + "\"conversation_id\":\"1547135590951339936\",\"type\":\"text\",\"timestamp\":1660123089,"
                        + "\"msg_id\":1547135590951339936,\"biz_id\":0,\"message_id\":\"1547135590951339936-2\","
                        + "\"shop_id\":46641242,\"request_id\":\"abc123\",\"from_user_name\":\"buyer\","
                        + "\"from_id\":20796602737,\"to_id\":46641242,\"to_user_name\":\"shop\","
                        + "\"message_type\":\"text\",\"content\":{\"text\":\"Hi, where is my order?\"},"
                        + "\"created_timestamp\":1660123089,\"region\":\"sg\",\"in_chatbot_session\":false,"
                        + "\"source_content\":{\"item_id\":14946910660,\"order_sn\":\"220810QSK8S7BX\"},"
                        + "\"sub_account_id\":0,\"sub_account_name\":0,\"quoted_msg\":[],\"business_type\":1,"
                        + "\"to_shop_id\":46641242,\"from_shop_id\":0,\"status\":\"unread\"}}");

        // --- Consignment Service Push ---
        FIXTURES.put("supplier_create_product_push",
                "{\"supplier_product_id\":\"SP123456\",\"supplier_product_model_id_list\":[\"M1\",\"M2\"],"
                        + "\"create_time\":1660123127}");
        FIXTURES.put("supplier_prouduct_review_result_push",
                "{\"supplier_product_id\":\"SP123456\",\"supplier_product_model_id\":\"M1\","
                        + "\"approval_result\":\"Selected\",\"approval_time\":1660123127}");
        FIXTURES.put("purchase_order_Push",
                "{\"purchase_order_id\":\"PO00001\","
                        + "\"purchase_order_status\":\"PoStatusPendingSupplierConfirmation\","
                        + "\"purchase_reason\":\"FirstPurchase\",\"purchase_function_tag_list\":[\"JIT\",\"Urgent\"],"
                        + "\"create_time\":1234567890}");
        FIXTURES.put("inbound_status_push",
                "{\"inbound_id\":\"INCNN00001\",\"inbound_status\":\"InboundStatusInTransit\"}");

        // --- Fulfillment by Shopee Push ---
        FIXTURES.put("fbs_br_invoice_issued_push",
                "{\"document_type\":\"Sale\",\"order_sn\":\"241128EDQ9YKJ0\",\"issue_date\":1750746789}");
        FIXTURES.put("fbs_br_invoice_error_push",
                "{\"shop_id\":302235160,\"biz_request_type\":1,\"biz_request_id\":\"IBR123\","
                        + "\"fail_reason\":\"sku tax info error\",\"fail_type\":1,\"invoice_deadline_time\":1750746789,"
                        + "\"invoice_id\":\"INV1\",\"shop_sku_list\":[{\"shop_item_id\":111,\"shop_model_id\":222,"
                        + "\"shop_item_name\":\"item\",\"shop_model_name\":\"model\",\"shop_sku_id\":\"111_222\"}]}");
        FIXTURES.put("fbs_br_block_shop_push",
                "{\"shop_id\":302235160}");
        FIXTURES.put("fbs_br_block_sku_push",
                "{\"shop_sku_id\":\"111_222\",\"shop_item_id\":111,\"shop_model_id\":222,"
                        + "\"shop_item_name\":\"item\",\"shop_model_name\":\"model\"}");
        FIXTURES.put("fbs_sellable_stock",
                "{\"list\":[{\"mt_sku_id\":\"901240351_4259251776\",\"whs_id\":\"BRFSP1\",\"shop_id\":302235160,"
                        + "\"whs_region\":\"BR\",\"whs_sellable_qty\":50,\"update_time\":1750746789}]}");
    }

    // ------------------------------------------------------------------
    // routing: every one of the 35 topics
    // ------------------------------------------------------------------

    @ParameterizedTest
    @EnumSource(PushTopic.class)
    void routesAndParsesEveryTopic(PushTopic topic) {
        String dataJson = FIXTURES.get(topic.getName());
        assertNotNull(dataJson, "missing fixture for " + topic.getName());

        Long shopId = "open_api_authorization_expiry".equals(topic.getName()) ? null : SHOP_ID;
        PushResult<Object> result = handleEnvelope(topic.getCode(), dataJson, shopId, null);

        assertTrue(result.isAccepted(), () -> topic.getName() + " rejected: " + result.getRejectReason());
        assertSame(topic, result.getTopic());
        assertEquals(topic.getCode(), (int) result.getEvent().getCode());
        assertEquals(topic.getDataClass(), result.getData().getClass());
        assertEquals(1660123127L, result.getTimestamp().longValue());
        if (shopId != null) {
            assertEquals(shopId, result.getShopId());
        }
    }

    @Test
    void allThirtyFiveTopicsCovered() {
        assertEquals(35, PushTopic.values().length);
        assertEquals(35, FIXTURES.size());
        for (PushTopic topic : PushTopic.values()) {
            assertNotNull(FIXTURES.get(topic.getName()), "missing fixture for " + topic.getName());
        }
    }

    // ------------------------------------------------------------------
    // deep field assertions (doc samples / parameter-table fixtures)
    // ------------------------------------------------------------------

    @Test
    void reservedStockChangeDeepParse() {
        PushResult<ReservedStockChangePushData> r = signedData(PushTopic.RESERVED_STOCK_CHANGE,
                FIXTURES.get("reserved_stock_change_push"));
        assertTrue(r.isAccepted(), r.getRejectReason());
        ReservedStockChangePushData d = r.getData();
        assertEquals(46641242L, d.getShopId().longValue());
        ReservedStockChangePushData.ChangedValue cv = d.getChangedValues().get(0);
        assertEquals("reserved_stock", cv.getName());
        assertEquals(100L, cv.getOld().longValue());
        assertEquals(99L, cv.getNewValue().longValue());
    }

    @Test
    void webchatDeepParse() {
        PushResult<WebchatPushData> r = signedData(PushTopic.WEBCHAT, FIXTURES.get("webchat_push"));
        assertTrue(r.isAccepted(), r.getRejectReason());
        WebchatPushData d = r.getData();
        assertEquals("sg", d.getRegion());
        WebchatPushData.Content c = d.getContent();
        assertEquals("text", c.getMessageType());
        assertEquals("Hi, where is my order?", c.getContent().getText());
        assertEquals(20796602737L, c.getFromId().longValue());
        // doc inconsistency: sample sends numeric 0 where the table says string
        assertEquals("0", c.getSubAccountName());
        assertEquals(0, c.getQuotedMsg().size());
        assertEquals(Boolean.FALSE, c.getInChatbotSession());
        assertEquals(14946910660L, c.getSourceContent().getItemId().longValue());
        assertEquals("220810QSK8S7BX", c.getSourceContent().getOrderSn());
    }

    @Test
    void packageInfoDeepParseOldNewSnapshot() {
        PushResult<PackageInfoPushData> r = signedData(PushTopic.PACKAGE_INFO, FIXTURES.get("package_info_push"));
        assertTrue(r.isAccepted(), r.getRejectReason());
        PackageInfoPushData d = r.getData();
        assertEquals(Arrays.asList("ship_by_date"), d.getChangedFields());
        assertEquals(1764746165L, d.getOld().getShipByDate().longValue());
        assertEquals("1234", d.getNewInfo().getReturnCode());
        assertEquals(70124L, d.getNewInfo().getLogisticsChannelId().longValue());
    }

    @Test
    void sspUpdateDeepParse() {
        PushResult<V2SspUpdatePushData> r = signedData(PushTopic.SSP_UPDATE, FIXTURES.get("v2.ssp_update_push"));
        assertTrue(r.isAccepted(), r.getRejectReason());
        V2SspUpdatePushData d = r.getData();
        assertEquals(3, d.getEventType().intValue());
        assertEquals(123456789L, d.getItemId().longValue());
        assertEquals(333L, d.getModelCsspPairs().get(0).getSspId().longValue());
    }

    @Test
    void orderStatusDeepParse() {
        PushResult<OrderStatusPushData> r = signedData(PushTopic.ORDER_STATUS, FIXTURES.get("order_status_push"));
        assertTrue(r.isAccepted(), r.getRejectReason());
        OrderStatusPushData d = r.getData();
        assertEquals("220810QSK8S7BX", d.getOrdersn());
        assertEquals("PROCESSED", d.getStatus());
        assertEquals(1660123127L, d.getUpdateTime().longValue());
    }

    @Test
    void shopAuthorizationCarriesPartnerIdNotShopId() {
        String dataJson = FIXTURES.get("shop_authorization_push");
        PushResult<Object> r = handleEnvelope(1, dataJson, null, 80001L);
        assertTrue(r.isAccepted(), r.getRejectReason());
        ShopAuthorizationPushData d = (ShopAuthorizationPushData) r.getData();
        assertEquals(80001L, r.getPartnerId().longValue());
        assertNull(r.getShopId());
        assertEquals(1, d.getSuccess().intValue());
        assertEquals("shop authorization by user", d.getAuthorizeType());
    }

    // ------------------------------------------------------------------
    // rejection paths
    // ------------------------------------------------------------------

    @Test
    void rejectsInvalidSignature() {
        String body = "{\"data\":{},\"code\":3,\"shop_id\":1}";
        String badSig = PushVerifier.sign(CALLBACK_URL, "some other body", PARTNER_KEY);
        PushResult<Object> r = receiver.handle(CALLBACK_URL, body, badSig);
        assertFalse(r.isAccepted());
        assertEquals("invalid_signature", r.getRejectReason());
        assertNull(r.getTopic());
        assertEquals(body, r.getRawBody());
    }

    @Test
    void rejectsUnknownTopicCode() {
        PushResult<Object> r = handleEnvelope(999, "{}", SHOP_ID, null);
        assertFalse(r.isAccepted());
        assertEquals("unknown_topic_code=999", r.getRejectReason());
    }

    @Test
    void rejectsMissingCode() {
        String body = "{\"data\":{},\"shop_id\":1,\"timestamp\":1}";
        String sig = PushVerifier.sign(CALLBACK_URL, body, PARTNER_KEY);
        PushResult<Object> r = receiver.handle(CALLBACK_URL, body, sig);
        assertFalse(r.isAccepted());
        assertEquals("missing_code", r.getRejectReason());
    }

    @Test
    void rejectsMalformedJson() {
        String body = "this is not json";
        String sig = PushVerifier.sign(CALLBACK_URL, body, PARTNER_KEY);
        PushResult<Object> r = receiver.handle(CALLBACK_URL, body, sig);
        assertFalse(r.isAccepted());
        assertEquals("malformed_json", r.getRejectReason());
    }

    @Test
    void rejectsParseErrorWhenDataShapeMismatched() {
        // code 3 = order_status_push expects an object payload
        PushResult<Object> r = handleEnvelope(3, "123", SHOP_ID, null);
        assertFalse(r.isAccepted());
        assertTrue(r.getRejectReason().startsWith("parse_error"), r.getRejectReason());
    }

    @Test
    void acceptsMissingDataAsNull() {
        PushResult<Object> r = handleEnvelope(21, null, SHOP_ID, null);
        assertTrue(r.isAccepted(), r.getRejectReason());
        assertSame(PushTopic.INBOUND_STATUS, r.getTopic());
        assertNull(r.getData());
    }

    @Test
    void receiverRequiresPartnerKey() {
        try {
            new PushReceiver(null);
            throw new AssertionError("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // ok
        }
        try {
            new PushReceiver("");
            throw new AssertionError("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // ok
        }
    }

    // ------------------------------------------------------------------
    // push key rotation (grace window)
    // ------------------------------------------------------------------

    private static final String NEW_PUSH_KEY =
            "aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899";

    /** Mutable-clock seam for grace-window tests (unix seconds). */
    private static LongSupplier clockAt(final long[] nowSeconds) {
        return new LongSupplier() {
            @Override
            public long getAsLong() {
                return nowSeconds[0];
            }
        };
    }

    /** One envelope without a {@code data} node (skips payload parsing -
     *  rotation tests only exercise the signature path), signed with {@code key}. */
    private PushResult<Object> handleSignedWith(PushReceiver r, String key) {
        String body = "{\"shop_id\":" + SHOP_ID
                + ",\"code\":" + PushTopic.INBOUND_STATUS.getCode()
                + ",\"timestamp\":1660123127}";
        String sig = PushVerifier.sign(CALLBACK_URL, body, key);
        return r.handle(CALLBACK_URL, body, sig);
    }

    @Test
    void rotationAcceptsNewKeyAndOldKeyWithinGraceThenExpires() {
        long[] now = {1_000_000L};
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(now));
        r.updatePushPartnerKey(NEW_PUSH_KEY);
        assertEquals(NEW_PUSH_KEY, r.getPushPartnerKey());

        // the new key is current
        assertTrue(handleSignedWith(r, NEW_PUSH_KEY).isAccepted());
        // the old key is still accepted inside the 24h grace window (+1h)
        now[0] += 3_600L;
        assertTrue(handleSignedWith(r, PARTNER_KEY).isAccepted());
        // past the grace expiry (1_000_000 + 24h): the old key is rejected
        now[0] += 86_400L;
        assertFalse(handleSignedWith(r, PARTNER_KEY).isAccepted());
        // the new key keeps working
        assertTrue(handleSignedWith(r, NEW_PUSH_KEY).isAccepted());
    }

    @Test
    void zeroGraceDropsOldKeyImmediately() {
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(new long[]{1_000_000L}));
        r.updatePushPartnerKey(NEW_PUSH_KEY, Duration.ZERO);
        assertTrue(handleSignedWith(r, NEW_PUSH_KEY).isAccepted());
        assertFalse(handleSignedWith(r, PARTNER_KEY).isAccepted());
    }

    @Test
    void clearGraceRejectsOldKey() {
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(new long[]{1_000_000L}));
        r.updatePushPartnerKey(NEW_PUSH_KEY);
        assertTrue(handleSignedWith(r, PARTNER_KEY).isAccepted(), "old key inside grace");
        r.clearGracePushPartnerKey();
        assertFalse(handleSignedWith(r, PARTNER_KEY).isAccepted());
        assertTrue(handleSignedWith(r, NEW_PUSH_KEY).isAccepted());
    }

    @Test
    void rotatingToSameKeyKeepsExistingGraceWindow() {
        long[] now = {1_000_000L};
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(now));
        r.updatePushPartnerKey(NEW_PUSH_KEY); // old key in grace until 1_086_400
        now[0] = 1_082_800L;                  // +23h
        r.updatePushPartnerKey(NEW_PUSH_KEY); // same-key no-op must not refresh the window
        now[0] = 1_086_401L;                  // just past the original expiry
        assertFalse(handleSignedWith(r, PARTNER_KEY).isAccepted());
    }

    @Test
    void providerSelfHealsStaleKeyOnVerificationFailure() {
        // this instance still holds the old key while the platform already
        // signs with the new one: verification fails, reload, re-verify
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(new long[]{1_000_000L}));
        r.setPushPartnerKeyProvider(new PushPartnerKeyProvider() {
            @Override
            public String currentPushPartnerKey() {
                return NEW_PUSH_KEY;
            }
        });

        assertTrue(handleSignedWith(r, NEW_PUSH_KEY).isAccepted());
        assertEquals(NEW_PUSH_KEY, r.getPushPartnerKey());
        // the demoted old key stays valid inside the grace window
        assertTrue(handleSignedWith(r, PARTNER_KEY).isAccepted());
        // provider now returns the same key: reload is a no-op
        assertFalse(r.reloadPushPartnerKey());
    }

    @Test
    void providerReturningSameKeyIsNoop() {
        PushReceiver r = new PushReceiver(PARTNER_KEY, null, clockAt(new long[]{1_000_000L}));
        r.setPushPartnerKeyProvider(new PushPartnerKeyProvider() {
            @Override
            public String currentPushPartnerKey() {
                return PARTNER_KEY;
            }
        });
        assertTrue(handleSignedWith(r, PARTNER_KEY).isAccepted());
        assertFalse(r.reloadPushPartnerKey());
        assertEquals(PARTNER_KEY, r.getPushPartnerKey());
    }

    @Test
    void reloadWithoutProviderIsNoop() {
        PushReceiver r = new PushReceiver(PARTNER_KEY);
        assertFalse(r.reloadPushPartnerKey());
        assertEquals(PARTNER_KEY, r.getPushPartnerKey());
    }

    @Test
    void updateRejectsEmptyKeyAndKeepsCurrent() {
        PushReceiver r = new PushReceiver(PARTNER_KEY);
        assertThrows(IllegalArgumentException.class, () -> r.updatePushPartnerKey(null));
        assertThrows(IllegalArgumentException.class, () -> r.updatePushPartnerKey(""));
        assertEquals(PARTNER_KEY, r.getPushPartnerKey());
    }
}
