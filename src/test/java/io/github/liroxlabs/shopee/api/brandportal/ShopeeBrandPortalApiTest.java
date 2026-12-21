package io.github.liroxlabs.shopee.api.brandportal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.brandportal.model.request.ContentEntry;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetClipVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetContentAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalSalesPerformanceDetailRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetSessionLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopSalesPerformanceDetailRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.RegionEntry;
import io.github.liroxlabs.shopee.api.brandportal.model.request.SessionEntry;
import io.github.liroxlabs.shopee.api.brandportal.model.request.ShopEntry;
import io.github.liroxlabs.shopee.api.brandportal.model.request.VideoEntry;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetClipVideoPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetContentAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalSalesPerformanceDetailResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalVideoPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetSessionLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopSalesPerformanceDetailResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopVideoPerformanceResult;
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
 * End-to-end tests of the BrandPortal (v2.principal.*) module against a
 * local {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link BrandPortalFixtures}.
 *
 * <p>These endpoints are <b>principal</b> scoped: the common parameters
 * carry a {@code principal_id} (70001) and the principal's access token.
 */
class ShopeeBrandPortalApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long PRINCIPAL_ID = 70001L;
    private static final String PRINCIPAL_TOKEN = "6a55746e6e61746f7075796276637464";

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
        cannedBodies.put("/api/v2/principal/get_shop_sales_performance_detail",
                BrandPortalFixtures.GET_SHOP_SALES_PERFORMANCE_DETAIL_OK);
        cannedBodies.put("/api/v2/principal/get_principal_sales_performance_detail",
                BrandPortalFixtures.GET_PRINCIPAL_SALES_PERFORMANCE_DETAIL_OK);
        cannedBodies.put("/api/v2/principal/get_shop_affiliate_performance",
                BrandPortalFixtures.GET_SHOP_AFFILIATE_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_principal_affiliate_performance",
                BrandPortalFixtures.GET_PRINCIPAL_AFFILIATE_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_content_affiliate_performance",
                BrandPortalFixtures.GET_CONTENT_AFFILIATE_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_shop_livestream_performance",
                BrandPortalFixtures.GET_SHOP_LIVESTREAM_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_principal_livestream_performance",
                BrandPortalFixtures.GET_PRINCIPAL_LIVESTREAM_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_session_livestream_performance",
                BrandPortalFixtures.GET_SESSION_LIVESTREAM_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_shop_video_performance",
                BrandPortalFixtures.GET_SHOP_VIDEO_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_principal_video_performance",
                BrandPortalFixtures.GET_PRINCIPAL_VIDEO_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/principal/get_clip_video_performance",
                BrandPortalFixtures.GET_CLIP_VIDEO_PERFORMANCE_OK);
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

    private ShopeeBrandPortalApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeBrandPortalApi(client);
    }

    private ShopeeBrandPortalApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("brand-main", host, PRINCIPAL_ID, PRINCIPAL_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeBrandPortalApi(client);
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
        assertEquals(String.valueOf(PRINCIPAL_ID), q.get("principal_id"));
        assertEquals(PRINCIPAL_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        assertNull(q.get("shop_id"));
        assertNull(q.get("user_id"));
        assertNull(q.get("merchant_id"));
        return q;
    }

    // ------------------------------------------------------------------
    // sales performance
    // ------------------------------------------------------------------

    @Test
    void getShopSalesPerformanceDetailEndToEnd() {
        GetShopSalesPerformanceDetailRequest req = GetShopSalesPerformanceDetailRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-01")
                .timezone("GMT+8")
                .granularity("day")
                .shopList(Arrays.asList(new ShopEntry(181050132L, "USD")))
                .build();
        ShopeeApiResponse<GetShopSalesPerformanceDetailResult> resp =
                api().getShopSalesPerformanceDetail(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopSalesPerformanceDetailResult data = resp.requireData();
        GetShopSalesPerformanceDetailResult.SummaryEntry summary = data.getSummary().get(0);
        assertEquals("USD", summary.getCurrency());
        assertEquals(Double.valueOf(308731.453553D), summary.getSales());
        assertEquals(Long.valueOf(1411L), summary.getVoucherBuyers());
        assertEquals(Double.valueOf(15669.556886999999D), summary.getVoucherCost());
        GetShopSalesPerformanceDetailResult.ShopDetailEntry detail = data.getDetails().get(0);
        assertEquals(Long.valueOf(123456789L), detail.getShopId());
        assertEquals("OFFICIAL STORE", detail.getShopName());
        assertEquals("MY", detail.getShopRegionCode());
        assertEquals(Double.valueOf(0.9790209790209791D), detail.getAtpTopSkusL1d());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_shop_sales_performance_detail", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_list\""));
        assertTrue(c.body.contains("\"shop_id\":181050132"));
        assertTrue(c.body.contains("\"currency\":\"USD\""));
    }

    @Test
    void getPrincipalSalesPerformanceDetailEndToEnd() {
        GetPrincipalSalesPerformanceDetailRequest req =
                GetPrincipalSalesPerformanceDetailRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-01")
                        .timezone("GMT+8")
                        .granularity("day")
                        .regionList(Arrays.asList(new RegionEntry("MY", "USD")))
                        .build();
        ShopeeApiResponse<GetPrincipalSalesPerformanceDetailResult> resp =
                api().getPrincipalSalesPerformanceDetail(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetPrincipalSalesPerformanceDetailResult data = resp.requireData();
        assertEquals(Double.valueOf(512345.6789D),
                data.getSummary().get(0).getSales());
        assertEquals(Long.valueOf(501922L), data.getSummary().get(0).getUniqueVisitors());
        GetPrincipalSalesPerformanceDetailResult.RegionDetailEntry detail =
                data.getDetails().get(0);
        assertEquals("MY", detail.getRegion());
        assertEquals(Long.valueOf(1483L), detail.getOrders());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_principal_sales_performance_detail", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"region\":\"MY\""));
    }

    // ------------------------------------------------------------------
    // affiliate performance
    // ------------------------------------------------------------------

    @Test
    void getShopAffiliatePerformanceEndToEnd() {
        GetShopAffiliatePerformanceRequest req = GetShopAffiliatePerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-01")
                .timezone("GMT+8")
                .granularity("day")
                .shopList(Arrays.asList(new ShopEntry(181050132L, "USD")))
                .build();
        ShopeeApiResponse<GetShopAffiliatePerformanceResult> resp =
                api().getShopAffiliatePerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopAffiliatePerformanceResult data = resp.requireData();
        assertEquals(Double.valueOf(34.355005195261626D),
                data.getSummary().get(0).getRoiPlaced());
        GetShopAffiliatePerformanceResult.ShopDetailEntry detail = data.getDetails().get(0);
        assertEquals(Long.valueOf(123793634L), detail.getShopId());
        assertEquals("HUAWEI OFFICIAL STORE", detail.getShopName());
        assertEquals(2, data.getDetails().size());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_shop_affiliate_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getPrincipalAffiliatePerformanceEndToEnd() {
        GetPrincipalAffiliatePerformanceRequest req =
                GetPrincipalAffiliatePerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-01")
                        .timezone("GMT+8")
                        .granularity("day")
                        .regionList(Arrays.asList(new RegionEntry("MY", "USD")))
                        .build();
        ShopeeApiResponse<GetPrincipalAffiliatePerformanceResult> resp =
                api().getPrincipalAffiliatePerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetPrincipalAffiliatePerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(20118L), data.getSummary().get(0).getUnitsSoldPlaced());
        assertEquals("MY", data.getDetails().get(0).getRegion());
        assertEquals("SG", data.getDetails().get(1).getRegion());
        assertEquals(Long.valueOf(11889L), data.getDetails().get(0).getNewBuyersConfirmed());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_principal_affiliate_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getContentAffiliatePerformanceEndToEnd() {
        GetContentAffiliatePerformanceRequest req = GetContentAffiliatePerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-01")
                .timezone("GMT+8")
                .granularity("day")
                .contentList(Arrays.asList(new ContentEntry(181050132L,
                        Arrays.asList(1388859L, 1388860L), "LOCAL")))
                .build();
        ShopeeApiResponse<GetContentAffiliatePerformanceResult> resp =
                api().getContentAffiliatePerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetContentAffiliatePerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(57843L), data.getSummary().get(0).getViews());
        assertEquals(Double.valueOf(6792.25D), data.getSummary().get(0).getSalesPlaced());
        GetContentAffiliatePerformanceResult.ContentDetailEntry detail =
                data.getDetails().get(0);
        assertEquals(Long.valueOf(1388859L), detail.getContentId());
        assertEquals("Huawei Brand Day sale!", detail.getContentName());
        assertEquals(Long.valueOf(100L), data.getNextCursor());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_content_affiliate_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"content_ids\":[1388859,1388860]"));
    }

    // ------------------------------------------------------------------
    // livestream performance
    // ------------------------------------------------------------------

    @Test
    void getShopLivestreamPerformanceEndToEnd() {
        GetShopLivestreamPerformanceRequest req = GetShopLivestreamPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-01")
                .timezone("GMT+8")
                .granularity("day")
                .shopList(Arrays.asList(new ShopEntry(181050132L, "USD")))
                .build();
        ShopeeApiResponse<GetShopLivestreamPerformanceResult> resp =
                api().getShopLivestreamPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopLivestreamPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(24544L), data.getSummary().get(0).getOrders());
        assertEquals(Long.valueOf(472L), data.getSummary().get(0).getTotalLivestreams());
        GetShopLivestreamPerformanceResult.ShopDetailEntry detail = data.getDetails().get(0);
        assertEquals(Long.valueOf(123793634L), detail.getShopId());
        assertEquals("HUAWEI OFFICIAL STORE", detail.getShopName());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_shop_livestream_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getPrincipalLivestreamPerformanceEndToEnd() {
        GetPrincipalLivestreamPerformanceRequest req =
                GetPrincipalLivestreamPerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .granularity("month")
                        .regionList(Arrays.asList(new RegionEntry("MY", "USD")))
                        .build();
        ShopeeApiResponse<GetPrincipalLivestreamPerformanceResult> resp =
                api().getPrincipalLivestreamPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetPrincipalLivestreamPerformanceResult data = resp.requireData();
        assertEquals(Double.valueOf(4939417.062404577D),
                data.getSummary().get(0).getSalesGross());
        assertEquals("MY", data.getDetails().get(0).getRegion());
        assertEquals("SG", data.getDetails().get(1).getRegion());
        assertEquals(Double.valueOf(0.00416806379608598D),
                data.getDetails().get(0).getConversionRate());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_principal_livestream_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getSessionLivestreamPerformanceEndToEnd() {
        GetSessionLivestreamPerformanceRequest req = GetSessionLivestreamPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .sessionList(Arrays.asList(new SessionEntry(181050132L,
                        Arrays.asList(1453493L, 1453494L), "LOCAL")))
                .pageSize(100L)
                .cursor(0L)
                .build();
        ShopeeApiResponse<GetSessionLivestreamPerformanceResult> resp =
                api().getSessionLivestreamPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetSessionLivestreamPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(11841L), data.getSummary().get(0).getLikes());
        GetSessionLivestreamPerformanceResult.SessionDetailEntry detail =
                data.getDetails().get(0);
        assertEquals(Long.valueOf(1453493L), detail.getSessionId());
        assertEquals("HUAWEI Mid-Month Madness", detail.getSessionName());
        assertEquals(Long.valueOf(100L), data.getNextCursor());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_session_livestream_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_ids\":[1453493,1453494]"));
        assertTrue(c.body.contains("\"page_size\":100"));
    }

    // ------------------------------------------------------------------
    // video performance
    // ------------------------------------------------------------------

    @Test
    void getShopVideoPerformanceEndToEnd() {
        GetShopVideoPerformanceRequest req = GetShopVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .shopList(Arrays.asList(new ShopEntry(181050132L, "USD")))
                .build();
        ShopeeApiResponse<GetShopVideoPerformanceResult> resp =
                api().getShopVideoPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopVideoPerformanceResult data = resp.requireData();
        assertEquals(Double.valueOf(0.1D),
                data.getSummary().get(0).getTotalVideoDuration());
        assertEquals(Long.valueOf(771L), data.getSummary().get(0).getUniqueViewers());
        GetShopVideoPerformanceResult.ShopDetailEntry detail = data.getDetails().get(0);
        assertEquals(Long.valueOf(181050132L), detail.getShopId());
        assertEquals("Huawei Official Store", detail.getShopName());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_shop_video_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getPrincipalVideoPerformanceEndToEnd() {
        GetPrincipalVideoPerformanceRequest req = GetPrincipalVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .regionList(Arrays.asList(new RegionEntry("MY", "USD")))
                .build();
        ShopeeApiResponse<GetPrincipalVideoPerformanceResult> resp =
                api().getPrincipalVideoPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetPrincipalVideoPerformanceResult data = resp.requireData();
        assertEquals(Double.valueOf(853.395968D), data.getSummary().get(0).getSales());
        assertEquals("SG", data.getDetails().get(0).getRegion());
        assertEquals(Long.valueOf(4L), data.getDetails().get(0).getTotalUniqueBuyers());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_principal_video_performance", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getClipVideoPerformanceEndToEnd() {
        GetClipVideoPerformanceRequest req = GetClipVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .videoList(Arrays.asList(new VideoEntry(181050132L,
                        Arrays.asList(1453493L, 1453494L), "LOCAL")))
                .pageSize(100L)
                .cursor(100L)
                .build();
        ShopeeApiResponse<GetClipVideoPerformanceResult> resp =
                api().getClipVideoPerformance(req, PRINCIPAL_ID, PRINCIPAL_TOKEN);

        assertTrue(resp.isSuccess());
        GetClipVideoPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(575L), data.getSummary().get(0).getTotalViews());
        assertEquals(Double.valueOf(2.5D), data.getSummary().get(0).getVideoDuration());
        GetClipVideoPerformanceResult.VideoDetailEntry detail = data.getDetails().get(0);
        assertEquals(Long.valueOf(1453493L), detail.getVideoId());
        assertEquals("HUAWEI Mid-Month Madness", detail.getVideoName());
        assertEquals(Long.valueOf(100L), data.getNextCursor());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/principal/get_clip_video_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_ids\":[1453493,1453494]"));
        assertTrue(c.body.contains("\"cursor\":100"));
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void principalIdOverloadResolvesFromRegistry() {
        GetShopVideoPerformanceRequest req = GetShopVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .shopList(Arrays.asList(new ShopEntry(181050132L, "USD")))
                .build();
        GetShopVideoPerformanceResult data = registryApi().getShopVideoPerformance(
                req, PRINCIPAL_ID).requireData();

        assertEquals(1, data.getSummary().size());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void principalAliasOverloadResolvesFromRegistry() {
        GetShopVideoPerformanceRequest req = GetShopVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .build();
        GetShopVideoPerformanceResult data = registryApi().getShopVideoPerformance(
                req, "brand-main").requireData();

        assertEquals(1, data.getSummary().size());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
        assertEquals(1, captured.size());
    }

    @Test
    void unknownPrincipalAliasFails() {
        GetShopVideoPerformanceRequest req = GetShopVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getShopVideoPerformance(req, "brand-ghost"));
        assertTrue(e.getMessage().contains("brand-ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void baseParamsValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetShopVideoPerformanceRequest.builder()
                        .startDate("2026/01/01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .granularity("month")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShopVideoPerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .granularity("month")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShopVideoPerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .build());
        GetShopVideoPerformanceRequest ok = GetShopVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .build();
        assertNotNull(ok.toPayload());
    }

    @Test
    void shopAndRegionEntriesValidate() {
        assertThrows(IllegalArgumentException.class, () -> new ShopEntry(null, "USD").validate());
        assertThrows(IllegalArgumentException.class, () -> new ShopEntry(1L, "EUR").validate());
        assertThrows(IllegalArgumentException.class, () -> new RegionEntry(null, "USD").validate());
        assertThrows(IllegalArgumentException.class, () -> new RegionEntry("MY", "EUR").validate());
        new ShopEntry(1L, "USD").validate();
        new ShopEntry(1L, null).validate();
        new RegionEntry("MY", null).validate();
    }

    @Test
    void idListEntriesValidate() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContentEntry(null, Arrays.asList(1L), "USD").validate());
        assertThrows(IllegalArgumentException.class,
                () -> new ContentEntry(1L, Collections.<Long>emptyList(), "USD").validate());
        assertThrows(IllegalArgumentException.class,
                () -> new SessionEntry(1L, null, "USD").validate());
        assertThrows(IllegalArgumentException.class,
                () -> new VideoEntry(1L, null, "USD").validate());
        new ContentEntry(1L, Arrays.asList(1L, 2L), null).validate();
        new SessionEntry(1L, Arrays.asList(1L), null).validate();
        new VideoEntry(1L, Arrays.asList(1L), null).validate();
    }

    @Test
    void listSizeAndPaginationValidate() {
        List<ShopEntry> tooMany = new ArrayList<ShopEntry>();
        for (int i = 0; i < 51; i++) {
            tooMany.add(new ShopEntry((long) i, null));
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetShopVideoPerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .granularity("month")
                        .shopList(tooMany)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetContentAffiliatePerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .granularity("day")
                        .contentList(Arrays.asList(new ContentEntry(1L,
                                Arrays.asList(1L), "USD")))
                        .pageSize(0L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetClipVideoPerformanceRequest.builder()
                        .startDate("2026-01-01")
                        .endDate("2026-01-31")
                        .timezone("GMT+8")
                        .granularity("day")
                        .videoList(Arrays.asList(new VideoEntry(1L,
                                Arrays.asList(1L), "USD")))
                        .cursor(-1L)
                        .build());
        assertNull(GetClipVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("day")
                .build().getPageSize());
    }

    @Test
    void payloadShapes() {
        Map<String, Object> m = GetPrincipalVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("month")
                .build().toPayload();
        assertEquals(5, m.size());
        assertNull(m.get("region_list"));
        Map<String, Object> n = GetClipVideoPerformanceRequest.builder()
                .startDate("2026-01-01")
                .endDate("2026-01-31")
                .timezone("GMT+8")
                .granularity("day")
                .pageSize(10L)
                .cursor(0L)
                .build().toPayload();
        assertEquals(7, n.size());
        assertEquals(10L, n.get("page_size"));
        assertEquals(0L, n.get("cursor"));
    }
}