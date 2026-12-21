package io.github.liroxlabs.shopee.api.shopflashsale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

import io.github.liroxlabs.shopee.api.shopflashsale.model.request.AddShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.CreateShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.DeleteShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.DeleteShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleListRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.GetTimeSlotIdRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.UpdateShopFlashSaleItemsRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.request.UpdateShopFlashSaleRequest;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.FlashSaleFailedItemsResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.FlashSaleStatusResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetItemCriteriaResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleItemsResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleListResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.GetShopFlashSaleResult;
import io.github.liroxlabs.shopee.api.shopflashsale.model.response.TimeSlotEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the shop flash sale module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples
 * (the criteria fixture is built from the response tree because the doc
 * carries no sample).
 */
class ShopeeShopFlashSaleApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String GET_TIME_SLOT_ID_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"714ef30d3afbbc83c14386b6e9644341\","
                    + "\"response\":["
                    + "{\"end_time\":1723654799,\"start_time\":1723651200,"
                    + "\"timeslot_id\":236767490043904},"
                    + "{\"end_time\":1723741199,\"start_time\":1723737600,"
                    + "\"timeslot_id\":238023522603008},"
                    + "{\"end_time\":1723784399,\"start_time\":1723780800,"
                    + "\"timeslot_id\":238528592310272},"
                    + "{\"end_time\":1723823999,\"start_time\":1723820400,"
                    + "\"timeslot_id\":238024130777088},"
                    + "{\"end_time\":1723913999,\"start_time\":1723910400,"
                    + "\"timeslot_id\":238580874309632}]}";

    private static final String CREATE_SHOP_FLASH_SALE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"c3bc89a8034304e76215d1493ff6c441\","
                    + "\"response\":{\"flash_sale_id\":802078102721101,\"status\":1,"
                    + "\"timeslot_id\":236767490043904}}";

    private static final String GET_ITEM_CRITERIA_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"c4d0a9f1023345678901234567890abc\","
                    + "\"response\":{\"criteria\":[{\"criteria_id\":1,"
                    + "\"min_product_rating\":4.5,\"min_likes\":10,"
                    + "\"must_not_pre_order\":true,\"min_order_total\":30,"
                    + "\"max_days_to_ship\":2,\"min_repetition_day\":30,"
                    + "\"min_promo_stock\":5,\"max_promo_stock\":100,"
                    + "\"min_discount\":10,\"max_discount\":90,"
                    + "\"min_discount_price\":0,\"max_discount_price\":1000000,"
                    + "\"need_lowest_price\":true}],"
                    + "\"pair_ids\":[{\"criteria_id\":1,\"category_list\":["
                    + "{\"category_id\":0,\"name\":\"All\",\"parent_id\":0}]}],"
                    + "\"overlap_block_category_ids\":[123,456]}}";

    private static final String ADD_SHOP_FLASH_SALE_ITEMS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"ac629787de7ed827a9f81f736ee15641\","
                    + "\"response\":{\"failed_items\":["
                    + "{\"err_code\":1400101726,"
                    + "\"err_msg\":\"This item cannot be added as there is insufficient stock.\","
                    + "\"item_id\":3744623870,\"model_id\":5414485720},"
                    + "{\"err_code\":1400101737,\"err_msg\":\"item-model invalid\","
                    + "\"item_id\":3744623870,\"model_id\":23456}]}}";

    private static final String GET_SHOP_FLASH_SALE_LIST_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"ea1b97881ec32a4917c31ef67e334841\","
                    + "\"response\":{\"flash_sale_list\":["
                    + "{\"click_count\":0,\"enabled_item_count\":0,"
                    + "\"end_time\":1725040799,\"flash_sale_id\":802063533822541,"
                    + "\"item_count\":0,\"remindme_count\":0,"
                    + "\"start_time\":1725033600,\"status\":3,"
                    + "\"timeslot_id\":237859372232704,\"type\":1},"
                    + "{\"click_count\":0,\"enabled_item_count\":0,"
                    + "\"end_time\":1725040799,\"flash_sale_id\":802063460422221,"
                    + "\"item_count\":0,\"remindme_count\":0,"
                    + "\"start_time\":1725033600,\"status\":1,"
                    + "\"timeslot_id\":237859372232704,\"type\":1},"
                    + "{\"click_count\":0,\"enabled_item_count\":2,"
                    + "\"end_time\":1723859999,\"flash_sale_id\":802024002515533,"
                    + "\"item_count\":3,\"remindme_count\":0,"
                    + "\"start_time\":1723856400,\"status\":2,"
                    + "\"timeslot_id\":218099200790528,\"type\":1}],"
                    + "\"total_count\":107}}";

    private static final String GET_SHOP_FLASH_SALE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"4f0c979980b49d02f352fdc81dace741\","
                    + "\"response\":{\"enabled_item_count\":0,\"end_time\":1725040799,"
                    + "\"flash_sale_id\":802063533822541,\"item_count\":0,"
                    + "\"start_time\":1725033600,\"status\":3,"
                    + "\"timeslot_id\":237859372232704,\"type\":1}}";

    private static final String GET_SHOP_FLASH_SALE_ITEMS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"688cd3b6725f12caadbe1e8e804c5041\","
                    + "\"response\":{\"item_info\":["
                    + "{\"image\":\"08b3fc410c8eaa7e3f52b06b486a8658\","
                    + "\"item_id\":3744623870,"
                    + "\"item_name\":\"platform sale product - 1723605523\",\"status\":1},"
                    + "{\"image\":\"sg-11134201-7rbk0-lz7jo094tt1ubf\","
                    + "\"item_id\":3744624265,\"item_name\":\"2 Var diff price\","
                    + "\"status\":1}],"
                    + "\"models\":["
                    + "{\"campaign_stock\":2,\"input_promotion_price\":69.3,"
                    + "\"item_id\":3744623870,\"model_id\":5414485721,"
                    + "\"model_name\":\"Yellow\",\"original_price\":77,"
                    + "\"promotion_price_with_tax\":75.54,\"purchase_limit\":0,"
                    + "\"reject_reason\":\"\",\"status\":1,\"stock\":909},"
                    + "{\"campaign_stock\":1234,\"input_promotion_price\":1803.6,"
                    + "\"item_id\":3744624265,\"model_id\":438069048,"
                    + "\"model_name\":\"tesr,33\",\"original_price\":2004,"
                    + "\"promotion_price_with_tax\":1965.92,\"purchase_limit\":0,"
                    + "\"reject_reason\":\"\",\"status\":1,\"stock\":0}],"
                    + "\"total_count\":2}}";

    private static final String UPDATE_SHOP_FLASH_SALE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"f9faf3080ea7ce95014f3aaab700e141\","
                    + "\"response\":{\"flash_sale_id\":802053471670861,\"status\":2,"
                    + "\"timeslot_id\":236758518403072}}";

    private static final String UPDATE_SHOP_FLASH_SALE_ITEMS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"00f747c0ed91a2504a4e4d96e70ecf41\","
                    + "\"response\":{\"failed_items\":["
                    + "{\"err_code\":1400101718,"
                    + "\"err_msg\":\"This item cannot be added as it does not meet the criteria required. Please check the Product Criteria.\","
                    + "\"item_id\":3744624265,\"model_id\":438069051,"
                    + "\"unqualified_conditions\":[{\"unqualified_code\":10009,"
                    + "\"unqualified_msg\":\"Not meet the Promotion Price criteria\"}]}]}}";

    private static final String DELETE_SHOP_FLASH_SALE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"60693a3da7b2c1ec1ffe4259af485941\","
                    + "\"response\":{\"flash_sale_id\":802053515727437,\"status\":0,"
                    + "\"timeslot_id\":236758518403072}}";

    private static final String DELETE_SHOP_FLASH_SALE_ITEMS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"7a4a04778a8a10b5a5a2111c6cc32541\","
                    + "\"response\":{}}";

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
        cannedBodies.put("/api/v2/shop_flash_sale/get_time_slot_id", GET_TIME_SLOT_ID_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/create_shop_flash_sale",
                CREATE_SHOP_FLASH_SALE_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/get_item_criteria", GET_ITEM_CRITERIA_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/add_shop_flash_sale_items",
                ADD_SHOP_FLASH_SALE_ITEMS_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/get_shop_flash_sale_list",
                GET_SHOP_FLASH_SALE_LIST_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/get_shop_flash_sale",
                GET_SHOP_FLASH_SALE_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/get_shop_flash_sale_items",
                GET_SHOP_FLASH_SALE_ITEMS_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/update_shop_flash_sale",
                UPDATE_SHOP_FLASH_SALE_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/update_shop_flash_sale_items",
                UPDATE_SHOP_FLASH_SALE_ITEMS_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/delete_shop_flash_sale",
                DELETE_SHOP_FLASH_SALE_OK);
        cannedBodies.put("/api/v2/shop_flash_sale/delete_shop_flash_sale_items",
                DELETE_SHOP_FLASH_SALE_ITEMS_OK);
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

    private ShopeeShopFlashSaleApi api() {
        return new ShopeeShopFlashSaleApi(newClient());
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
    void getTimeSlotIdEndToEnd() {
        GetTimeSlotIdRequest req = GetTimeSlotIdRequest.builder()
                .startTime(1721978628L)
                .endTime(1727335428L)
                .build();
        ShopeeApiResponse<List<TimeSlotEntry>> resp =
                api().getTimeSlotId(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<TimeSlotEntry> data = resp.requireData();
        assertEquals(5, data.size());
        TimeSlotEntry first = data.get(0);
        assertEquals(Long.valueOf(236767490043904L), first.getTimeslotId());
        assertEquals(Long.valueOf(1723651200L), first.getStartTime());
        assertEquals(Long.valueOf(1723654799L), first.getEndTime());
        assertEquals(Long.valueOf(238580874309632L), data.get(4).getTimeslotId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/shop_flash_sale/get_time_slot_id", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1721978628", q.get("start_time"));
        assertEquals("1727335428", q.get("end_time"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void createShopFlashSaleEndToEnd() {
        CreateShopFlashSaleRequest req =
                CreateShopFlashSaleRequest.builder().timeslotId(236767490043904L).build();
        ShopeeApiResponse<FlashSaleStatusResult> resp =
                api().createShopFlashSale(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        FlashSaleStatusResult data = resp.requireData();
        assertEquals(Long.valueOf(802078102721101L), data.getFlashSaleId());
        assertEquals(Long.valueOf(236767490043904L), data.getTimeslotId());
        assertEquals(Integer.valueOf(1), data.getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/create_shop_flash_sale", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"timeslot_id\":236767490043904"), c.body);
    }

    @Test
    void getItemCriteriaEndToEnd() {
        ShopeeApiResponse<GetItemCriteriaResult> resp =
                api().getItemCriteria(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemCriteriaResult data = resp.requireData();
        assertEquals(1, data.getCriteria().size());
        GetItemCriteriaResult.CriteriaEntry criteria = data.getCriteria().get(0);
        assertEquals(Long.valueOf(1L), criteria.getCriteriaId());
        assertEquals(Double.valueOf(4.5), criteria.getMinProductRating());
        assertEquals(Integer.valueOf(10), criteria.getMinLikes());
        assertEquals(Boolean.TRUE, criteria.getMustNotPreOrder());
        assertEquals(Integer.valueOf(30), criteria.getMinOrderTotal());
        assertEquals(Integer.valueOf(2), criteria.getMaxDaysToShip());
        assertEquals(Integer.valueOf(30), criteria.getMinRepetitionDay());
        assertEquals(Integer.valueOf(5), criteria.getMinPromoStock());
        assertEquals(Integer.valueOf(100), criteria.getMaxPromoStock());
        assertEquals(Long.valueOf(10L), criteria.getMinDiscount());
        assertEquals(Long.valueOf(90L), criteria.getMaxDiscount());
        assertEquals(Long.valueOf(1000000L), criteria.getMaxDiscountPrice());
        assertEquals(Boolean.TRUE, criteria.getNeedLowestPrice());
        assertEquals(1, data.getPairIds().size());
        assertEquals(1, data.getPairIds().get(0).getCategoryList().size());
        GetItemCriteriaResult.CategoryEntry cat =
                data.getPairIds().get(0).getCategoryList().get(0);
        assertEquals(Long.valueOf(0L), cat.getCategoryId());
        assertEquals("All", cat.getName());
        assertEquals(Arrays.asList(123L, 456L), data.getOverlapBlockCategoryIds());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/shop_flash_sale/get_item_criteria", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void addShopFlashSaleItemsEndToEnd() {
        AddShopFlashSaleItemsRequest.ItemsEntry item =
                new AddShopFlashSaleItemsRequest.ItemsEntry();
        item.setItemId(3744623870L);
        item.setPurchaseLimit(0);
        AddShopFlashSaleItemsRequest.ModelsEntry model =
                new AddShopFlashSaleItemsRequest.ModelsEntry();
        model.setModelId(5414485721L);
        model.setInputPromoPrice(69.3);
        model.setStock(10);
        item.setModels(Collections.singletonList(model));

        AddShopFlashSaleItemsRequest req = AddShopFlashSaleItemsRequest.builder()
                .flashSaleId(802078102721101L)
                .items(Collections.singletonList(item))
                .build();
        ShopeeApiResponse<FlashSaleFailedItemsResult> resp =
                api().addShopFlashSaleItems(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        FlashSaleFailedItemsResult data = resp.requireData();
        assertEquals(2, data.getFailedItems().size());
        assertEquals(Long.valueOf(3744623870L), data.getFailedItems().get(0).getItemId());
        assertEquals(Long.valueOf(5414485720L), data.getFailedItems().get(0).getModelId());
        assertEquals(Integer.valueOf(1400101726), data.getFailedItems().get(0).getErrCode());
        assertEquals("item-model invalid", data.getFailedItems().get(1).getErrMsg());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/add_shop_flash_sale_items", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"flash_sale_id\":802078102721101"), c.body);
        assertTrue(c.body.contains("\"item_id\":3744623870"), c.body);
        assertTrue(c.body.contains("\"model_id\":5414485721"), c.body);
        assertTrue(c.body.contains("\"input_promo_price\":69.3"), c.body);
        assertTrue(c.body.contains("\"stock\":10"), c.body);
    }

    @Test
    void getShopFlashSaleListEndToEnd() {
        GetShopFlashSaleListRequest req = GetShopFlashSaleListRequest.builder()
                .type(1)
                .startTime(1721978628L)
                .endTime(1727335428L)
                .offset(0L)
                .limit(10L)
                .build();
        ShopeeApiResponse<GetShopFlashSaleListResult> resp =
                api().getShopFlashSaleList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopFlashSaleListResult data = resp.requireData();
        assertEquals(Long.valueOf(107L), data.getTotalCount());
        assertEquals(3, data.getFlashSaleList().size());
        GetShopFlashSaleListResult.FlashSaleEntry first = data.getFlashSaleList().get(0);
        assertEquals(Long.valueOf(802063533822541L), first.getFlashSaleId());
        assertEquals(Long.valueOf(237859372232704L), first.getTimeslotId());
        assertEquals(Integer.valueOf(3), first.getStatus());
        assertEquals(Integer.valueOf(1), first.getType());
        assertEquals(Long.valueOf(1725033600L), first.getStartTime());
        assertEquals(Long.valueOf(1725040799L), first.getEndTime());
        assertEquals(Integer.valueOf(2), data.getFlashSaleList().get(2).getEnabledItemCount());
        assertEquals(Integer.valueOf(3), data.getFlashSaleList().get(2).getItemCount());
        assertEquals(Long.valueOf(0L), first.getRemindmeCount());
        assertEquals(Long.valueOf(0L), first.getClickCount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("type"));
        assertEquals("1721978628", q.get("start_time"));
        assertEquals("1727335428", q.get("end_time"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("limit"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getShopFlashSaleEndToEnd() {
        GetShopFlashSaleRequest req =
                GetShopFlashSaleRequest.builder().flashSaleId(802063533822541L).build();
        ShopeeApiResponse<GetShopFlashSaleResult> resp =
                api().getShopFlashSale(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopFlashSaleResult data = resp.requireData();
        assertEquals(Long.valueOf(802063533822541L), data.getFlashSaleId());
        assertEquals(Long.valueOf(237859372232704L), data.getTimeslotId());
        assertEquals(Integer.valueOf(3), data.getStatus());
        assertEquals(Integer.valueOf(0), data.getEnabledItemCount());
        assertEquals(Integer.valueOf(0), data.getItemCount());
        assertEquals(Integer.valueOf(1), data.getType());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("802063533822541", q.get("flash_sale_id"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getShopFlashSaleItemsEndToEnd() {
        GetShopFlashSaleItemsRequest req = GetShopFlashSaleItemsRequest.builder()
                .flashSaleId(802078102721101L)
                .offset(0L)
                .limit(10L)
                .build();
        ShopeeApiResponse<GetShopFlashSaleItemsResult> resp =
                api().getShopFlashSaleItems(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopFlashSaleItemsResult data = resp.requireData();
        assertEquals(Long.valueOf(2L), data.getTotalCount());
        assertEquals(2, data.getItemInfo().size());
        GetShopFlashSaleItemsResult.ItemInfoEntry item = data.getItemInfo().get(0);
        assertEquals(Long.valueOf(3744623870L), item.getItemId());
        assertEquals("platform sale product - 1723605523", item.getItemName());
        assertEquals("08b3fc410c8eaa7e3f52b06b486a8658", item.getImage());
        assertEquals(Integer.valueOf(1), item.getStatus());
        assertNull(item.getItemStatus());
        assertNull(item.getOriginalPrice());

        assertEquals(2, data.getModels().size());
        GetShopFlashSaleItemsResult.ModelEntry model = data.getModels().get(0);
        assertEquals(Long.valueOf(3744623870L), model.getItemId());
        assertEquals(Long.valueOf(5414485721L), model.getModelId());
        assertEquals("Yellow", model.getModelName());
        assertEquals(Integer.valueOf(1), model.getStatus());
        assertEquals(Double.valueOf(77.0), model.getOriginalPrice());
        assertEquals(Double.valueOf(69.3), model.getInputPromotionPrice());
        assertEquals(Double.valueOf(75.54), model.getPromotionPriceWithTax());
        assertEquals(Long.valueOf(0L), model.getPurchaseLimit());
        assertEquals(Long.valueOf(2L), model.getCampaignStock());
        assertEquals(Long.valueOf(909L), model.getStock());
        assertEquals("", model.getRejectReason());
        assertNull(model.getUnqualifiedConditions());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("802078102721101", q.get("flash_sale_id"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("limit"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void updateShopFlashSaleEndToEnd() {
        UpdateShopFlashSaleRequest req = UpdateShopFlashSaleRequest.builder()
                .flashSaleId(802053471670861L)
                .status(2)
                .build();
        ShopeeApiResponse<FlashSaleStatusResult> resp =
                api().updateShopFlashSale(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        FlashSaleStatusResult data = resp.requireData();
        assertEquals(Long.valueOf(802053471670861L), data.getFlashSaleId());
        assertEquals(Integer.valueOf(2), data.getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/update_shop_flash_sale", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"flash_sale_id\":802053471670861"), c.body);
        assertTrue(c.body.contains("\"status\":2"), c.body);
    }

    @Test
    void updateShopFlashSaleItemsEndToEnd() {
        UpdateShopFlashSaleItemsRequest.ModelsEntry model =
                new UpdateShopFlashSaleItemsRequest.ModelsEntry();
        model.setModelId(438069051L);
        model.setStatus(0);
        model.setInputPromoPrice(1802.7);
        model.setStock(1234);

        UpdateShopFlashSaleItemsRequest.ItemsEntry item =
                new UpdateShopFlashSaleItemsRequest.ItemsEntry();
        item.setItemId(3744624265L);
        item.setPurchaseLimit(0);
        item.setModels(Collections.singletonList(model));

        UpdateShopFlashSaleItemsRequest req = UpdateShopFlashSaleItemsRequest.builder()
                .flashSaleId(802078102721101L)
                .items(Collections.singletonList(item))
                .build();
        ShopeeApiResponse<FlashSaleFailedItemsResult> resp =
                api().updateShopFlashSaleItems(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        FlashSaleFailedItemsResult data = resp.requireData();
        assertEquals(1, data.getFailedItems().size());
        assertEquals(Long.valueOf(3744624265L), data.getFailedItems().get(0).getItemId());
        assertEquals(Integer.valueOf(1400101718), data.getFailedItems().get(0).getErrCode());
        assertEquals(1, data.getFailedItems().get(0).getUnqualifiedConditions().size());
        assertEquals(Integer.valueOf(10009),
                data.getFailedItems().get(0).getUnqualifiedConditions().get(0)
                        .getUnqualifiedCode());
        assertEquals("Not meet the Promotion Price criteria",
                data.getFailedItems().get(0).getUnqualifiedConditions().get(0)
                        .getUnqualifiedMsg());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/update_shop_flash_sale_items", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"flash_sale_id\":802078102721101"), c.body);
        assertTrue(c.body.contains("\"model_id\":438069051"), c.body);
        assertTrue(c.body.contains("\"status\":0"), c.body);
    }

    @Test
    void deleteShopFlashSaleEndToEnd() {
        DeleteShopFlashSaleRequest req =
                DeleteShopFlashSaleRequest.builder().flashSaleId(802053515727437L).build();
        ShopeeApiResponse<FlashSaleStatusResult> resp =
                api().deleteShopFlashSale(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        FlashSaleStatusResult data = resp.requireData();
        assertEquals(Long.valueOf(802053515727437L), data.getFlashSaleId());
        assertEquals(Integer.valueOf(0), data.getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/delete_shop_flash_sale", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"flash_sale_id\":802053515727437"), c.body);
    }

    @Test
    void deleteShopFlashSaleItemsEndToEnd() {
        DeleteShopFlashSaleItemsRequest req = DeleteShopFlashSaleItemsRequest.builder()
                .flashSaleId(802078102721101L)
                .itemIds(Arrays.asList(3744623870L, 3744624265L))
                .build();
        ShopeeApiResponse<FlashSaleFailedItemsResult> resp =
                api().deleteShopFlashSaleItems(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.requireData().getFailedItems());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop_flash_sale/delete_shop_flash_sale_items", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"flash_sale_id\":802078102721101"), c.body);
        assertTrue(c.body.contains("\"item_ids\":[3744623870,3744624265]"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void getTimeSlotIdRejectsEndBeforeStart() {
        assertThrows(IllegalArgumentException.class, () ->
                GetTimeSlotIdRequest.builder()
                        .startTime(1727335428L)
                        .endTime(1721978628L)
                        .build());
    }

    @Test
    void getShopFlashSaleListRejectsOversizedLimit() {
        assertThrows(IllegalArgumentException.class, () ->
                GetShopFlashSaleListRequest.builder()
                        .type(1)
                        .startTime(1721978628L)
                        .endTime(1727335428L)
                        .offset(0L)
                        .limit(101L)
                        .build());
    }

    @Test
    void addShopFlashSaleItemsRejectsMissingItemPrice() {
        AddShopFlashSaleItemsRequest.ItemsEntry item =
                new AddShopFlashSaleItemsRequest.ItemsEntry();
        item.setItemId(3744623870L);
        item.setPurchaseLimit(0);
        assertThrows(IllegalArgumentException.class, () ->
                AddShopFlashSaleItemsRequest.builder()
                        .flashSaleId(802078102721101L)
                        .items(Collections.singletonList(item))
                        .build());
    }

    @Test
    void updateShopFlashSaleRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateShopFlashSaleRequest.builder()
                        .flashSaleId(802053471670861L)
                        .status(3)
                        .build());
    }

    @Test
    void deleteShopFlashSaleItemsRejectsEmptyItemIds() {
        assertThrows(IllegalArgumentException.class, () ->
                DeleteShopFlashSaleItemsRequest.builder()
                        .flashSaleId(802078102721101L)
                        .itemIds(Collections.<Long>emptyList())
                        .build());
    }
}