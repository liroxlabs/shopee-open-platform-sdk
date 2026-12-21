package io.github.liroxlabs.shopee.api.shopcategory;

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

import io.github.liroxlabs.shopee.api.shopcategory.model.request.AddItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.AddShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.DeleteItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.DeleteShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.GetShopCategoryListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.UpdateShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.AddShopCategoryResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.DeleteShopCategoryResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.GetShopCategoryListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.ShopCategoryItemListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.UpdateShopCategoryResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the shop category module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples.
 */
class ShopeeShopCategoryApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String ADD_SHOP_CATEGORY_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"shop_category_id\":29333},"
                    + "\"request_id\":\"7f22f503112102b848045323686d6b6b\"}";

    private static final String GET_SHOP_CATEGORY_LIST_OK =
            "{\"request_id\":\"26982ef64176bd5730503d0342514f9e\",\"message\":\"\","
                    + "\"error\":\"\","
                    + "\"response\":{\"shop_categorys\":["
                    + "{\"shop_category_id\":114559550,\"status\":2,"
                    + "\"name\":\"rule-based joandy test\",\"sort_weight\":52,"
                    + "\"created_by\":\"Seller | Rule Selection\"},"
                    + "{\"shop_category_id\":136321997,\"status\":2,"
                    + "\"name\":\"12345\",\"sort_weight\":31,"
                    + "\"created_by\":\"Seller | Rule Selection\"},"
                    + "{\"shop_category_id\":129856824,\"status\":2,\"name\":\"\u6700\u8fd1\","
                    + "\"sort_weight\":25,\"created_by\":\"Seller | Manual Selection\"},"
                    + "{\"shop_category_id\":147916931,\"status\":2,"
                    + "\"name\":\"Pants & Leggings\",\"sort_weight\":-1,"
                    + "\"created_by\":\"System | Pants & Leggings\"}],"
                    + "\"more\":true,\"total_count\":45}}";

    private static final String DELETE_SHOP_CATEGORY_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"shop_category_id\":9209570},"
                    + "\"request_id\":\"7d5a89985a362f381d82e6499454ac6f\"}";

    private static final String UPDATE_SHOP_CATEGORY_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"status\":\"NORMAL\",\"shop_category_id\":29333,"
                    + "\"sort_weight\":21,\"name\":\"OA_V2_11\"},"
                    + "\"request_id\":\"062afea7ca7c225a7966b5bf97570bc1\"}";

    private static final String ADD_ITEM_LIST_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"shop_category_id\":29333,\"current_count\":4},"
                    + "\"request_id\":\"443c21064284ea183afc0305de607902\"}";

    private static final String GET_ITEM_LIST_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"item_list\":[100908154,100908155],"
                    + "\"more\":false,\"total_count\":2},"
                    + "\"request_id\":\"375ae1023f7396e34904fddfaafed901\"}";

    private static final String DELETE_ITEM_LIST_OK =
            "{\"request_id\":\"2bf799cd6f6bb4a1486519c3def3280c\",\"message\":\"\","
                    + "\"error\":\"\","
                    + "\"response\":{\"shop_category_id\":29333,\"current_count\":0,"
                    + "\"invalid_item_id_list\":["
                    + "{\"item_id\":100908152,"
                    + "\"fail_message\":\"The item id you provided not exist in"
                    + " category. Please check.\","
                    + "\"fail_error\":\"err_not_exist_item\"},"
                    + "{\"item_id\":100908153,"
                    + "\"fail_message\":\"The item id you provided not exist in"
                    + " category. Please check.\","
                    + "\"fail_error\":\"err_not_exist_item\"}]}}";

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
        cannedBodies.put("/api/v2/shop_category/add_shop_category",
                ADD_SHOP_CATEGORY_OK);
        cannedBodies.put("/api/v2/shop_category/get_shop_category_list",
                GET_SHOP_CATEGORY_LIST_OK);
        cannedBodies.put("/api/v2/shop_category/delete_shop_category",
                DELETE_SHOP_CATEGORY_OK);
        cannedBodies.put("/api/v2/shop_category/update_shop_category",
                UPDATE_SHOP_CATEGORY_OK);
        cannedBodies.put("/api/v2/shop_category/add_item_list", ADD_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/shop_category/get_item_list", GET_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/shop_category/delete_item_list", DELETE_ITEM_LIST_OK);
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

    private ShopeeShopCategoryApi api() {
        return new ShopeeShopCategoryApi(newClient());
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
    void addShopCategoryEndToEnd() {
        AddShopCategoryRequest req = AddShopCategoryRequest.builder()
                .name("OA_V2_1")
                .sortWeight(21)
                .build();
        ShopeeApiResponse<AddShopCategoryResult> resp =
                api().addShopCategory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(29333L), resp.requireData().getShopCategoryId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_category/add_shop_category", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"name\":\"OA_V2_1\""), c.body);
        assertTrue(c.body.contains("\"sort_weight\":21"), c.body);
    }

    @Test
    void getShopCategoryListEndToEnd() {
        GetShopCategoryListRequest req = GetShopCategoryListRequest.builder()
                .pageNo(1)
                .pageSize(100)
                .build();
        ShopeeApiResponse<GetShopCategoryListResult> resp =
                api().getShopCategoryList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopCategoryListResult data = resp.requireData();
        assertEquals(Integer.valueOf(45), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(4, data.getShopCategorys().size());
        GetShopCategoryListResult.ShopCategoryEntry first =
                data.getShopCategorys().get(0);
        assertEquals(Long.valueOf(114559550L), first.getShopCategoryId());
        assertEquals(Integer.valueOf(2), first.getStatus());
        assertEquals("rule-based joandy test", first.getName());
        assertEquals(Integer.valueOf(52), first.getSortWeight());
        assertEquals("Seller | Rule Selection", first.getCreatedBy());
        assertEquals("\u6700\u8fd1", data.getShopCategorys().get(2).getName());
        assertEquals(Integer.valueOf(-1),
                data.getShopCategorys().get(3).getSortWeight());
        assertEquals("Pants & Leggings", data.getShopCategorys().get(3).getName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void deleteShopCategoryEndToEnd() {
        DeleteShopCategoryRequest req =
                DeleteShopCategoryRequest.builder().shopCategoryId(9209570L).build();
        ShopeeApiResponse<DeleteShopCategoryResult> resp =
                api().deleteShopCategory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteShopCategoryResult data = resp.requireData();
        assertEquals(Long.valueOf(9209570L), data.getShopCategoryId());
        assertNull(data.getMsg());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_category/delete_shop_category", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_category_id\":9209570"), c.body);
    }

    @Test
    void updateShopCategoryEndToEnd() {
        UpdateShopCategoryRequest req = UpdateShopCategoryRequest.builder()
                .shopCategoryId(29333L)
                .name("OA_V2_11")
                .sortWeight(21)
                .status("NORMAL")
                .build();
        ShopeeApiResponse<UpdateShopCategoryResult> resp =
                api().updateShopCategory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateShopCategoryResult data = resp.requireData();
        assertEquals(Long.valueOf(29333L), data.getShopCategoryId());
        assertEquals("OA_V2_11", data.getName());
        assertEquals(Integer.valueOf(21), data.getSortWeight());
        assertEquals("NORMAL", data.getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_category/update_shop_category", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_category_id\":29333"), c.body);
        assertTrue(c.body.contains("\"name\":\"OA_V2_11\""), c.body);
        assertTrue(c.body.contains("\"sort_weight\":21"), c.body);
        assertTrue(c.body.contains("\"status\":\"NORMAL\""), c.body);
    }

    @Test
    void addItemListEndToEnd() {
        AddItemListRequest req = AddItemListRequest.builder()
                .shopCategoryId(29333L)
                .itemList(Arrays.asList(100908152L, 100908153L, 100908154L, 100908155L))
                .build();
        ShopeeApiResponse<ShopCategoryItemListResult> resp =
                api().addItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ShopCategoryItemListResult data = resp.requireData();
        assertEquals(Long.valueOf(29333L), data.getShopCategoryId());
        assertEquals(Integer.valueOf(4), data.getCurrentCount());
        assertNull(data.getInvalidItemIdList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_category/add_item_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_category_id\":29333"), c.body);
        assertTrue(c.body.contains("[100908152,100908153,100908154,100908155]"),
                c.body);
    }

    @Test
    void getItemListEndToEnd() {
        GetItemListRequest req = GetItemListRequest.builder()
                .shopCategoryId(231232L)
                .pageSize(20)
                .pageNo(4)
                .build();
        ShopeeApiResponse<GetItemListResult> resp =
                api().getItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemListResult data = resp.requireData();
        assertEquals(Integer.valueOf(2), data.getTotalCount());
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(Arrays.asList(100908154L, 100908155L), data.getItemList());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("231232", q.get("shop_category_id"));
        assertEquals("20", q.get("page_size"));
        assertEquals("4", q.get("page_no"));
    }

    @Test
    void deleteItemListEndToEnd() {
        DeleteItemListRequest req = DeleteItemListRequest.builder()
                .shopCategoryId(29333L)
                .itemList(Arrays.asList(100908152L, 100908153L))
                .build();
        ShopeeApiResponse<ShopCategoryItemListResult> resp =
                api().deleteItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ShopCategoryItemListResult data = resp.requireData();
        assertEquals(Long.valueOf(29333L), data.getShopCategoryId());
        assertEquals(Integer.valueOf(0), data.getCurrentCount());
        assertEquals(2, data.getInvalidItemIdList().size());
        assertEquals(Long.valueOf(100908152L),
                data.getInvalidItemIdList().get(0).getItemId());
        assertEquals("err_not_exist_item",
                data.getInvalidItemIdList().get(0).getFailError());
        assertEquals("The item id you provided not exist in category. Please check.",
                data.getInvalidItemIdList().get(0).getFailMessage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_category/delete_item_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_category_id\":29333"), c.body);
        assertTrue(c.body.contains("[100908152,100908153]"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void addShopCategoryRejectsMissingName() {
        assertThrows(IllegalArgumentException.class, () ->
                AddShopCategoryRequest.builder().name("  ").sortWeight(21).build());
    }

    @Test
    void updateShopCategoryRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateShopCategoryRequest.builder()
                        .shopCategoryId(29333L)
                        .name("OA_V2_11")
                        .sortWeight(21)
                        .status("bogus")
                        .build());
    }

    @Test
    void addItemListRejectsOversizedList() {
        List<Long> tooMany = new ArrayList<Long>();
        for (int i = 0; i < AddItemListRequest.MAX_ITEM_COUNT + 1; i++) {
            tooMany.add(100000000L + i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                AddItemListRequest.builder()
                        .shopCategoryId(29333L)
                        .itemList(tooMany)
                        .build());
    }

    @Test
    void getShopCategoryListRejectsZeroPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetShopCategoryListRequest.builder().pageNo(0).pageSize(100).build());
    }
}