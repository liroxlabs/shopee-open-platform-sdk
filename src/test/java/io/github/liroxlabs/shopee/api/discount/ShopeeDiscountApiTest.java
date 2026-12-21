package io.github.liroxlabs.shopee.api.discount;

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

import io.github.liroxlabs.shopee.api.discount.model.request.AddDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.AddDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteSipDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.EndDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetDiscountListRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetSipDiscountsRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.SetSipDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.UpdateDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.UpdateDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.response.AddDiscountItemResult;
import io.github.liroxlabs.shopee.api.discount.model.response.AddDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DeleteDiscountItemResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DeleteSipDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DiscountModifyResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetDiscountListResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetSipDiscountsResult;
import io.github.liroxlabs.shopee.api.discount.model.response.SipDiscountEntry;
import io.github.liroxlabs.shopee.api.discount.model.response.UpdateDiscountItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the discount module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples.
 */
class ShopeeDiscountApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String ADD_DISCOUNT_OK =
            "{\"message\":\"\",\"request_id\":\"b4db3f9ee101ceb355448dae39dac0be\","
                    + "\"response\":{\"discount_id\":665123666665499},\"error\":\"\"}";

    private static final String ADD_DISCOUNT_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"22d9fd4dc703186b25a1f54d83bd535e\","
                    + "\"response\":{\"discount_id\":665123666665499,\"count\":2,"
                    + "\"error_list\":[],\"warning\":\"\"},\"error\":\"\"}";

    private static final String DELETE_DISCOUNT_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"response\":{\"discount_id\":665123666665499,\"modify_time\":1610434295},"
                    + "\"request_id\":\"c8922409fe9c41103daf2200ee92a2ca\"}";

    private static final String DELETE_DISCOUNT_ITEM_OK =
            "{\"message\":\"\",\"request_id\":\"9b0bbba0757f9fee6eacbf8a48486398\","
                    + "\"response\":{\"discount_id\":665123666665499,\"error_list\":[]},"
                    + "\"error\":\"\"}";

    private static final String GET_DISCOUNT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"da6b348a4a5e4162b885ecc73c85297f\","
                    + "\"response\":{\"status\":\"ongoing\","
                    + "\"discount_name\":\"test-upload-keep\",\"item_list\":["
                    + "{\"item_id\":2800140208,\"item_name\":\"hahahahahah\","
                    + "\"normal_stock\":10,\"item_promotion_stock\":12,"
                    + "\"item_original_price\":11.1,\"item_promotion_price\":1.92,"
                    + "\"item_inflated_price_of_original_price\":12.1,"
                    + "\"item_inflated_price_of_promotion_price\":12,"
                    + "\"item_local_price\":9.99,\"item_local_promotion_price\":1.72,"
                    + "\"model_list\":[{\"model_id\":1755762,\"model_name\":\"hahahahah\","
                    + "\"model_normal_stock\":2,\"model_promotion_stock\":10,"
                    + "\"model_original_price\":1.9,\"model_promotion_price\":1.86,"
                    + "\"model_inflated_price_of_original_price\":2.2,"
                    + "\"model_inflated_price_of_promotion_price\":2.1,"
                    + "\"model_local_price\":1.71,\"model_local_promotion_price\":1.67}],"
                    + "\"purchase_limit\":1}],"
                    + "\"start_time\":1604408400,\"discount_id\":1000029882,"
                    + "\"end_time\":1605276000,\"more\":false}}";

    private static final String GET_DISCOUNT_LIST_OK =
            "{\"message\":\"\",\"request_id\":\"2e922c7e07fd8c9f6c8481b3b8d3d2fe\","
                    + "\"response\":{\"discount_list\":["
                    + "{\"status\":\"ongoing\",\"discount_name\":\"testqwert001\","
                    + "\"start_time\":1644910200,\"discount_id\":1000021581,\"source\":0,"
                    + "\"end_time\":1645864200},"
                    + "{\"status\":\"ongoing\",\"discount_name\":\"testqwerty002\","
                    + "\"start_time\":1644910200,\"discount_id\":1000021582,\"source\":0,"
                    + "\"end_time\":1646037000},"
                    + "{\"status\":\"ongoing\",\"discount_name\":\"testasdfgxcvyt003\","
                    + "\"start_time\":1644909420,\"discount_id\":1000021583,\"source\":0,"
                    + "\"end_time\":1645173000}],"
                    + "\"more\":false},\"error\":\"\"}";

    private static final String UPDATE_DISCOUNT_OK =
            "{\"message\":\"\",\"request_id\":\"47bab8302a3a5f696866eebc3808fc7f\","
                    + "\"response\":{\"discount_id\":661460179119131,\"modify_time\":1656408546},"
                    + "\"error\":\"\"}";

    private static final String UPDATE_DISCOUNT_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"da6b348a4a5e4162b885ecc73c85297f\",\"warning\":\"\","
                    + "\"response\":{\"discount_id\":1000029745,\"count\":1,"
                    + "\"error_list\":[{\"item_id\":1776783,\"model_id\":1776782,"
                    + "\"fail_message\":\"time error\","
                    + "\"fail_error\":\"discount.error_time\"}]}}";

    private static final String END_DISCOUNT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"47bab8302a3a5f696866eebc3808fc7f\","
                    + "\"response\":{\"discount_id\":66512366666549900,"
                    + "\"modify_time\":1656408546}}";

    private static final String GET_SIP_DISCOUNTS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f3300de2e82e651bc000846f01\","
                    + "\"response\":{\"discount_list\":["
                    + "{\"create_time\":1741233412,\"end_time\":1756787212,\"region\":\"SG\","
                    + "\"sip_discount_rate\":10,\"start_time\":1741235212,"
                    + "\"status\":\"ongoing\",\"update_time\":1741233412},"
                    + "{\"create_time\":1741686019,\"end_time\":1757239818,\"region\":\"TW\","
                    + "\"sip_discount_rate\":30,\"start_time\":1741687818,"
                    + "\"status\":\"upcoming\",\"update_time\":1741686019},"
                    + "{\"create_time\":1741147131,\"end_time\":1756700931,\"region\":\"MY\","
                    + "\"sip_discount_rate\":20,\"start_time\":1741148931,"
                    + "\"status\":\"ongoing\",\"update_time\":1741147131},"
                    + "{\"create_time\":1740563735,\"end_time\":1756117535,\"region\":\"PH\","
                    + "\"sip_discount_rate\":20,\"start_time\":1740565535,"
                    + "\"status\":\"ongoing\",\"update_time\":1740563735}]}}";

    private static final String SET_SIP_DISCOUNT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f3300e04ac796fc84da9585701\","
                    + "\"response\":{\"create_time\":1741686627,\"end_time\":1757240426,"
                    + "\"region\":\"TH\",\"sip_discount_rate\":15,"
                    + "\"start_time\":1741688426,\"status\":\"upcoming\","
                    + "\"update_time\":1741686627}}";

    private static final String DELETE_SIP_DISCOUNT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f3300e17fd592d912468724401\","
                    + "\"response\":{\"region\":\"TW\"}}";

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
        cannedBodies.put("/api/v2/discount/add_discount", ADD_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/add_discount_item", ADD_DISCOUNT_ITEM_OK);
        cannedBodies.put("/api/v2/discount/delete_discount", DELETE_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/delete_discount_item", DELETE_DISCOUNT_ITEM_OK);
        cannedBodies.put("/api/v2/discount/get_discount", GET_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/get_discount_list", GET_DISCOUNT_LIST_OK);
        cannedBodies.put("/api/v2/discount/update_discount", UPDATE_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/update_discount_item", UPDATE_DISCOUNT_ITEM_OK);
        cannedBodies.put("/api/v2/discount/end_discount", END_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/get_sip_discounts", GET_SIP_DISCOUNTS_OK);
        cannedBodies.put("/api/v2/discount/set_sip_discount", SET_SIP_DISCOUNT_OK);
        cannedBodies.put("/api/v2/discount/delete_sip_discount", DELETE_SIP_DISCOUNT_OK);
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

    private ShopeeDiscountApi api() {
        return new ShopeeDiscountApi(newClient());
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
    void addDiscountEndToEnd() {
        AddDiscountRequest req = AddDiscountRequest.builder()
                .discountName("test-create")
                .startTime(1624864213L)
                .endTime(1625382613L)
                .build();
        ShopeeApiResponse<AddDiscountResult> resp =
                api().addDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(665123666665499L), resp.requireData().getDiscountId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/add_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_name\":\"test-create\""), c.body);
        assertTrue(c.body.contains("\"start_time\":1624864213"), c.body);
        assertTrue(c.body.contains("\"end_time\":1625382613"), c.body);
    }

    @Test
    void addDiscountItemEndToEnd() {
        AddDiscountItemRequest.ModelEntry model =
                new AddDiscountItemRequest.ModelEntry();
        model.setModelId(1776782L);
        model.setModelPromotionPrice(11.0);
        model.setModelPromotionStock(22);

        AddDiscountItemRequest.ItemEntry item = new AddDiscountItemRequest.ItemEntry();
        item.setItemId(1776783L);
        item.setItemPromotionPrice(11.0);
        item.setItemPromotionStock(22);
        item.setModelList(Collections.singletonList(model));
        item.setPurchaseLimit(2);

        AddDiscountItemRequest req = AddDiscountItemRequest.builder()
                .discountId(665123666665499L)
                .itemList(Collections.singletonList(item))
                .build();
        ShopeeApiResponse<AddDiscountItemResult> resp =
                api().addDiscountItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddDiscountItemResult data = resp.requireData();
        assertEquals(Long.valueOf(665123666665499L), data.getDiscountId());
        assertEquals(Integer.valueOf(2), data.getCount());
        assertTrue(data.getErrorList().isEmpty());
        assertEquals("", data.getWarning());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/add_discount_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":665123666665499"), c.body);
        assertTrue(c.body.contains("\"item_id\":1776783"), c.body);
        assertTrue(c.body.contains("\"item_promotion_price\":11.0"), c.body);
        assertTrue(c.body.contains("\"model_id\":1776782"), c.body);
        assertTrue(c.body.contains("\"model_promotion_price\":11.0"), c.body);
        assertTrue(c.body.contains("\"purchase_limit\":2"), c.body);
    }

    @Test
    void deleteDiscountEndToEnd() {
        DeleteDiscountRequest req =
                DeleteDiscountRequest.builder().discountId(665123666665499L).build();
        ShopeeApiResponse<DiscountModifyResult> resp =
                api().deleteDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DiscountModifyResult data = resp.requireData();
        assertEquals(Long.valueOf(665123666665499L), data.getDiscountId());
        assertEquals(Long.valueOf(1610434295L), data.getModifyTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/delete_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":665123666665499"), c.body);
    }

    @Test
    void deleteDiscountItemEndToEnd() {
        DeleteDiscountItemRequest req = DeleteDiscountItemRequest.builder()
                .discountId(665123666665499L)
                .itemId(1776783L)
                .modelId(1467683L)
                .build();
        ShopeeApiResponse<DeleteDiscountItemResult> resp =
                api().deleteDiscountItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteDiscountItemResult data = resp.requireData();
        assertEquals(Long.valueOf(665123666665499L), data.getDiscountId());
        assertTrue(data.getErrorList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/delete_discount_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":665123666665499"), c.body);
        assertTrue(c.body.contains("\"item_id\":1776783"), c.body);
        assertTrue(c.body.contains("\"model_id\":1467683"), c.body);
    }

    @Test
    void getDiscountEndToEnd() {
        GetDiscountRequest req = GetDiscountRequest.builder()
                .discountId(1000029882L)
                .pageNo(1)
                .pageSize(50)
                .build();
        ShopeeApiResponse<GetDiscountResult> resp =
                api().getDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetDiscountResult data = resp.requireData();
        assertEquals("ongoing", data.getStatus());
        assertEquals("test-upload-keep", data.getDiscountName());
        assertEquals(Long.valueOf(1000029882L), data.getDiscountId());
        assertEquals(Long.valueOf(1604408400L), data.getStartTime());
        assertEquals(Long.valueOf(1605276000L), data.getEndTime());
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(1, data.getItemList().size());
        GetDiscountResult.DiscountItemEntry item = data.getItemList().get(0);
        assertEquals(Long.valueOf(2800140208L), item.getItemId());
        assertEquals("hahahahahah", item.getItemName());
        assertEquals(Integer.valueOf(10), item.getNormalStock());
        assertEquals(Integer.valueOf(12), item.getItemPromotionStock());
        assertEquals(Double.valueOf(11.1), item.getItemOriginalPrice());
        assertEquals(Double.valueOf(1.92), item.getItemPromotionPrice());
        assertEquals(Double.valueOf(12.1), item.getItemInflatedPriceOfOriginalPrice());
        assertEquals(Double.valueOf(12.0), item.getItemInflatedPriceOfPromotionPrice());
        assertEquals(Double.valueOf(9.99), item.getItemLocalPrice());
        assertEquals(Double.valueOf(1.72), item.getItemLocalPromotionPrice());
        assertEquals(Integer.valueOf(1), item.getPurchaseLimit());
        assertEquals(1, item.getModelList().size());
        GetDiscountResult.DiscountModelEntry model = item.getModelList().get(0);
        assertEquals(Long.valueOf(1755762L), model.getModelId());
        assertEquals("hahahahah", model.getModelName());
        assertEquals(Integer.valueOf(2), model.getModelNormalStock());
        assertEquals(Integer.valueOf(10), model.getModelPromotionStock());
        assertEquals(Double.valueOf(1.9), model.getModelOriginalPrice());
        assertEquals(Double.valueOf(1.86), model.getModelPromotionPrice());
        assertEquals(Double.valueOf(2.2), model.getModelInflatedPriceOfOriginalPrice());
        assertEquals(Double.valueOf(2.1), model.getModelInflatedPriceOfPromotionPrice());
        assertEquals(Double.valueOf(1.71), model.getModelLocalPrice());
        assertEquals(Double.valueOf(1.67), model.getModelLocalPromotionPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1000029882", q.get("discount_id"));
        assertEquals("1", q.get("page_no"));
        assertEquals("50", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getDiscountListEndToEnd() {
        GetDiscountListRequest req = GetDiscountListRequest.builder()
                .discountStatus("ongoing")
                .pageNo(1)
                .pageSize(100)
                .updateTimeFrom(1643860467L)
                .updateTimeTo(1646020467L)
                .build();
        ShopeeApiResponse<GetDiscountListResult> resp =
                api().getDiscountList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetDiscountListResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(3, data.getDiscountList().size());
        GetDiscountListResult.DiscountListItemEntry first =
                data.getDiscountList().get(0);
        assertEquals("ongoing", first.getStatus());
        assertEquals("testqwert001", first.getDiscountName());
        assertEquals(Long.valueOf(1000021581L), first.getDiscountId());
        assertEquals(Long.valueOf(1644910200L), first.getStartTime());
        assertEquals(Long.valueOf(1645864200L), first.getEndTime());
        assertEquals(Integer.valueOf(0), first.getSource());
        assertEquals(Long.valueOf(1000021583L), data.getDiscountList().get(2).getDiscountId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("ongoing", q.get("discount_status"));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
        assertEquals("1643860467", q.get("update_time_from"));
        assertEquals("1646020467", q.get("update_time_to"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void updateDiscountEndToEnd() {
        UpdateDiscountRequest req = UpdateDiscountRequest.builder()
                .discountId(661460179119131L)
                .discountName("The discount 111")
                .startTime(1656403800L)
                .endTime(1656494739L)
                .build();
        ShopeeApiResponse<DiscountModifyResult> resp =
                api().updateDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DiscountModifyResult data = resp.requireData();
        assertEquals(Long.valueOf(661460179119131L), data.getDiscountId());
        assertEquals(Long.valueOf(1656408546L), data.getModifyTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/update_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":661460179119131"), c.body);
        assertTrue(c.body.contains("\"discount_name\":\"The discount 111\""), c.body);
        assertTrue(c.body.contains("\"start_time\":1656403800"), c.body);
        assertTrue(c.body.contains("\"end_time\":1656494739"), c.body);
    }

    @Test
    void updateDiscountItemEndToEnd() {
        UpdateDiscountItemRequest.ModelEntry model =
                new UpdateDiscountItemRequest.ModelEntry();
        model.setModelId(1776782L);
        model.setModelPromotionPrice(96.0);

        UpdateDiscountItemRequest.ItemEntry item = new UpdateDiscountItemRequest.ItemEntry();
        item.setItemId(1776783L);
        item.setItemPromotionPrice(96.0);
        item.setModelList(Collections.singletonList(model));
        item.setPurchaseLimit(1);

        UpdateDiscountItemRequest req = UpdateDiscountItemRequest.builder()
                .discountId(1000029745L)
                .itemList(Collections.singletonList(item))
                .build();
        ShopeeApiResponse<UpdateDiscountItemResult> resp =
                api().updateDiscountItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateDiscountItemResult data = resp.requireData();
        assertEquals(Long.valueOf(1000029745L), data.getDiscountId());
        assertEquals(Integer.valueOf(1), data.getCount());
        assertEquals(1, data.getErrorList().size());
        assertEquals(Long.valueOf(1776783L), data.getErrorList().get(0).getItemId());
        assertEquals(Long.valueOf(1776782L), data.getErrorList().get(0).getModelId());
        assertEquals("time error", data.getErrorList().get(0).getFailMessage());
        assertEquals("discount.error_time", data.getErrorList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/update_discount_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":1000029745"), c.body);
        assertTrue(c.body.contains("\"item_id\":1776783"), c.body);
        assertTrue(c.body.contains("\"item_promotion_price\":96.0"), c.body);
        assertTrue(c.body.contains("\"model_id\":1776782"), c.body);
        assertTrue(c.body.contains("\"model_promotion_price\":96.0"), c.body);
    }

    @Test
    void endDiscountEndToEnd() {
        EndDiscountRequest req =
                EndDiscountRequest.builder().discountId(66512366666549900L).build();
        ShopeeApiResponse<DiscountModifyResult> resp =
                api().endDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DiscountModifyResult data = resp.requireData();
        assertEquals(Long.valueOf(66512366666549900L), data.getDiscountId());
        assertEquals(Long.valueOf(1656408546L), data.getModifyTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/end_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"discount_id\":66512366666549900"), c.body);
    }

    @Test
    void getSipDiscountsEndToEnd() {
        GetSipDiscountsRequest req = GetSipDiscountsRequest.builder().region("SG").build();
        ShopeeApiResponse<GetSipDiscountsResult> resp =
                api().getSipDiscounts(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetSipDiscountsResult data = resp.requireData();
        assertEquals(4, data.getDiscountList().size());
        SipDiscountEntry first = data.getDiscountList().get(0);
        assertEquals("SG", first.getRegion());
        assertEquals("ongoing", first.getStatus());
        assertEquals(Integer.valueOf(10), first.getSipDiscountRate());
        assertEquals(Long.valueOf(1741235212L), first.getStartTime());
        assertEquals(Long.valueOf(1756787212L), first.getEndTime());
        assertEquals(Long.valueOf(1741233412L), first.getCreateTime());
        assertEquals(Long.valueOf(1741233412L), first.getUpdateTime());
        assertEquals(Integer.valueOf(30), data.getDiscountList().get(1).getSipDiscountRate());
        assertEquals("upcoming", data.getDiscountList().get(1).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("SG", q.get("region"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setSipDiscountEndToEnd() {
        SetSipDiscountRequest req = SetSipDiscountRequest.builder()
                .region("TH")
                .sipDiscountRate(15)
                .build();
        ShopeeApiResponse<SipDiscountEntry> resp =
                api().setSipDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SipDiscountEntry data = resp.requireData();
        assertEquals("TH", data.getRegion());
        assertEquals("upcoming", data.getStatus());
        assertEquals(Integer.valueOf(15), data.getSipDiscountRate());
        assertEquals(Long.valueOf(1741688426L), data.getStartTime());
        assertEquals(Long.valueOf(1757240426L), data.getEndTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/set_sip_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"region\":\"TH\""), c.body);
        assertTrue(c.body.contains("\"sip_discount_rate\":15"), c.body);
    }

    @Test
    void deleteSipDiscountEndToEnd() {
        DeleteSipDiscountRequest req = DeleteSipDiscountRequest.builder().region("TW").build();
        ShopeeApiResponse<DeleteSipDiscountResult> resp =
                api().deleteSipDiscount(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("TW", resp.requireData().getRegion());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/discount/delete_sip_discount", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"region\":\"TW\""), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void addDiscountRejectsEndBeforeStart() {
        assertThrows(IllegalArgumentException.class, () ->
                AddDiscountRequest.builder()
                        .discountName("test-create")
                        .startTime(1625382613L)
                        .endTime(1624864213L)
                        .build());
    }

    @Test
    void addDiscountItemRejectsMissingItemPrice() {
        AddDiscountItemRequest.ItemEntry item = new AddDiscountItemRequest.ItemEntry();
        item.setItemId(1776783L);
        item.setPurchaseLimit(0);
        assertThrows(IllegalArgumentException.class, () ->
                AddDiscountItemRequest.builder()
                        .discountId(665123666665499L)
                        .itemList(Collections.singletonList(item))
                        .build());
    }

    @Test
    void getDiscountListRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                GetDiscountListRequest.builder()
                        .discountStatus("bogus")
                        .pageNo(1)
                        .pageSize(100)
                        .updateTimeFrom(1643860467L)
                        .updateTimeTo(1646020467L)
                        .build());
    }

    @Test
    void updateDiscountItemRejectsOversizedItemList() {
        List<UpdateDiscountItemRequest.ItemEntry> tooMany =
                new ArrayList<UpdateDiscountItemRequest.ItemEntry>();
        for (int i = 0; i < UpdateDiscountItemRequest.MAX_ITEM_COUNT + 1; i++) {
            UpdateDiscountItemRequest.ItemEntry item =
                    new UpdateDiscountItemRequest.ItemEntry();
            item.setItemId(1000L + i);
            item.setItemPromotionPrice(9.0);
            item.setPurchaseLimit(1);
            tooMany.add(item);
        }
        assertThrows(IllegalArgumentException.class, () ->
                UpdateDiscountItemRequest.builder()
                        .discountId(1000029745L)
                        .itemList(tooMany)
                        .build());
    }

    @Test
    void setSipDiscountRejectsInvalidRate() {
        assertThrows(IllegalArgumentException.class, () ->
                SetSipDiscountRequest.builder().region("TH").sipDiscountRate(0).build());
    }
}