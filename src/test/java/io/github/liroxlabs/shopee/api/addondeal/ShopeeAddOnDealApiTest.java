package io.github.liroxlabs.shopee.api.addondeal;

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

import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.EndAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.GetAddOnDealIdRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.GetAddOnDealListRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealIdResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealInfoResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealMainItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.DeleteAddOnDealMainItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.DeleteAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.GetAddOnDealListResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.GetAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.UpdateAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.liroxlabs.shopee.api.addondeal.model.common.MainItemEntry;
import io.github.liroxlabs.shopee.api.addondeal.model.common.SubItemEntry;

/**
 * End-to-end tests of the add on deal module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples.
 */
class ShopeeAddOnDealApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String ADD_ADD_ON_DEAL_OK =
            "{\"message\":\"\",\"request_id\":\"c4fbe50a634200235c10a2b3e95ae99a\","
                    + "\"response\":{\"add_on_deal_id\":20142},\"error\":\"\"}";

    private static final String ADD_ADD_ON_DEAL_MAIN_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"cddfba8d635d609e93a55b0a6c9cf8d1\","
                    + "\"response\":{\"main_item_list\":[{\"item_id\":38001406131,"
                    + "\"status\":1}],\"add_on_deal_id\":20141},\"error\":\"\"}";

    private static final String ADD_ADD_ON_DEAL_SUB_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"976dbd715c1347bc84ec47fb5e5e5dc8\","
                    + "\"response\":{\"add_on_deal_id\":20141,\"sub_item_list\":["
                    + "{\"item_id\":3800024281,\"model_id\":2741736,"
                    + "\"fail_message\":\"Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER\","
                    + "\"fail_error\":\"error_unknown\"},"
                    + "{\"item_id\":3800024381,\"model_id\":2741743,"
                    + "\"fail_message\":\"Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER\","
                    + "\"fail_error\":\"error_unknown\"}]},\"error\":\"\"}";

    private static final String DELETE_ADD_ON_DEAL_OK =
            "{\"message\":\"\",\"request_id\":\"1d3223101a7841faadc7f29f903420f9\","
                    + "\"response\":{\"add_on_deal_id\":11223123},\"error\":\"\"}";

    private static final String DELETE_ADD_ON_DEAL_MAIN_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"a47b92b0e3f2744d6fb78ee0f8579a26\","
                    + "\"response\":{\"main_item_list\":[{\"item_id\":100197906}],"
                    + "\"add_on_deal_id\":12068},\"error\":\"\"}";

    private static final String DELETE_ADD_ON_DEAL_SUB_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"976dbd715c1347bc84ec47fb5e5e5dc8\","
                    + "\"response\":{\"add_on_deal_id\":20141,\"sub_item_list\":["
                    + "{\"item_id\":3800024281,\"model_id\":2741736,"
                    + "\"fail_message\":\"Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER\","
                    + "\"fail_error\":\"error_unknown\"},"
                    + "{\"item_id\":3800024281,\"model_id\":2741743,"
                    + "\"fail_message\":\"Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER\","
                    + "\"fail_error\":\"error_unknown\"}]},\"error\":\"\"}";

    private static final String GET_ADD_ON_DEAL_LIST_OK =
            "{\"message\":\"\",\"request_id\":\"dc46d78810be446693995d31d03312c0\","
                    + "\"response\":{\"add_on_deal_list\":[{\"start_time\":1617105600,"
                    + "\"purchase_min_spend\":\"3.0\",\"promotion_type\":0,\"source\":1,"
                    + "\"add_on_deal_id\":20183,\"end_time\":1617195600,"
                    + "\"add_on_deal_name\":\"Bundle deal name test\",\"per_gift_num\":1,"
                    + "\"promotion_purchase_limit\":12,\"sub_item_priority\":[]}],"
                    + "\"more\":true},\"error\":\"\"}";

    private static final String GET_ADD_ON_DEAL_OK =
            "{\"message\":\"\",\"request_id\":\"c1712c064039dfea0eefe73c7f8cc26d\","
                    + "\"response\":{\"start_time\":1656601200,\"purchase_min_spend\":0,"
                    + "\"source\":1,\"add_on_deal_id\":12069,"
                    + "\"promotion_purchase_limit\":100,\"end_time\":1656604800,"
                    + "\"add_on_deal_name\":\"add on deal test\",\"per_gift_num\":0,"
                    + "\"promotion_type\":0,\"sub_item_priority\":[]},\"error\":\"\"}";

    private static final String GET_ADD_ON_DEAL_MAIN_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"1d62706c18d2b40692cc41976a27e01e\","
                    + "\"response\":{\"main_item_list\":[{\"status\":1,"
                    + "\"item_id\":100862623}],\"add_on_deal_id\":12069},"
                    + "\"error\":\"\"}";

    private static final String GET_ADD_ON_DEAL_SUB_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"072d25a220636b5f226c592044232885\","
                    + "\"response\":{\"add_on_deal_id\":12069,\"sub_item_list\":["
                    + "{\"status\":1,\"item_id\":100760424,\"sub_item_limit\":1000000,"
                    + "\"price\":{\"promo_input_price\":400,\"promo_price\":400}},"
                    + "{\"status\":2,\"item_id\":100639503,\"sub_item_limit\":1000000,"
                    + "\"price\":{\"promo_input_price\":700,\"promo_price\":700}}]},"
                    + "\"error\":\"\"}";

    private static final String UPDATE_ADD_ON_DEAL_OK =
            "{\"message\":\"\",\"request_id\":\"a8a6c05ae225bef9e562c7b78a0b2677\","
                    + "\"response\":{\"start_time\":1656601200,\"purchase_min_spend\":0,"
                    + "\"source\":1,\"add_on_deal_id\":12069,"
                    + "\"promotion_purchase_limit\":100,\"end_time\":1656604800,"
                    + "\"add_on_deal_name\":\"bundle deal test qweass\",\"per_gift_num\":0,"
                    + "\"promotion_type\":0,\"sub_item_priority\":[100760424]},"
                    + "\"error\":\"\"}";

    private static final String UPDATE_ADD_ON_DEAL_MAIN_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"f58b21d56343d4297c339f92b611886c\","
                    + "\"response\":{\"main_item_list\":[{\"item_id\":100862623,"
                    + "\"status\":2}],\"add_on_deal_id\":12069},\"error\":\"\"}";

    private static final String UPDATE_ADD_ON_DEAL_SUB_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"0ec1535f87985a5e96a329fc7b51caf9\","
                    + "\"response\":{\"add_on_deal_id\":12069,\"sub_item_list\":["
                    + "{\"status\":1,\"item_id\":100760424,\"sub_item_limit\":12,"
                    + "\"sub_item_input_price\":390}]},\"error\":\"\"}";

    private static final String END_ADD_ON_DEAL_OK =
            "{\"message\":\"\",\"request_id\":\"92f89a78eebd3416e96f3db8e1092a85\","
                    + "\"response\":{\"add_on_deal_id\":12068},\"error\":\"\"}";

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
        cannedBodies.put("/api/v2/add_on_deal/add_add_on_deal", ADD_ADD_ON_DEAL_OK);
        cannedBodies.put("/api/v2/add_on_deal/add_add_on_deal_main_item",
                ADD_ADD_ON_DEAL_MAIN_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/add_add_on_deal_sub_item",
                ADD_ADD_ON_DEAL_SUB_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/delete_add_on_deal", DELETE_ADD_ON_DEAL_OK);
        cannedBodies.put("/api/v2/add_on_deal/delete_add_on_deal_main_item",
                DELETE_ADD_ON_DEAL_MAIN_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/delete_add_on_deal_sub_item",
                DELETE_ADD_ON_DEAL_SUB_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/get_add_on_deal_list",
                GET_ADD_ON_DEAL_LIST_OK);
        cannedBodies.put("/api/v2/add_on_deal/get_add_on_deal", GET_ADD_ON_DEAL_OK);
        cannedBodies.put("/api/v2/add_on_deal/get_add_on_deal_main_item",
                GET_ADD_ON_DEAL_MAIN_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/get_add_on_deal_sub_item",
                GET_ADD_ON_DEAL_SUB_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/update_add_on_deal", UPDATE_ADD_ON_DEAL_OK);
        cannedBodies.put("/api/v2/add_on_deal/update_add_on_deal_main_item",
                UPDATE_ADD_ON_DEAL_MAIN_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/update_add_on_deal_sub_item",
                UPDATE_ADD_ON_DEAL_SUB_ITEM_OK);
        cannedBodies.put("/api/v2/add_on_deal/end_add_on_deal", END_ADD_ON_DEAL_OK);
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

    private ShopeeAddOnDealApi api() {
        return new ShopeeAddOnDealApi(newClient());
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
    void addAddOnDealEndToEnd() {
        AddAddOnDealRequest req = AddAddOnDealRequest.builder()
                .addOnDealName("add on deal name test")
                .startTime(1624864213L)
                .endTime(1625382613L)
                .promotionType(0)
                .purchaseMinSpend(11.1)
                .perGiftNum(11)
                .promotionPurchaseLimit(12)
                .build();
        ShopeeApiResponse<AddOnDealIdResult> resp =
                api().addAddOnDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(20142L), resp.requireData().getAddOnDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/add_add_on_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_name\":\"add on deal name test\""),
                c.body);
        assertTrue(c.body.contains("\"start_time\":1624864213"), c.body);
        assertTrue(c.body.contains("\"end_time\":1625382613"), c.body);
        assertTrue(c.body.contains("\"promotion_type\":0"), c.body);
        assertTrue(c.body.contains("\"purchase_min_spend\":11.1"), c.body);
        assertTrue(c.body.contains("\"per_gift_num\":11"), c.body);
        assertTrue(c.body.contains("\"promotion_purchase_limit\":12"), c.body);
    }

    @Test
    void addAddOnDealMainItemEndToEnd() {
        MainItemEntry entry =
                new MainItemEntry();
        entry.setItemId(38001406131L);
        entry.setStatus(1);

        AddAddOnDealMainItemRequest req = AddAddOnDealMainItemRequest.builder()
                .addOnDealId(20141L)
                .mainItemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<AddOnDealMainItemResult> resp =
                api().addAddOnDealMainItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddOnDealMainItemResult data = resp.requireData();
        assertEquals(Long.valueOf(20141L), data.getAddOnDealId());
        assertEquals(1, data.getMainItemList().size());
        assertEquals(Long.valueOf(38001406131L), data.getMainItemList().get(0).getItemId());
        assertEquals(Integer.valueOf(1), data.getMainItemList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/add_add_on_deal_main_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":20141"), c.body);
        assertTrue(c.body.contains("\"item_id\":38001406131"), c.body);
        assertTrue(c.body.contains("\"status\":1"), c.body);
    }

    @Test
    void addAddOnDealSubItemEndToEnd() {
        SubItemEntry entry =
                new SubItemEntry();
        entry.setItemId(3800024281L);
        entry.setModelId(2741736L);
        entry.setStatus(1);
        entry.setSubItemInputPrice(159293.0);
        entry.setSubItemLimit(10);

        AddAddOnDealSubItemRequest req = AddAddOnDealSubItemRequest.builder()
                .addOnDealId(20141L)
                .subItemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<AddAddOnDealSubItemResult> resp =
                api().addAddOnDealSubItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddAddOnDealSubItemResult data = resp.requireData();
        assertEquals(Long.valueOf(20141L), data.getAddOnDealId());
        assertEquals(2, data.getSubItemList().size());
        assertEquals(Long.valueOf(3800024281L), data.getSubItemList().get(0).getItemId());
        assertEquals(Long.valueOf(2741736L), data.getSubItemList().get(0).getModelId());
        assertEquals("error_unknown", data.getSubItemList().get(0).getFailError());
        assertTrue(data.getSubItemList().get(0).getFailMessage()
                .contains("ADD_ON_DEAL_PURCHASE_LIMIT_OVER"));
        assertNull(data.getSubItemList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/add_add_on_deal_sub_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":20141"), c.body);
        assertTrue(c.body.contains("\"item_id\":3800024281"), c.body);
        assertTrue(c.body.contains("\"model_id\":2741736"), c.body);
        assertTrue(c.body.contains("\"sub_item_input_price\":159293.0"), c.body);
        assertTrue(c.body.contains("\"sub_item_limit\":10"), c.body);
    }

    @Test
    void deleteAddOnDealEndToEnd() {
        DeleteAddOnDealRequest req =
                DeleteAddOnDealRequest.builder().addOnDealId(11223123L).build();
        ShopeeApiResponse<AddOnDealIdResult> resp =
                api().deleteAddOnDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(11223123L), resp.requireData().getAddOnDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/delete_add_on_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":11223123"), c.body);
    }

    @Test
    void deleteAddOnDealMainItemEndToEnd() {
        DeleteAddOnDealMainItemRequest req = DeleteAddOnDealMainItemRequest.builder()
                .addOnDealId(12068L)
                .mainItemList(Collections.singletonList(100197906L))
                .build();
        ShopeeApiResponse<DeleteAddOnDealMainItemResult> resp =
                api().deleteAddOnDealMainItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteAddOnDealMainItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12068L), data.getAddOnDealId());
        assertEquals(1, data.getMainItemList().size());
        assertEquals(Long.valueOf(100197906L),
                data.getMainItemList().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/delete_add_on_deal_main_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":12068"), c.body);
        assertTrue(c.body.contains("[100197906]"), c.body);
    }

    @Test
    void deleteAddOnDealSubItemEndToEnd() {
        DeleteAddOnDealSubItemRequest.SubItemRefEntry entry =
                new DeleteAddOnDealSubItemRequest.SubItemRefEntry();
        entry.setItemId(3800024281L);
        entry.setModelId(2741736L);

        DeleteAddOnDealSubItemRequest req = DeleteAddOnDealSubItemRequest.builder()
                .addOnDealId(20141L)
                .subItemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<DeleteAddOnDealSubItemResult> resp =
                api().deleteAddOnDealSubItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteAddOnDealSubItemResult data = resp.requireData();
        assertEquals(Long.valueOf(20141L), data.getAddOnDealId());
        assertEquals(2, data.getSubItemList().size());
        assertEquals(Long.valueOf(3800024281L), data.getSubItemList().get(0).getItemId());
        assertEquals(Long.valueOf(2741743L), data.getSubItemList().get(1).getModelId());
        assertEquals("error_unknown", data.getSubItemList().get(1).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/delete_add_on_deal_sub_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":20141"), c.body);
        assertTrue(c.body.contains("\"item_id\":3800024281"), c.body);
        assertTrue(c.body.contains("\"model_id\":2741736"), c.body);
    }

    @Test
    void getAddOnDealListEndToEnd() {
        GetAddOnDealListRequest req = GetAddOnDealListRequest.builder()
                .promotionStatus("all")
                .pageNo(1)
                .pageSize(100)
                .build();
        ShopeeApiResponse<GetAddOnDealListResult> resp =
                api().getAddOnDealList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAddOnDealListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(1, data.getAddOnDealList().size());
        GetAddOnDealListResult.AddOnDealListEntry entry =
                data.getAddOnDealList().get(0);
        assertEquals(Long.valueOf(20183L), entry.getAddOnDealId());
        assertEquals("Bundle deal name test", entry.getAddOnDealName());
        assertEquals(Long.valueOf(1617105600L), entry.getStartTime());
        assertEquals(Long.valueOf(1617195600L), entry.getEndTime());
        assertEquals(Integer.valueOf(0), entry.getPromotionType());
        assertEquals(Double.valueOf(3.0), entry.getPurchaseMinSpend());
        assertEquals(Integer.valueOf(1), entry.getPerGiftNum());
        assertEquals(Integer.valueOf(12), entry.getPromotionPurchaseLimit());
        assertEquals(Integer.valueOf(1), entry.getSource());
        assertTrue(entry.getSubItemPriority().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("all", q.get("promotion_status"));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getAddOnDealEndToEnd() {
        GetAddOnDealIdRequest req =
                GetAddOnDealIdRequest.builder().addOnDealId(12069L).build();
        ShopeeApiResponse<AddOnDealInfoResult> resp =
                api().getAddOnDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddOnDealInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals("add on deal test", data.getAddOnDealName());
        assertEquals(Long.valueOf(1656601200L), data.getStartTime());
        assertEquals(Long.valueOf(1656604800L), data.getEndTime());
        assertEquals(Integer.valueOf(0), data.getPromotionType());
        assertEquals(Double.valueOf(0.0), data.getPurchaseMinSpend());
        assertEquals(Integer.valueOf(0), data.getPerGiftNum());
        assertEquals(Integer.valueOf(100), data.getPromotionPurchaseLimit());
        assertEquals(Integer.valueOf(1), data.getSource());
        assertTrue(data.getSubItemPriority().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/add_on_deal/get_add_on_deal", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("12069", q.get("add_on_deal_id"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getAddOnDealMainItemEndToEnd() {
        GetAddOnDealIdRequest req =
                GetAddOnDealIdRequest.builder().addOnDealId(12069L).build();
        ShopeeApiResponse<AddOnDealMainItemResult> resp =
                api().getAddOnDealMainItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddOnDealMainItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals(1, data.getMainItemList().size());
        assertEquals(Long.valueOf(100862623L), data.getMainItemList().get(0).getItemId());
        assertEquals(Integer.valueOf(1), data.getMainItemList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/add_on_deal/get_add_on_deal_main_item", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("12069", q.get("add_on_deal_id"));
    }

    @Test
    void getAddOnDealSubItemEndToEnd() {
        GetAddOnDealIdRequest req =
                GetAddOnDealIdRequest.builder().addOnDealId(12069L).build();
        ShopeeApiResponse<GetAddOnDealSubItemResult> resp =
                api().getAddOnDealSubItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAddOnDealSubItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals(2, data.getSubItemList().size());
        GetAddOnDealSubItemResult.GetSubItemEntry first = data.getSubItemList().get(0);
        assertEquals(Long.valueOf(100760424L), first.getItemId());
        assertEquals(Integer.valueOf(1), first.getStatus());
        assertEquals(Integer.valueOf(1000000), first.getSubItemLimit());
        assertNull(first.getModelId());
        assertEquals(Double.valueOf(400.0), first.getPrice().getPromoInputPrice());
        assertEquals(Double.valueOf(400.0), first.getPrice().getPromoPrice());
        assertEquals(Long.valueOf(100639503L), data.getSubItemList().get(1).getItemId());
        assertEquals(Integer.valueOf(2), data.getSubItemList().get(1).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/add_on_deal/get_add_on_deal_sub_item", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("12069", q.get("add_on_deal_id"));
    }

    @Test
    void updateAddOnDealEndToEnd() {
        UpdateAddOnDealRequest req = UpdateAddOnDealRequest.builder()
                .addOnDealId(12069L)
                .addOnDealName("bundle deal test qweass")
                .startTime(1656511212L)
                .endTime(1661868012L)
                .purchaseMinSpend(0.0)
                .perGiftNum(0)
                .promotionPurchaseLimit(100)
                .subItemPriority(Collections.singletonList(100760424L))
                .build();
        ShopeeApiResponse<AddOnDealInfoResult> resp =
                api().updateAddOnDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddOnDealInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals("bundle deal test qweass", data.getAddOnDealName());
        assertEquals(Integer.valueOf(0), data.getPromotionType());
        assertEquals(Collections.singletonList(100760424L), data.getSubItemPriority());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/update_add_on_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":12069"), c.body);
        assertTrue(c.body.contains("\"add_on_deal_name\":\"bundle deal test qweass\""),
                c.body);
        assertTrue(c.body.contains("\"start_time\":1656511212"), c.body);
        assertTrue(c.body.contains("\"end_time\":1661868012"), c.body);
        assertTrue(c.body.contains("\"purchase_min_spend\":0.0"), c.body);
        assertTrue(c.body.contains("\"per_gift_num\":0"), c.body);
        assertTrue(c.body.contains("\"promotion_purchase_limit\":100"), c.body);
        assertTrue(c.body.contains("\"sub_item_priority\":[100760424]"), c.body);
    }

    @Test
    void updateAddOnDealMainItemEndToEnd() {
        MainItemEntry entry =
                new MainItemEntry();
        entry.setItemId(100862623L);
        entry.setStatus(2);

        UpdateAddOnDealMainItemRequest req = UpdateAddOnDealMainItemRequest.builder()
                .addOnDealId(12069L)
                .mainItemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<AddOnDealMainItemResult> resp =
                api().updateAddOnDealMainItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddOnDealMainItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals(Integer.valueOf(2), data.getMainItemList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/update_add_on_deal_main_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":12069"), c.body);
        assertTrue(c.body.contains("\"item_id\":100862623"), c.body);
        assertTrue(c.body.contains("\"status\":2"), c.body);
    }

    @Test
    void updateAddOnDealSubItemEndToEnd() {
        SubItemEntry entry =
                new SubItemEntry();
        entry.setItemId(100760424L);
        entry.setModelId(20760424L);
        entry.setStatus(1);
        entry.setSubItemInputPrice(390.0);
        entry.setSubItemLimit(12);

        UpdateAddOnDealSubItemRequest req = UpdateAddOnDealSubItemRequest.builder()
                .addOnDealId(12069L)
                .subItemList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<UpdateAddOnDealSubItemResult> resp =
                api().updateAddOnDealSubItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateAddOnDealSubItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12069L), data.getAddOnDealId());
        assertEquals(1, data.getSubItemList().size());
        UpdateAddOnDealSubItemResult.UpdateSubItemEntry first =
                data.getSubItemList().get(0);
        assertEquals(Long.valueOf(100760424L), first.getItemId());
        assertEquals(Integer.valueOf(1), first.getStatus());
        assertEquals(Double.valueOf(390.0), first.getSubItemInputPrice());
        assertEquals(Integer.valueOf(12), first.getSubItemLimit());
        assertNull(first.getModelId());
        assertNull(first.getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/update_add_on_deal_sub_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":12069"), c.body);
        assertTrue(c.body.contains("\"item_id\":100760424"), c.body);
        assertTrue(c.body.contains("\"model_id\":20760424"), c.body);
        assertTrue(c.body.contains("\"sub_item_input_price\":390.0"), c.body);
        assertTrue(c.body.contains("\"sub_item_limit\":12"), c.body);
    }

    @Test
    void endAddOnDealEndToEnd() {
        EndAddOnDealRequest req =
                EndAddOnDealRequest.builder().addOnDealId(12068L).build();
        ShopeeApiResponse<AddOnDealIdResult> resp =
                api().endAddOnDeal(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(12068L), resp.requireData().getAddOnDealId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/add_on_deal/end_add_on_deal", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"add_on_deal_id\":12068"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void addAddOnDealRejectsInvalidPromotionType() {
        assertThrows(IllegalArgumentException.class, () ->
                AddAddOnDealRequest.builder()
                        .addOnDealName("add on deal name test")
                        .startTime(1624864213L)
                        .endTime(1625382613L)
                        .promotionType(7)
                        .purchaseMinSpend(11.1)
                        .perGiftNum(11)
                        .promotionPurchaseLimit(12)
                        .build());
    }

    @Test
    void addAddOnDealMainItemRejectsInvalidStatus() {
        MainItemEntry entry =
                new MainItemEntry();
        entry.setItemId(38001406131L);
        entry.setStatus(9);
        assertThrows(IllegalArgumentException.class, () ->
                AddAddOnDealMainItemRequest.builder()
                        .addOnDealId(20141L)
                        .mainItemList(Collections.singletonList(entry))
                        .build());
    }

    @Test
    void getAddOnDealListRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                GetAddOnDealListRequest.builder()
                        .promotionStatus("bogus")
                        .pageNo(1)
                        .pageSize(100)
                        .build());
    }

    @Test
    void updateAddOnDealRejectsEndBeforeStart() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateAddOnDealRequest.builder()
                        .addOnDealId(12069L)
                        .addOnDealName("bundle deal test qweass")
                        .startTime(1661868012L)
                        .endTime(1656511212L)
                        .purchaseMinSpend(0.0)
                        .perGiftNum(0)
                        .promotionPurchaseLimit(100)
                        .subItemPriority(Collections.singletonList(100760424L))
                        .build());
    }

    @Test
    void deleteAddOnDealMainItemRejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () ->
                DeleteAddOnDealMainItemRequest.builder()
                        .addOnDealId(12068L)
                        .mainItemList(Collections.<Long>emptyList())
                        .build());
    }
}
