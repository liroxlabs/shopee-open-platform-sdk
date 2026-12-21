package io.github.liroxlabs.shopee.api.sbs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.sbs.model.request.GetCurrentInventoryRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetExpiryReportRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetFulfillmentMappingInventoryListRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetStockAgingRequest;
import io.github.liroxlabs.shopee.api.sbs.model.request.GetStockMovementRequest;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetBoundWhsInfoResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetCurrentInventoryResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetExpiryReportResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetFulfillmentMappingInventoryListResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetStockAgingResult;
import io.github.liroxlabs.shopee.api.sbs.model.response.GetStockMovementResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the SBS (v2.sbs.*) module against a local
 * {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link SbsFixtures}.
 */
class ShopeeSbsApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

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
        cannedBodies.put("/api/v2/sbs/get_bound_whs_info",
                SbsFixtures.GET_BOUND_WHS_INFO_OK);
        cannedBodies.put("/api/v2/sbs/get_current_inventory",
                SbsFixtures.GET_CURRENT_INVENTORY_OK);
        cannedBodies.put("/api/v2/sbs/get_expiry_report",
                SbsFixtures.GET_EXPIRY_REPORT_OK);
        cannedBodies.put("/api/v2/sbs/get_fulfillment_mapping_inventory_list",
                SbsFixtures.GET_FULFILLMENT_MAPPING_INVENTORY_LIST_OK);
        cannedBodies.put("/api/v2/sbs/get_stock_aging", SbsFixtures.GET_STOCK_AGING_OK);
        cannedBodies.put("/api/v2/sbs/get_stock_movement", SbsFixtures.GET_STOCK_MOVEMENT_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(Charset.forName("UTF-8"));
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

    private ShopeeSbsApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeSbsApi(client);
    }

    private ShopeeSbsApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("main", host, SHOP_ID, SHOP_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeSbsApi(client);
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), decode(pair.substring(i + 1)));
            }
        }
        return m;
    }

    private static String decode(String value) {
        try {
            return URLDecoder.decode(value, "UTF-8");
        } catch (IOException e) {
            throw new IllegalStateException("UTF-8 must be supported", e);
        }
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
    // e2e
    // ------------------------------------------------------------------

    @Test
    void getBoundWhsInfoEndToEnd() {
        ShopeeApiResponse<GetBoundWhsInfoResult> resp =
                api().getBoundWhsInfo(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBoundWhsInfoResult data = resp.requireData();
        assertEquals(1, data.getList().size());
        GetBoundWhsInfoResult.ShopWhsEntry shop = data.getList().get(0);
        assertEquals(Long.valueOf(123L), shop.getShopId());
        GetBoundWhsInfoResult.BoundWhsEntry whs = shop.getBoundWhs().get(0);
        assertEquals("SG", whs.getWhsRegion());
        assertEquals("SGL,SGC", whs.getWhsIds());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_bound_whs_info", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getCurrentInventoryEndToEnd() {
        GetCurrentInventoryRequest req = GetCurrentInventoryRequest.builder()
                .whsRegion("CN")
                .pageNo(1)
                .pageSize(10)
                .searchType(2)
                .keyword("900625438")
                .build();
        ShopeeApiResponse<GetCurrentInventoryResult> resp =
                api().getCurrentInventory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCurrentInventoryResult data = resp.requireData();
        assertNotNull(data.getCursor());
        GetCurrentInventoryResult.ItemEntry item = data.getItemList().get(0);
        assertEquals("900625438", item.getItemId());
        GetCurrentInventoryResult.SkuEntry sku = item.getSkuList().get(0);
        assertEquals("900625438_10010402373", sku.getMtskuId());
        assertEquals(Integer.valueOf(1), sku.getFulfillMappingMode());
        assertEquals("Yellow,Middle", sku.getModelName());
        GetCurrentInventoryResult.WhsEntry whs = sku.getWhsList().get(0);
        assertEquals("CNN", whs.getWhsId());
        assertEquals(Integer.valueOf(-1), whs.getStockLevel());
        assertEquals(Long.valueOf(47L), whs.getSellableQty());
        assertEquals(Long.valueOf(3L), whs.getReservedQty());
        assertEquals(Double.valueOf(0.1D), whs.getCoverageDays());
        assertEquals(Double.valueOf(0.2D), whs.getSellingSpeed());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_current_inventory", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("CN", q.get("whs_region"));
        assertEquals("900625438", q.get("keyword"));
        assertEquals(10, q.size());
    }

    @Test
    void getExpiryReportEndToEnd() {
        GetExpiryReportRequest req = GetExpiryReportRequest.builder()
                .whsRegion("CN")
                .pageNo(1)
                .pageSize(10)
                .expiryStatus("2,4")
                .build();
        ShopeeApiResponse<GetExpiryReportResult> resp =
                api().getExpiryReport(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetExpiryReportResult data = resp.requireData();
        GetExpiryReportResult.ItemEntry item = data.getItemList().get(0);
        assertEquals("900625438", item.getItemId());
        GetExpiryReportResult.SkuEntry sku = item.getSkuList().get(0);
        assertEquals("Yellow,Middle", sku.getVariation());
        GetExpiryReportResult.WhsEntry whs = sku.getWhsList().get(0);
        assertEquals(Long.valueOf(10L), whs.getNormalQty());
        assertEquals(Long.valueOf(10L), whs.getTotalQty());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_expiry_report", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2,4", q.get("expiry_status"));
        assertEquals(9, q.size());
    }

    @Test
    void getFulfillmentMappingInventoryListEndToEnd() {
        GetFulfillmentMappingInventoryListRequest req =
                GetFulfillmentMappingInventoryListRequest.builder()
                        .mtskuIds(Arrays.asList("58165469687_282851615193",
                                "58165469687_282851615192"))
                        .pageSize(2L)
                        .build();
        ShopeeApiResponse<GetFulfillmentMappingInventoryListResult> resp =
                api().getFulfillmentMappingInventoryList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetFulfillmentMappingInventoryListResult data = resp.requireData();
        assertEquals(Long.valueOf(2L), data.getTotal());
        assertEquals("", data.getNextCursor());
        GetFulfillmentMappingInventoryListResult.MappingEntry entry =
                data.getList().get(0);
        assertEquals("58165469687_282851615192", entry.getBundleMtskuId());
        assertEquals(Long.valueOf(3L), entry.getMappingType());
        assertEquals("MYS", entry.getWhsId());
        assertEquals(2, entry.getStockContext().getParentMtskuList().size());
        assertEquals("26050058034_240828857424",
                entry.getStockContext().getParentMtskuList().get(0).getParentMtskuId());
        assertTrue(entry.getMappingFormula().startsWith("[1 * 26050058034_240828857424"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_fulfillment_mapping_inventory_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("58165469687_282851615193,58165469687_282851615192",
                q.get("mtsku_ids"));
        assertEquals("2", q.get("page_size"));
        assertEquals(7, q.size());
    }

    @Test
    void getStockAgingEndToEnd() {
        GetStockAgingRequest req = GetStockAgingRequest.builder()
                .whsRegion("CN")
                .pageNo(1)
                .pageSize(10)
                .agingStorageTag(0)
                .build();
        ShopeeApiResponse<GetStockAgingResult> resp =
                api().getStockAging(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetStockAgingResult data = resp.requireData();
        GetStockAgingResult.ItemEntry item = data.getItemList().get(0);
        assertEquals("900626943", item.getItemId());
        GetStockAgingResult.SkuEntry sku = item.getSkuList().get(0);
        assertEquals("900626943_15359982", sku.getMtskuId());
        assertEquals("Orange,Large", sku.getModelName());
        assertEquals("1231", sku.getBarcode());
        GetStockAgingResult.WhsEntry whs = sku.getWhsList().get(0);
        assertEquals("CNN", whs.getWhsId());
        assertEquals(Long.valueOf(0L), whs.getQtyOfStockAgeOne());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_stock_aging", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("aging_storage_tag"));
        assertEquals(9, q.size());
    }

    @Test
    void getStockMovementEndToEnd() {
        GetStockMovementRequest req = GetStockMovementRequest.builder()
                .whsRegion("CN")
                .startTime("2026-02-01")
                .endTime("2026-02-28")
                .pageNo(1)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetStockMovementResult> resp =
                api().getStockMovement(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetStockMovementResult data = resp.requireData();
        assertEquals(Integer.valueOf(1), data.getTotal());
        assertEquals("2026-02-01", data.getStartTime());
        assertEquals("2026-02-28", data.getEndTime());
        assertEquals("2026-02-28", data.getQueryEndTime());
        GetStockMovementResult.ItemEntry item = data.getItemList().get(0);
        assertEquals("900626850", item.getWarehouseItemId());
        assertEquals(3, item.getSkuList().size());
        GetStockMovementResult.SkuEntry sku = item.getSkuList().get(0);
        assertEquals("900626850_10010403234", sku.getMtskuId());
        assertEquals("White,Small", sku.getVariation());
        assertEquals("900626817_10010403253",
                sku.getShopSkuList().get(0).getShopSkuId());
        GetStockMovementResult.WhsEntry whs = sku.getWhsList().get(0);
        assertEquals(Long.valueOf(11L), whs.getStartOnHandTotal());
        assertEquals(Long.valueOf(11L), whs.getEndOnHandTotal());
        assertEquals(Long.valueOf(11L), sku.getStartQty().getStartReserved());
        assertEquals(Long.valueOf(0L), sku.getInboundQty().getInboundTotal());
        assertEquals(Long.valueOf(0L), sku.getOutboundQty().getOutboundSold());
        assertEquals(Long.valueOf(0L), sku.getAdjustQty().getAdjustLostFound());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/sbs/get_stock_movement", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2026-02-01", q.get("start_time"));
        assertEquals("2026-02-28", q.get("end_time"));
        assertEquals(10, q.size());
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void shopIdOverloadResolvesFromRegistry() {
        GetBoundWhsInfoResult data =
                registryApi().getBoundWhsInfo(SHOP_ID).requireData();

        assertEquals(1, data.getList().size());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        GetBoundWhsInfoResult data =
                registryApi().getBoundWhsInfo("main").requireData();

        assertEquals(1, data.getList().size());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getBoundWhsInfo("ghost"));
        assertTrue(e.getMessage().contains("ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void whsRegionValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetCurrentInventoryRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCurrentInventoryRequest.builder()
                        .whsRegion("XX")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetExpiryReportRequest.builder()
                        .whsRegion("xx")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetStockAgingRequest.builder()
                        .whsRegion(null)
                        .build());
        assertNotNull(GetStockAgingRequest.builder()
                .whsRegion("SG")
                .build().toQueryParams());
    }

    @Test
    void paginationValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetCurrentInventoryRequest.builder()
                        .whsRegion("CN")
                        .pageNo(0)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCurrentInventoryRequest.builder()
                        .whsRegion("CN")
                        .pageSize(101)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetFulfillmentMappingInventoryListRequest.builder()
                        .pageSize(0L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetFulfillmentMappingInventoryListRequest.builder()
                        .pageSize(101L)
                        .build());
    }

    @Test
    void stockMovementDateRangeValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetStockMovementRequest.builder()
                        .whsRegion("CN")
                        .startTime("2026/02/01")
                        .endTime("2026-02-28")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetStockMovementRequest.builder()
                        .whsRegion("CN")
                        .startTime("2026-02-28")
                        .endTime("2026-02-01")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetStockMovementRequest.builder()
                        .whsRegion("CN")
                        .startTime("2026-01-01")
                        .endTime("2026-04-30")
                        .build());
        assertNotNull(GetStockMovementRequest.builder()
                .whsRegion("CN")
                .startTime("2026-01-01")
                .endTime("2026-01-01")
                .build().toQueryParams());
    }

    @Test
    void fulfillmentMappingMtskuIdsValidated() {
        List<String> tooMany = new ArrayList<String>();
        for (int i = 0; i < 101; i++) {
            tooMany.add(String.valueOf(i));
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetFulfillmentMappingInventoryListRequest.builder()
                        .mtskuIds(tooMany)
                        .build());
        Map<String, String> none = GetFulfillmentMappingInventoryListRequest.builder()
                .build().toQueryParams();
        assertEquals(0, none.size());
    }
}