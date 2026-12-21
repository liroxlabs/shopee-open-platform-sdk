package io.github.liroxlabs.shopee.api.publicapi;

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
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.publicapi.model.request.GetAccessTokenRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetMerchantsByPartnerRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetShopsByPartnerRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetTokenByResendCodeRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.RefreshAccessTokenRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetAccessTokenResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetMerchantsByPartnerResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetShopeeIpRangesResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetShopsByPartnerResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetTokenByResendCodeResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.RefreshAccessTokenResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the Public (v2.public.*) module against a local
 * {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link PublicFixtures}.
 *
 * <p>All endpoints are partner-scoped: the query carries only
 * partner_id + timestamp + sign - no shop/user/merchant ids and no access
 * token - and the payloads are flat (no {@code response} wrapper).
 */
class ShopeePublicApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;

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
        cannedBodies.put("/api/v2/auth/token/get",
                PublicFixtures.GET_ACCESS_TOKEN_OK);
        cannedBodies.put("/api/v2/auth/access_token/get",
                PublicFixtures.REFRESH_ACCESS_TOKEN_OK);
        cannedBodies.put("/api/v2/public/get_shops_by_partner",
                PublicFixtures.GET_SHOPS_BY_PARTNER_OK);
        cannedBodies.put("/api/v2/public/get_merchants_by_partner",
                PublicFixtures.GET_MERCHANTS_BY_PARTNER_OK);
        cannedBodies.put("/api/v2/public/get_token_by_resend_code",
                PublicFixtures.GET_TOKEN_BY_RESEND_CODE_OK);
        cannedBodies.put("/api/v2/public/get_shopee_ip_ranges",
                PublicFixtures.GET_SHOPEE_IP_RANGES_OK);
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

    private ShopeePublicApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeePublicApi(client);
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

    /** The public common parameters: partner_id + timestamp + sign only. */
    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        assertNull(q.get("shop_id"));
        assertNull(q.get("user_id"));
        assertNull(q.get("merchant_id"));
        assertNull(q.get("principal_id"));
        assertNull(q.get("access_token"));
        return q;
    }

    // ------------------------------------------------------------------
    // e2e
    // ------------------------------------------------------------------

    @Test
    void getAccessTokenEndToEnd() {
        GetAccessTokenRequest req = GetAccessTokenRequest.builder()
                .code("5a5477794a55537954697169514f4653")
                .partnerId(2001887L)
                .build();
        ShopeeApiResponse<GetAccessTokenResult> resp = api().getAccessToken(req);

        assertTrue(resp.isSuccess());
        GetAccessTokenResult data = resp.requireData();
        assertEquals(Arrays.asList(368765100L, 368765098L, 368765097L), data.getShopIdList());
        assertEquals("6b5a46716e474d6f6e6e59777659459849", data.getAccessToken());
        assertEquals("4c7259534969484e71734d695a6e0d55", data.getRefreshToken());
        assertEquals(Long.valueOf(1767001812L), data.getExpireIn());
        assertNull(data.getMerchantIdList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/auth/token/get", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(3, q.size());
        assertTrue(c.body.contains("\"code\":\"5a5477794a55537954697169514f4653\""));
        assertTrue(c.body.contains("\"partner_id\":2001887"));
        assertTrue(!c.body.contains("\"shop_id\""));
    }

    @Test
    void refreshAccessTokenEndToEnd() {
        RefreshAccessTokenRequest req = RefreshAccessTokenRequest.builder()
                .refreshToken("4c7259534969484e71734d695a6e6d55")
                .partnerId(2001887L)
                .shopId(322300222L)
                .build();
        ShopeeApiResponse<RefreshAccessTokenResult> resp = api().refreshAccessToken(req);

        assertTrue(resp.isSuccess());
        RefreshAccessTokenResult data = resp.requireData();
        assertEquals(Long.valueOf(2001887L), data.getPartnerId());
        assertEquals(Long.valueOf(322300222L), data.getShopId());
        assertEquals("71594a4c54537649697341796363674a", data.getAccessToken());
        assertEquals("516c6b577753554375764a63704d7245", data.getRefreshToken());
        assertEquals(Long.valueOf(14400L), data.getExpireIn());
        assertNull(data.getMerchantId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/auth/access_token/get", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(3, q.size());
        assertTrue(c.body.contains("\"refresh_token\":\"4c7259534969484e71734d695a6e6d55\""));
        assertTrue(c.body.contains("\"shop_id\":322300222"));
        assertTrue(!c.body.contains("\"merchant_id\""));
    }

    @Test
    void getShopsByPartnerEndToEnd() {
        GetShopsByPartnerRequest req = GetShopsByPartnerRequest.builder()
                .pageNo(1)
                .pageSize(1)
                .build();
        ShopeeApiResponse<GetShopsByPartnerResult> resp = api().getShopsByPartner(req);

        assertTrue(resp.isSuccess());
        GetShopsByPartnerResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(1, data.getAuthedShopList().size());
        GetShopsByPartnerResult.AuthedShopEntry shop = data.getAuthedShopList().get(0);
        assertEquals(Long.valueOf(123L), shop.getShopId());
        assertEquals("TW", shop.getRegion());
        assertEquals(Long.valueOf(1610533441L), shop.getAuthTime());
        assertEquals(Long.valueOf(1642069441L), shop.getExpireTime());
        assertEquals(6, shop.getSipAffiShops().size());
        GetShopsByPartnerResult.SipAffiShopEntry affi = shop.getSipAffiShops().get(0);
        assertEquals(Long.valueOf(261373L), affi.getAffiShopId());
        assertEquals("MY", affi.getRegion());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/public/get_shops_by_partner", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("1", q.get("page_size"));
        assertEquals(5, q.size());
    }

    @Test
    void getMerchantsByPartnerEndToEnd() {
        GetMerchantsByPartnerRequest req = GetMerchantsByPartnerRequest.builder()
                .pageNo(1)
                .pageSize(1)
                .build();
        ShopeeApiResponse<GetMerchantsByPartnerResult> resp = api().getMerchantsByPartner(req);

        assertTrue(resp.isSuccess());
        GetMerchantsByPartnerResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(1, data.getAuthedMerchantList().size());
        GetMerchantsByPartnerResult.AuthedMerchantEntry merchant =
                data.getAuthedMerchantList().get(0);
        assertEquals(Long.valueOf(1L), merchant.getMerchantId());
        assertEquals("KR", merchant.getRegion());
        assertEquals(Long.valueOf(123L), merchant.getAuthTime());
        assertEquals(Long.valueOf(12312L), merchant.getExpireTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/public/get_merchants_by_partner", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("1", q.get("page_size"));
        assertEquals(5, q.size());
    }

    @Test
    void getTokenByResendCodeEndToEnd() {
        GetTokenByResendCodeRequest req = GetTokenByResendCodeRequest.builder()
                .resendCode("resend5a4d6e6a7a745a767276586f53476849")
                .build();
        ShopeeApiResponse<GetTokenByResendCodeResult> resp =
                api().getTokenByResendCode(req);

        assertTrue(resp.isSuccess());
        GetTokenByResendCodeResult data = resp.requireData();
        assertEquals(Arrays.asList(123L), data.getShopIdList());
        assertNull(data.getMerchantIdList());
        assertEquals("abcd", data.getAccessToken());
        assertEquals("abcd", data.getRefreshToken());
        assertEquals(Long.valueOf(3600L), data.getExpireIn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/public/get_token_by_resend_code", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(3, q.size());
        assertTrue(c.body.contains(
                "\"resend_code\":\"resend5a4d6e6a7a745a767276586f53476849\""));
    }

    @Test
    void getShopeeIpRangesEndToEnd() {
        ShopeeApiResponse<GetShopeeIpRangesResult> resp = api().getShopeeIpRanges();

        assertTrue(resp.isSuccess());
        GetShopeeIpRangesResult data = resp.requireData();
        assertEquals(Arrays.asList("1.1.1.1/24", "2.2.2.212/24"), data.getIpList());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/public/get_shopee_ip_ranges", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(3, q.size());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void tokenExchangeRequestsValidate() {
        assertThrows(IllegalArgumentException.class,
                () -> GetAccessTokenRequest.builder()
                        .partnerId(1L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetAccessTokenRequest.builder()
                        .code("abc")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetTokenByResendCodeRequest.builder()
                        .resendCode("")
                        .build());
        assertNotNull(GetAccessTokenRequest.builder()
                .code("abc")
                .partnerId(1L)
                .shopId(2L)
                .mainAccountId(3L)
                .build().toPayload());
    }

    @Test
    void refreshRequestValidatesExactlyOneScope() {
        assertThrows(IllegalArgumentException.class,
                () -> RefreshAccessTokenRequest.builder()
                        .partnerId(1L)
                        .shopId(2L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> RefreshAccessTokenRequest.builder()
                        .refreshToken("rt")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> RefreshAccessTokenRequest.builder()
                        .refreshToken("rt")
                        .partnerId(1L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> RefreshAccessTokenRequest.builder()
                        .refreshToken("rt")
                        .partnerId(1L)
                        .shopId(2L)
                        .merchantId(3L)
                        .build());
        Map<String, Object> payload = RefreshAccessTokenRequest.builder()
                .refreshToken("rt")
                .partnerId(1L)
                .principalId(5L)
                .build().toPayload();
        assertEquals(3, payload.size());
        assertNull(payload.get("shop_id"));
    }

    @Test
    void paginationRequestsValidate() {
        assertThrows(IllegalArgumentException.class,
                () -> GetShopsByPartnerRequest.builder()
                        .pageNo(0).pageSize(10).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShopsByPartnerRequest.builder()
                        .pageNo(1).pageSize(101).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMerchantsByPartnerRequest.builder()
                        .pageNo(1).pageSize(0).build());
        assertNotNull(GetShopsByPartnerRequest.builder()
                .pageNo(1).pageSize(100).build().toQueryParams());
        assertNotNull(GetMerchantsByPartnerRequest.builder()
                .pageNo(1).pageSize(1).build().toQueryParams());
    }

    @Test
    void payloadShapes() {
        Map<String, Object> m = GetAccessTokenRequest.builder()
                .code("abc")
                .partnerId(1L)
                .build().toPayload();
        assertFalse(m.containsKey("shop_id"));
        assertFalse(m.containsKey("main_account_id"));
        Map<String, Object> n = GetTokenByResendCodeRequest.builder()
                .resendCode("rc")
                .build().toPayload();
        assertEquals(1, n.size());
    }
}