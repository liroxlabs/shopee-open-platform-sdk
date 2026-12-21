package io.github.liroxlabs.shopee.api.bundledeal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.bundledeal.model.request.AddBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.AddBundleDealRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.BundleDealIdRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.DeleteBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.GetBundleDealIdRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.GetBundleDealListRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.UpdateBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.UpdateBundleDealRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealIdResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealInfoResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealItemResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealRuleResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.GetBundleDealItemResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.GetBundleDealListResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.liroxlabs.shopee.api.bundledeal.model.common.ItemEntry;

/**
 * End-to-end tests of the bundle deal module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples
 * (with the doc's {@code "-"} error placeholders normalized to
 * {@code ""}).
 */
class ShopeeBundleDealApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String ADD_BUNDLE_DEAL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"b41cb9d4eff03a708347d69abcd4c63d\","
                    + "\"response\":{\"bundle_deal_id\":11111}}";

    private static final String ADD_BUNDLE_DEAL_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"fdsfsdafdasfbgvfdgergd\","
                    + "\"response\":{\"failed_list\":[{\"item_id\":1234,"
                    + "\"fail_error\":\"bundle.bundle_deal_no_shipping_channel\","
                    + "\"fail_message\":\"This product does not set"
                    + " shipping channel.\"}],\"success_list\":[1111,2222,3333]}}";

    private static final String GET_BUNDLE_DEAL_LIST_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"d929c6ca9b4dbff5ed8fb33bb45c30a8\","
                    + "\"response\":{\"bundle_deal_list\":[{\"bundle_deal_id\":1111432,"
                    + "\"name\":\"Bundle Deal Test\",\"start_time\":1655654412,"
                    + "\"end_time\":1658246412,\"bundle_deal_rule\":{\"rule_type\":1,"
                    + "\"discount_value\":11,\"fix_price\":11,"
                    + "\"discount_percentage\":33,\"min_amount\":123,"
                    + "\"additional_tiers\":[{\"min_amount\":123,\"fix_price\":11,"
                    + "\"discount_value\":11,\"discount_percentage\":33}]},"
                    + "\"purchase_limit\":6}],\"more\":true}}";

    private static final String GET_BUNDLE_DEAL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"d929c6ca9b4dbff5ed8fb33bb45c30a8\","
                    + "\"response\":{\"bundle_deal_id\":113891,"
                    + "\"name\":\"Bundle Deal Test\",\"start_time\":1655654412,"
                    + "\"end_time\":1658246412,\"bundle_deal_rule\":{\"rule_type\":1,"
                    + "\"discount_value\":11,\"fix_price\":11,"
                    + "\"discount_percentage\":33,\"min_amount\":2,"
                    + "\"additional_tiers\":{\"min_amount\":2,\"fix_price\":11,"
                    + "\"discount_value\":11,\"discount_percentage\":33}},"
                    + "\"purchase_limit\":6}}";

    private static final String GET_BUNDLE_DEAL_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"2cda1f9c9b44449aedbc11d93dced242\","
                    + "\"response\":{\"item_list\":[{\"item_id\":13567304112,"
                    + "\"status\":1}],\"total_count\":1}}";

    private static final String UPDATE_BUNDLE_DEAL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"2cda1f9c9b44449aedbc11dwer3ced242\","
                    + "\"response\":{\"bundle_deal_id\":6833,\"name\":\"bundle name\","
                    + "\"start_time\":1655654412,\"end_time\":1658246412,"
                    + "\"bundle_deal_rule\":{\"rule_type\":1,\"discount_value\":11.0,"
                    + "\"fix_price\":11.0,\"discount_percentage\":33,\"min_amount\":123},"
                    + "\"purchase_limit\":3}}";

    private static final String UPDATE_BUNDLE_DEAL_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"f4e022015c4ef214bc291257a2156958\","
                    + "\"response\":{\"failed_list\":[{\"item_id\":12341213,"
                    + "\"fail_error\":\"bundle.bundle_deal_no_shipping_channel\","
                    + "\"fail_message\":\"This product does not set"
                    + " shipping channel.\"}],\"success_list\":[1111,2222,3333]}}";

    private static final String END_BUNDLE_DEAL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"401185ecbb1f8dc1fabf4f96bbaa0884\","
                    + "\"response\":{\"bundle_deal_id\":11111}}";

    private static final String DELETE_BUNDLE_DEAL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"fdsfsdafdasfbgvfdgergd\","
                    + "\"response\":{\"bundle_deal_id\":11111}}";

    private static final String DELETE_BUNDLE_DEAL_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"fed23116ae34ca00d67f2c7bf57c2d22\","
                    + "\"response\":{\"failed_list\":[{\"item_id\":1234,"
                    + "\"fail_error\":\"bundle.bundle_deal_item_not_exist\","
                    + "\"fail_message\":\"Please update item of bundel deal\"}],"
                    + "\"success_list\":[1111,2222,3333]}}";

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
        cannedBodies.put("/api/v2/bundle_deal/add_bundle_deal", ADD_BUNDLE_DEAL_OK);
        cannedBodies.put("/api/v2/bundle_deal/add_bundle_deal_item",
                ADD_BUNDLE_DEAL_ITEM_OK);
        cannedBodies.put("/api/v2/bundle_deal/get_bundle_deal_list",
                GET_BUNDLE_DEAL_LIST_OK);
        cannedBodies.put("/api/v2/bundle_deal/get_bundle_deal", GET_BUNDLE_DEAL_OK);
        cannedBodies.put("/api/v2/bundle_deal/get_bundle_deal_item",
                GET_BUNDLE_DEAL_ITEM_OK);
        cannedBodies.put("/api/v2/bundle_deal/update_bundle_deal",
                UPDATE_BUNDLE_DEAL_OK);
        cannedBodies.put("/api/v2/bundle_deal/update_bundle_deal_item",
                UPDATE_BUNDLE_DEAL_ITEM_OK);
        cannedBodies.put("/api/v2/bundle_deal/end_bundle_deal", END_BUNDLE_DEAL_OK);
        cannedBodies.put("/api/v2/bundle_deal/delete_bundle_deal",
                DELETE_BUNDLE_DEAL_OK);
        cannedBodies.put("/api/v2/bundle_deal/delete_bundle_deal_item",
                DELETE_BUNDLE_DEAL_ITEM_OK);
    }

    @AfterEach
    void stopServer() {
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

    private ShopeeBundleDealApi api() {
        return new ShopeeBundleDealApi(newClient());
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), pair.substring(i + 1));
            }
        }
        return m;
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
    // endpoints
    // ------------------------------------------------------------------

    @Test
    void addBundleDealEndToEnd() {
        AddBundleDealRequest.AdditionalTierEntry tier =
                new AddBundleDealRequest.AdditionalTierEntry();
        tier.setMinAmount(100);
        tier.setFixPrice(100.0);

        AddBundleDealRequest req = AddBundleDealRequest.builder()
                .ruleType(1)
                .fixPrice(11.0)
                .minAmount(1)
                .startTime(1600000000L)
                .endTime(1610000000L)
                .name("bundle name")
                .purchaseLimit(3)
                .additionalTiers(Collections.singletonList(tier))
                .build();
        ShopeeApiResponse<BundleDealIdResult> resp =
                api().addBundleDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(11111L), resp.requireData().getBundleDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/add_bundle_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"rule_type\":1"), c.body);
        assertTrue(c.body.contains("\"fix_price\":11.0"), c.body);
        assertTrue(c.body.contains("\"min_amount\":1,"), c.body);
        assertTrue(c.body.contains("\"start_time\":1600000000"), c.body);
        assertTrue(c.body.contains("\"end_time\":1610000000"), c.body);
        assertTrue(c.body.contains("\"name\":\"bundle name\""), c.body);
        assertTrue(c.body.contains("\"purchase_limit\":3"), c.body);
        assertTrue(c.body.contains("\"additional_tiers\":["), c.body);
        assertTrue(c.body.contains("\"min_amount\":100"), c.body);
    }

    @Test
    void addBundleDealItemEndToEnd() {
        ItemEntry entry =
                new ItemEntry();
        entry.setItemId(1234221L);
        entry.setStatus(1);

        AddBundleDealItemRequest req = AddBundleDealItemRequest.builder()
                .bundleDealId(1234522L)
                .itemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<BundleDealItemResult> resp =
                api().addBundleDealItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BundleDealItemResult data = resp.requireData();
        assertEquals(1, data.getFailedList().size());
        assertEquals(Long.valueOf(1234L), data.getFailedList().get(0).getItemId());
        assertEquals("bundle.bundle_deal_no_shipping_channel",
                data.getFailedList().get(0).getFailError());
        assertEquals("This product does not set shipping channel.",
                data.getFailedList().get(0).getFailMessage());
        assertEquals(Arrays.asList(1111L, 2222L, 3333L), data.getSuccessList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/add_bundle_deal_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":1234522"), c.body);
        assertTrue(c.body.contains("\"item_id\":1234221"), c.body);
        assertTrue(c.body.contains("\"status\":1"), c.body);
    }

    @Test
    void getBundleDealListEndToEnd() {
        GetBundleDealListRequest req = GetBundleDealListRequest.builder()
                .timeStatus(2)
                .pageNo(1)
                .pageSize(100)
                .build();
        ShopeeApiResponse<GetBundleDealListResult> resp =
                api().getBundleDealList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBundleDealListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(1, data.getBundleDealList().size());
        BundleDealInfoResult deal = data.getBundleDealList().get(0);
        assertEquals(Long.valueOf(1111432L), deal.getBundleDealId());
        assertEquals("Bundle Deal Test", deal.getName());
        assertEquals(Long.valueOf(1655654412L), deal.getStartTime());
        assertEquals(Long.valueOf(1658246412L), deal.getEndTime());
        assertEquals(Integer.valueOf(6), deal.getPurchaseLimit());
        BundleDealRuleResult rule = deal.getBundleDealRule();
        assertEquals(Integer.valueOf(1), rule.getRuleType());
        assertEquals(Double.valueOf(11.0), rule.getFixPrice());
        assertEquals(Integer.valueOf(33), rule.getDiscountPercentage());
        assertEquals(Integer.valueOf(123), rule.getMinAmount());
        assertEquals(1, rule.getAdditionalTiers().size());
        assertEquals(Integer.valueOf(123),
                rule.getAdditionalTiers().get(0).getMinAmount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2", q.get("time_status"));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getBundleDealEndToEnd() {
        GetBundleDealIdRequest req =
                GetBundleDealIdRequest.builder().bundleDealId(113891L).build();
        ShopeeApiResponse<BundleDealInfoResult> resp =
                api().getBundleDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BundleDealInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(113891L), data.getBundleDealId());
        assertEquals("Bundle Deal Test", data.getName());
        assertEquals(Integer.valueOf(6), data.getPurchaseLimit());
        BundleDealRuleResult rule = data.getBundleDealRule();
        assertEquals(Integer.valueOf(2), rule.getMinAmount());
        // the doc sample carries additional_tiers as a single object;
        // the mapper coerces it into a one-element list
        assertEquals(1, rule.getAdditionalTiers().size());
        assertEquals(Integer.valueOf(2),
                rule.getAdditionalTiers().get(0).getMinAmount());
        assertEquals(Double.valueOf(11.0),
                rule.getAdditionalTiers().get(0).getFixPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/bundle_deal/get_bundle_deal", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("113891", q.get("bundle_deal_id"));
    }

    @Test
    void getBundleDealItemEndToEnd() {
        GetBundleDealIdRequest req =
                GetBundleDealIdRequest.builder().bundleDealId(113891L).build();
        ShopeeApiResponse<GetBundleDealItemResult> resp =
                api().getBundleDealItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBundleDealItemResult data = resp.requireData();
        assertEquals(Integer.valueOf(1), data.getTotalCount());
        assertEquals(1, data.getItemList().size());
        assertEquals(Long.valueOf(13567304112L), data.getItemList().get(0).getItemId());
        assertEquals(Integer.valueOf(1), data.getItemList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/bundle_deal/get_bundle_deal_item", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("113891", q.get("bundle_deal_id"));
    }

    @Test
    void updateBundleDealEndToEnd() {
        UpdateBundleDealRequest req = UpdateBundleDealRequest.builder()
                .bundleDealId(6833L)
                .ruleType(1)
                .fixPrice(11.0)
                .minAmount(123)
                .startTime(1655654412L)
                .endTime(1658246412L)
                .name("bundle name")
                .purchaseLimit(3)
                .build();
        ShopeeApiResponse<BundleDealInfoResult> resp =
                api().updateBundleDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BundleDealInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(6833L), data.getBundleDealId());
        assertEquals("bundle name", data.getName());
        assertEquals(Double.valueOf(11.0), data.getBundleDealRule().getFixPrice());
        assertEquals(Integer.valueOf(123), data.getBundleDealRule().getMinAmount());
        assertNull(data.getBundleDealRule().getAdditionalTiers());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/update_bundle_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":6833"), c.body);
        assertTrue(c.body.contains("\"rule_type\":1"), c.body);
        assertTrue(c.body.contains("\"fix_price\":11.0"), c.body);
        assertTrue(c.body.contains("\"min_amount\":123"), c.body);
        assertTrue(c.body.contains("\"name\":\"bundle name\""), c.body);
        assertTrue(c.body.contains("\"purchase_limit\":3"), c.body);
    }

    @Test
    void updateBundleDealItemEndToEnd() {
        ItemEntry entry =
                new ItemEntry();
        entry.setItemId(12341213L);
        entry.setStatus(1);

        UpdateBundleDealItemRequest req = UpdateBundleDealItemRequest.builder()
                .bundleDealId(11111324L)
                .itemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<BundleDealItemResult> resp =
                api().updateBundleDealItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BundleDealItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12341213L), data.getFailedList().get(0).getItemId());
        assertEquals("bundle.bundle_deal_no_shipping_channel",
                data.getFailedList().get(0).getFailError());
        assertEquals(Arrays.asList(1111L, 2222L, 3333L), data.getSuccessList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/update_bundle_deal_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":11111324"), c.body);
        assertTrue(c.body.contains("\"item_id\":12341213"), c.body);
    }

    @Test
    void endBundleDealEndToEnd() {
        BundleDealIdRequest req =
                BundleDealIdRequest.builder().bundleDealId(11111L).build();
        ShopeeApiResponse<BundleDealIdResult> resp =
                api().endBundleDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(11111L), resp.requireData().getBundleDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/end_bundle_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":11111"), c.body);
    }

    @Test
    void deleteBundleDealEndToEnd() {
        BundleDealIdRequest req =
                BundleDealIdRequest.builder().bundleDealId(11111L).build();
        ShopeeApiResponse<BundleDealIdResult> resp =
                api().deleteBundleDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(11111L), resp.requireData().getBundleDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/delete_bundle_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":11111"), c.body);
    }

    @Test
    void deleteBundleDealItemEndToEnd() {
        DeleteBundleDealItemRequest.ItemRefEntry entry =
                new DeleteBundleDealItemRequest.ItemRefEntry();
        entry.setItemId(1234L);

        DeleteBundleDealItemRequest req = DeleteBundleDealItemRequest.builder()
                .bundleDealId(11111L)
                .itemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<BundleDealItemResult> resp =
                api().deleteBundleDealItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BundleDealItemResult data = resp.requireData();
        assertEquals(Long.valueOf(1234L), data.getFailedList().get(0).getItemId());
        assertEquals("bundle.bundle_deal_item_not_exist",
                data.getFailedList().get(0).getFailError());
        assertEquals(Arrays.asList(1111L, 2222L, 3333L), data.getSuccessList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/bundle_deal/delete_bundle_deal_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"bundle_deal_id\":11111"), c.body);
        assertTrue(c.body.contains("\"item_id\":1234"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void addBundleDealRequiresFixPriceForFixPriceRule() {
        assertThrows(IllegalArgumentException.class, () ->
                AddBundleDealRequest.builder()
                        .ruleType(1)
                        .minAmount(1)
                        .startTime(1600000000L)
                        .endTime(1610000000L)
                        .name("bundle name")
                        .purchaseLimit(3)
                        .build());
    }

    @Test
    void addBundleDealRejectsMoreThanTwoTiers() {
        List<AddBundleDealRequest.AdditionalTierEntry> tiers =
                new ArrayList<AddBundleDealRequest.AdditionalTierEntry>();
        for (int i = 0; i < 3; i++) {
            AddBundleDealRequest.AdditionalTierEntry tier =
                    new AddBundleDealRequest.AdditionalTierEntry();
            tier.setMinAmount(100 + i);
            tier.setFixPrice(100.0 + i);
            tiers.add(tier);
        }
        assertThrows(IllegalArgumentException.class, () ->
                AddBundleDealRequest.builder()
                        .ruleType(1)
                        .fixPrice(11.0)
                        .minAmount(1)
                        .startTime(1600000000L)
                        .endTime(1610000000L)
                        .name("bundle name")
                        .purchaseLimit(3)
                        .additionalTiers(tiers)
                        .build());
    }

    @Test
    void getBundleDealListRejectsInvalidTimeStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                GetBundleDealListRequest.builder()
                        .timeStatus(9)
                        .pageNo(1)
                        .pageSize(100)
                        .build());
    }

    @Test
    void addBundleDealItemRejectsInvalidStatus() {
        ItemEntry entry =
                new ItemEntry();
        entry.setItemId(1234221L);
        entry.setStatus(5);
        assertThrows(IllegalArgumentException.class, () ->
                AddBundleDealItemRequest.builder()
                        .bundleDealId(1234522L)
                        .itemList(Collections.singletonList(entry))
                        .build());
    }

    @Test
    void deleteBundleDealItemRejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () ->
                DeleteBundleDealItemRequest.builder()
                        .bundleDealId(11111L)
                        .itemList(Collections.<DeleteBundleDealItemRequest.ItemRefEntry>emptyList())
                        .build());
    }
}
