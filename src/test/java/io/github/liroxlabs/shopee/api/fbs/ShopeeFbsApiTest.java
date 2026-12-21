package io.github.liroxlabs.shopee.api.fbs;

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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.fbs.model.request.QueryBrShopInvoiceErrorRequest;
import io.github.liroxlabs.shopee.api.fbs.model.request.QueryBrSkuBlockStatusRequest;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopBlockStatusResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopEnrollmentStatusResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrShopInvoiceErrorResult;
import io.github.liroxlabs.shopee.api.fbs.model.response.QueryBrSkuBlockStatusResult;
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
 * End-to-end tests of the FBS (v2.fbs.query_br_*, BR only) module against
 * a local {@link HttpServer}. Fixtures are synthetic envelopes matching
 * the documented response shapes (the docs carry no samples).
 */
class ShopeeFbsApiTest {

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
        cannedBodies.put("/api/v2/fbs/query_br_shop_enrollment_status",
                FbsFixtures.QUERY_BR_SHOP_ENROLLMENT_STATUS_OK);
        cannedBodies.put("/api/v2/fbs/query_br_shop_invoice_error",
                FbsFixtures.QUERY_BR_SHOP_INVOICE_ERROR_OK);
        cannedBodies.put("/api/v2/fbs/query_br_shop_block_status",
                FbsFixtures.QUERY_BR_SHOP_BLOCK_STATUS_OK);
        cannedBodies.put("/api/v2/fbs/query_br_sku_block_status",
                FbsFixtures.QUERY_BR_SKU_BLOCK_STATUS_OK);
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

    private ShopeeFbsApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeFbsApi(client);
    }

    private ShopeeFbsApi registryApi() {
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
        return new ShopeeFbsApi(client);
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
    void queryBrShopEnrollmentStatusEndToEnd() {
        ShopeeApiResponse<QueryBrShopEnrollmentStatusResult> resp =
                api().queryBrShopEnrollmentStatus(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryBrShopEnrollmentStatusResult data = resp.requireData();
        assertEquals(Long.valueOf(SHOP_ID), data.getShopId());
        assertEquals(QueryBrShopEnrollmentStatusResult.STATUS_ENROLLED,
                data.getEnrollmentStatus());
        assertEquals(Long.valueOf(1621844677L), data.getEnableEnrollmentTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/fbs/query_br_shop_enrollment_status", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void queryBrShopInvoiceErrorEndToEnd() {
        QueryBrShopInvoiceErrorRequest req = QueryBrShopInvoiceErrorRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .build();
        ShopeeApiResponse<QueryBrShopInvoiceErrorResult> resp =
                api().queryBrShopInvoiceError(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryBrShopInvoiceErrorResult data = resp.requireData();
        assertEquals(Long.valueOf(1L), data.getTotal());
        QueryBrShopInvoiceErrorResult.InvoiceErrorEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(SHOP_ID), entry.getShopId());
        assertEquals(Integer.valueOf(1), entry.getBizRequestType());
        assertEquals("FBS123456", entry.getBizRequestId());
        assertEquals("sku tax info error", entry.getFailReason());
        assertEquals(Integer.valueOf(1), entry.getFailType());
        assertEquals(Long.valueOf(1622449477L), entry.getInvoiceDeadlineTime());
        assertEquals("INV001", entry.getInvoiceId());
        QueryBrShopInvoiceErrorResult.ShopSkuEntry sku = entry.getShopSkuList().get(0);
        assertEquals(Long.valueOf(123L), sku.getShopItemId());
        assertEquals(Long.valueOf(234L), sku.getShopModelId());
        assertEquals("Item A", sku.getShopItemName());
        assertEquals("Model A", sku.getShopModelName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/fbs/query_br_shop_invoice_error", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
        assertEquals(7, q.size());
    }

    @Test
    void queryBrShopBlockStatusEndToEnd() {
        ShopeeApiResponse<QueryBrShopBlockStatusResult> resp =
                api().queryBrShopBlockStatus(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryBrShopBlockStatusResult data = resp.requireData();
        assertEquals(Long.valueOf(SHOP_ID), data.getShopId());
        assertEquals(Boolean.FALSE, data.getIsBlock());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/fbs/query_br_shop_block_status", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void queryBrSkuBlockStatusEndToEnd() {
        QueryBrSkuBlockStatusRequest req = QueryBrSkuBlockStatusRequest.builder()
                .shopSkuId("123_234")
                .build();
        ShopeeApiResponse<QueryBrSkuBlockStatusResult> resp =
                api().queryBrSkuBlockStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryBrSkuBlockStatusResult data = resp.requireData();
        assertEquals("123_234", data.getShopSkuId());
        assertEquals(Boolean.TRUE, data.getIsBlock());
        assertEquals(Long.valueOf(123L), data.getShopItemId());
        assertEquals(Long.valueOf(234L), data.getShopModelId());
        assertEquals("Item A", data.getShopItemName());
        assertEquals("Model A", data.getShopModelName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/fbs/query_br_sku_block_status", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("123_234", q.get("shop_sku_id"));
        assertEquals(6, q.size());
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void shopIdOverloadResolvesFromRegistry() {
        QueryBrShopBlockStatusResult data =
                registryApi().queryBrShopBlockStatus(SHOP_ID).requireData();

        assertEquals(Boolean.FALSE, data.getIsBlock());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        QueryBrShopBlockStatusResult data =
                registryApi().queryBrShopBlockStatus("main").requireData();

        assertEquals(Boolean.FALSE, data.getIsBlock());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().queryBrShopBlockStatus("ghost"));
        assertTrue(e.getMessage().contains("ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void invoiceErrorPaginationValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> QueryBrShopInvoiceErrorRequest.builder()
                        .pageNo(0)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> QueryBrShopInvoiceErrorRequest.builder()
                        .pageSize(101)
                        .build());
        Map<String, String> none = QueryBrShopInvoiceErrorRequest.builder()
                .build().toQueryParams();
        assertEquals(0, none.size());
        Map<String, String> some = QueryBrShopInvoiceErrorRequest.builder()
                .pageNo(1)
                .pageSize(100)
                .build().toQueryParams();
        assertEquals(2, some.size());
    }

    @Test
    void skuBlockRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> QueryBrSkuBlockStatusRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> QueryBrSkuBlockStatusRequest.builder()
                        .shopSkuId("")
                        .build());
        assertNotNull(QueryBrSkuBlockStatusRequest.builder()
                .shopSkuId("123_234")
                .build().toQueryParams());
    }
}