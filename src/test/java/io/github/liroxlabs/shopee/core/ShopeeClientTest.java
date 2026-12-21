package io.github.liroxlabs.shopee.core;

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
import java.net.URI;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import javax.sql.DataSource;

import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.order.ShopeeOrderApi;
import io.github.liroxlabs.shopee.api.order.model.request.GetOrderListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetOrderListResult;
import io.github.liroxlabs.shopee.api.common.ResponseOptionalFields;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.core.constants.HostConstants;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;
import io.github.liroxlabs.shopee.core.store.TokenRefreshCoordinator;
import io.github.liroxlabs.shopee.core.sign.ShopeeSigner;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

/**
 * End-to-end tests against a local {@link HttpServer}: verifies the exact
 * request shape (common parameters, business parameters, signature) and the
 * response envelope parsing, including the transparent token refresh flow.
 */
class ShopeeClientTest {

    private static final String PARTNER_KEY = "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";
    private static final long SHOP_ID = 1001094L;

    /** Official success sample of v2.order.get_order_list (open.shopee.com docs). */
    private static final String ORDER_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"response\":{\"more\":true,\"next_cursor\":\"20\","
                    + "\"order_list\":[{\"order_sn\":\"201218V2Y6E59M\"},{\"order_sn\":\"201218V2W2SG1E\"}]}"
                    + ",\"warning\":\"System is experiencing high load and search results might be outdated\","
                    + "\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\"}";

    /** Official error sample of v2.order.get_order_list. */
    private static final String ORDER_LIST_ERR =
            "{\"error\":\"order.order_list_invalid_time\","
                    + "\"message\":\"Start time must be earlier than end time and diff in 15days.\","
                    + "\"request_id\":\"2ca3ed1fe1fab0d1e12e5e1efa90e4ac\"}";

    private static final class CapturedRequest {
        String method;
        String pathAndQuery;
        String body;
        String contentType;
    }

    private HttpServer server;
    private String host;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private volatile String cannedBody = ORDER_LIST_OK;
    private volatile int cannedStatus = 200;
    /** Makes the refresh endpoint answer with an error (multi-instance tests). */
    private volatile boolean refreshFails = false;
    /** When non-null, responses come from this list in order (last one
     *  repeats); used by the API-key rotation tests. */
    private volatile List<String> scriptedBodies;
    private final AtomicInteger scriptedIndex = new AtomicInteger();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        String bodyText = cannedBody;
        List<String> script = scriptedBodies;
        if (script != null && !script.isEmpty()) {
            int idx = scriptedIndex.getAndIncrement();
            bodyText = script.get(Math.min(idx, script.size() - 1));
        }
        byte[] resp = bodyText.getBytes("UTF-8");
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(cannedStatus, resp.length == 0 ? -1 : resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private CapturedRequest capture(HttpExchange ex) throws IOException {
        CapturedRequest c = new CapturedRequest();
        c.method = ex.getRequestMethod();
        c.pathAndQuery = ex.getRequestURI().toString();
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

    private GetOrderListRequest validRequest() {
        return GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1607235072L)
                .timeTo(1608271872L)
                .pageSize(20)
                .build();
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

    @Test
    void getOrderListEndToEnd() {
        ShopeeClient client = newClient();
        ShopeeOrderApi orderApi = new ShopeeOrderApi(client);

        GetOrderListRequest req = GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1607235072L)
                .timeTo(1608271872L)
                .pageSize(20)
                .responseOptionalFields(ResponseOptionalFields.ORDER_STATUS)
                .build();

        ShopeeApiResponse<GetOrderListResult> resp = orderApi.getOrderList(req, SHOP_ID, SHOP_TOKEN);

        // --- response envelope ---
        assertTrue(resp.isSuccess());
        assertEquals("b937c04e554847789cbf3fe33a0ad5f1", resp.getRequestId());
        assertEquals("System is experiencing high load and search results might be outdated",
                resp.getWarning());
        GetOrderListResult data = resp.getData();
        assertNotNull(data);
        assertEquals(true, data.isMore());
        assertEquals("20", data.getNextCursor());
        assertEquals(2, data.getOrderList().size());
        assertEquals("201218V2Y6E59M", data.getOrderList().get(0).getOrderSn());
        assertEquals("201218V2W2SG1E", data.getOrderList().get(1).getOrderSn());

        // --- request shape ---
        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("", c.body);
        URI uri = URI.create(c.pathAndQuery);
        assertEquals("/api/v2/order/get_order_list", uri.getPath());
        Map<String, String> q = splitQuery(uri.getQuery());
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertEquals("create_time", q.get("time_range_field"));
        assertEquals("1607235072", q.get("time_from"));
        assertEquals("1608271872", q.get("time_to"));
        assertEquals("20", q.get("page_size"));
        assertEquals("order_status", q.get("response_optional_fields"));
        assertNotNull(q.get("timestamp"));
        // the sign must be a valid signature for the captured timestamp
        String expectedSign = new ShopeeSigner(PARTNER_KEY).sign(ApiType.SHOP,
                "/api/v2/order/get_order_list", PARTNER_ID,
                Long.parseLong(q.get("timestamp")), SHOP_TOKEN, SHOP_ID);
        assertEquals(expectedSign, q.get("sign"));
    }

    @Test
    void errorEnvelopeIsNotSuccess() {
        cannedBody = ORDER_LIST_ERR;
        ShopeeClient client = newClient();

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertFalse(resp.isSuccess());
        assertEquals("order.order_list_invalid_time", resp.getError());
        assertEquals("2ca3ed1fe1fab0d1e12e5e1efa90e4ac", resp.getRequestId());
        assertNull(resp.getData());

        ShopeeApiException ex = assertThrows(ShopeeApiException.class, resp::requireData);
        assertEquals("order.order_list_invalid_time", ex.getErrorCode());
        assertEquals("2ca3ed1fe1fab0d1e12e5e1efa90e4ac", ex.getRequestId());
    }

    @Test
    void nonJson500Throws() {
        cannedBody = "boom";
        cannedStatus = 500;
        ShopeeClient client = newClient();

        ShopeeApiException ex = assertThrows(ShopeeApiException.class,
                () -> new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN));
        assertEquals(500, ex.getHttpStatus());
        assertEquals("non_json_response.500", ex.getErrorCode());
    }

    @Test
    void postSendsJsonBody() {
        ShopeeClient client = newClient();
        Map<String, Object> payload = new LinkedHashMap<String, Object>();
        payload.put("shop_id", SHOP_ID);
        payload.put("some_flag", true);

        ShopeeApiResponse<GetOrderListResult> resp = client.execute(
                ShopeeApiRequest.post("/api/v2/test/echo", ApiType.SHOP, SHOP_ID, payload),
                SHOP_TOKEN, GetOrderListResult.class);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("application/json;charset=UTF-8", c.contentType);
        assertEquals("{\"shop_id\":1001094,\"some_flag\":true}", c.body);
        Map<String, String> q = splitQuery(URI.create(c.pathAndQuery).getQuery());
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertNotNull(q.get("sign"));
    }

    @Test
    void timestampOverrideIsUsedForSigning() {
        ShopeeClient client = newClient();
        ShopeeApiRequest req = ShopeeApiRequest.get("/api/v2/shop/get_shop_info", ApiType.SHOP,
                SHOP_ID, null).withTimestamp(1607235072L);

        client.execute(req, SHOP_TOKEN, GetOrderListResult.class);

        CapturedRequest c = captured.get(0);
        Map<String, String> q = splitQuery(URI.create(c.pathAndQuery).getQuery());
        assertEquals("1607235072", q.get("timestamp"));
        String expected = new ShopeeSigner(PARTNER_KEY).sign(ApiType.SHOP,
                "/api/v2/shop/get_shop_info", PARTNER_ID, 1607235072L, SHOP_TOKEN, SHOP_ID);
        assertEquals(expected, q.get("sign"));
    }

    // ------------------------------------------------------------------
    // API partner key rotation
    // ------------------------------------------------------------------

    private static final String NEW_KEY =
            "aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899";

    /** Official-style error sample: partner key expired (Console reset). */
    private static final String KEY_EXPIRED_ERR =
            "{\"error\":\"common.error_partner_key_expired\","
                    + "\"message\":\"Your API partner key has expired, please reset the Live API "
                    + "Partner Key in Console to get a new valid partner key to call open api.\","
                    + "\"request_id\":\"a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6\"}";

    /** Official-style error sample: wrong sign (rotated key, grace over). */
    private static final String SIGN_ERR =
            "{\"error\":\"common.error_sign\",\"message\":\"Wrong sign.\","
                    + "\"request_id\":\"f6e5d4c3b2a19876543210fedcba987654\"}";

    private ShopeeClient newClientWithProvider(final String providerKey) {
        return newClientWithDynamicProvider(new ApiPartnerKeyProvider() {
            @Override
            public String currentApiPartnerKey() {
                return providerKey;
            }
        });
    }

    private ShopeeClient newClientWithDynamicProvider(final ApiPartnerKeyProvider provider) {
        return new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .apiPartnerKeyProvider(provider)
                .host(host)
                .build();
    }

    @Test
    void partnerKeyErrorTriggersProviderReloadAndOneRetry() {
        scriptedBodies = Arrays.asList(KEY_EXPIRED_ERR, ORDER_LIST_OK);
        ShopeeClient client = newClientWithProvider(NEW_KEY);

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertTrue(rsp.isSuccess());
        assertEquals(2, captured.size(), "exactly one retry after the key error");
        assertEquals(NEW_KEY, client.signer().getApiPartnerKey());
        // the retried request must be signed with the reloaded key
        Map<String, String> q = splitQuery(URI.create(captured.get(1).pathAndQuery).getQuery());
        String expectedSign = new ShopeeSigner(NEW_KEY).sign(ApiType.SHOP,
                "/api/v2/order/get_order_list", PARTNER_ID,
                Long.parseLong(q.get("timestamp")), SHOP_TOKEN, SHOP_ID);
        assertEquals(expectedSign, q.get("sign"));
    }

    @Test
    void signErrorAlsoTriggersProviderReload() {
        scriptedBodies = Arrays.asList(SIGN_ERR, ORDER_LIST_OK);
        ShopeeClient client = newClientWithProvider(NEW_KEY);

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertTrue(rsp.isSuccess());
        assertEquals(2, captured.size());
        assertEquals(NEW_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void keyErrorRetryHappensAtMostOnce() {
        // success is queued third, but the call must not make a third attempt
        scriptedBodies = Arrays.asList(KEY_EXPIRED_ERR, KEY_EXPIRED_ERR, ORDER_LIST_OK);
        ShopeeClient client = newClientWithProvider(NEW_KEY);

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertFalse(rsp.isSuccess());
        assertEquals("common.error_partner_key_expired", rsp.getError());
        assertEquals(2, captured.size());
    }

    @Test
    void partnerKeyErrorWithUnchangedProviderKeyDoesNotRetry() {
        scriptedBodies = Collections.singletonList(KEY_EXPIRED_ERR);
        // provider hands back the same key -> retrying would be pointless
        ShopeeClient client = newClientWithProvider(PARTNER_KEY);

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertFalse(rsp.isSuccess());
        assertEquals("common.error_partner_key_expired", rsp.getError());
        assertEquals(1, captured.size());
        assertEquals(PARTNER_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void partnerKeyErrorWithoutProviderDoesNotRetry() {
        scriptedBodies = Collections.singletonList(KEY_EXPIRED_ERR);
        ShopeeClient client = newClient();

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertFalse(rsp.isSuccess());
        assertEquals(1, captured.size());
    }

    @Test
    void providerFailureKeepsCurrentKeyAndDoesNotRetry() {
        scriptedBodies = Collections.singletonList(KEY_EXPIRED_ERR);
        ShopeeClient client = newClientWithDynamicProvider(new ApiPartnerKeyProvider() {
            @Override
            public String currentApiPartnerKey() {
                throw new IllegalStateException("config source down");
            }
        });

        ShopeeApiResponse<GetOrderListResult> rsp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertFalse(rsp.isSuccess());
        assertEquals(1, captured.size());
        assertEquals(PARTNER_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void updateApiPartnerKeyChangesOutboundSignature() {
        ShopeeClient client = newClient();
        new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        client.updateApiPartnerKey(NEW_KEY);
        new ShopeeOrderApi(client).getOrderList(validRequest(), SHOP_ID, SHOP_TOKEN);

        assertEquals(2, captured.size());
        Map<String, String> q = splitQuery(URI.create(captured.get(1).pathAndQuery).getQuery());
        String expectedSign = new ShopeeSigner(NEW_KEY).sign(ApiType.SHOP,
                "/api/v2/order/get_order_list", PARTNER_ID,
                Long.parseLong(q.get("timestamp")), SHOP_TOKEN, SHOP_ID);
        assertEquals(expectedSign, q.get("sign"));
    }

    @Test
    void updateApiPartnerKeyRejectsEmptyKey() {
        ShopeeClient client = newClient();
        assertThrows(IllegalArgumentException.class, () -> client.updateApiPartnerKey(null));
        assertThrows(IllegalArgumentException.class, () -> client.updateApiPartnerKey(""));
        assertEquals(PARTNER_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void reloadApiPartnerKeyReflectsProviderChanges() {
        final AtomicReference<String> source = new AtomicReference<String>(NEW_KEY);
        ShopeeClient client = newClientWithDynamicProvider(new ApiPartnerKeyProvider() {
            @Override
            public String currentApiPartnerKey() {
                return source.get();
            }
        });
        assertEquals(PARTNER_KEY, client.signer().getApiPartnerKey());

        assertTrue(client.reloadApiPartnerKey());
        assertEquals(NEW_KEY, client.signer().getApiPartnerKey());

        assertFalse(client.reloadApiPartnerKey(), "second reload with unchanged source is a no-op");

        String thirdKey = "0102030405060708090a0b0c0d0e0f101112131415161718191a1b1c1d1e1f20";
        source.set(thirdKey);
        assertTrue(client.reloadApiPartnerKey());
        assertEquals(thirdKey, client.signer().getApiPartnerKey());
    }

    @Test
    void reloadApiPartnerKeyWithoutProviderIsNoop() {
        ShopeeClient client = newClient();
        assertFalse(client.reloadApiPartnerKey());
        assertEquals(PARTNER_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void providerOnlyBuildPullsInitialKeyFromProvider() {
        // no static key and no shops: the initial key comes from the provider
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKeyProvider(new ApiPartnerKeyProvider() {
                    @Override
                    public String currentApiPartnerKey() {
                        return NEW_KEY;
                    }
                })
                .host(host)
                .build();
        assertEquals(NEW_KEY, client.signer().getApiPartnerKey());
    }

    @Test
    void providerOnlyBuildWithEmptyProviderFails() {
        ShopeeClientBuilder builder = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKeyProvider(new ApiPartnerKeyProvider() {
                    @Override
                    public String currentApiPartnerKey() {
                        return null;
                    }
                })
                .host(host);
        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void clientFromPropertiesEndToEnd() {
        // the shop's site is the mock server URL -> proves per-shop host override
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", String.valueOf(PARTNER_ID));
        p.setProperty("shopee.api-partner-key", PARTNER_KEY);
        p.setProperty("shopee.host", host);
        p.setProperty("shopee.shops[0].name", "sg");
        p.setProperty("shopee.shops[0].shop-id", String.valueOf(SHOP_ID));
        p.setProperty("shopee.shops[0].site", host);
        p.setProperty("shopee.shops[0].access-token", SHOP_TOKEN);

        ShopeeClient client = ShopeeClientBuilder.fromProperties(p).build();

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        assertEquals("b937c04e554847789cbf3fe33a0ad5f1", resp.getRequestId());
        assertEquals("201218V2Y6E59M", resp.getData().getOrderList().get(0).getOrderSn());

        // request went to the shop's own gateway with the configured token
        Map<String, String> q = splitQuery(URI.create(captured.get(0).pathAndQuery).getQuery());
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
    }

    @Test
    void clientFromClasspathProperties() {
        ShopeeClient client = ShopeeClientBuilder
                .fromClasspathProperties("application-test.properties")
                .build();

        assertEquals("classpath-key", client.registry().apiPartnerKey());
        assertEquals(80001L, client.partnerId());
        assertEquals(HostConstants.INTERNATIONAL, client.registry().require("cs-shop").getHost());
        assertEquals("t-cs", client.registry().target(555L).getAccessToken());
        assertEquals("r-cs", client.registry().target(555L).getRefreshToken());

        assertThrows(ShopeeApiException.class,
                () -> ShopeeClientBuilder.fromClasspathProperties("no-such.properties"));
    }

    @Test
    void manualAddShopEndToEnd() throws IOException {
        // everything the properties file offers, set value-by-value in code
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .addShop("manual-shop", SHOP_ID, host, "t-cs", "r-cs")
                .build();

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "manual-shop");
        assertTrue(resp.isSuccess());
        assertEquals("201218V2Y6E59M", resp.getData().getOrderList().get(0).getOrderSn());
    }

    @Test
    void databaseTokenStoreEndToEnd() throws Exception {
        // in-memory H2 pre-seeded with a row -> the store must override the file token at startup
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:shopee_e2e_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE shopee_shop_token (shop_id BIGINT PRIMARY KEY, "
                    + "access_token VARCHAR(255) NOT NULL, refresh_token VARCHAR(255))");
            st.execute("INSERT INTO shopee_shop_token (shop_id, access_token, refresh_token) "
                    + "VALUES (" + SHOP_ID + ", 'db-token', 'db-refresh')");
        }

        // stateful auth flow: error_auth -> new tokens -> ok
        server.stop(0);
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleAuthFlow);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();

        Properties p = new Properties();
        p.setProperty("shopee.partner-id", String.valueOf(PARTNER_ID));
        p.setProperty("shopee.api-partner-key", PARTNER_KEY);
        p.setProperty("shopee.host", host);
        p.setProperty("shopee.shops[0].name", "sg");
        p.setProperty("shopee.shops[0].shop-id", String.valueOf(SHOP_ID));
        p.setProperty("shopee.shops[0].site", host);
        p.setProperty("shopee.shops[0].access-token", "file-token");
        p.setProperty("shopee.token-store.type", "database");
        p.setProperty("shopee.token-store.db.table", "shopee_shop_token");

        ShopeeClient client = ShopeeClientBuilder.fromProperties(p).dataSource(ds).build();

        // at startup the store token overrode the file token
        assertEquals("db-token", client.registry().target(SHOP_ID).getAccessToken());

        // auto-refresh runs and the fresh tokens land back in the database
        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");
        assertTrue(resp.isSuccess());

        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT access_token, refresh_token FROM shopee_shop_token WHERE shop_id = ?")) {
            ps.setLong(1, SHOP_ID);
            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next());
                assertEquals("new-token", rs.getString(1));
                assertEquals("new-refresh", rs.getString(2));
            }
        }
    }

    @Test
    void autoRefreshOnAuthError() throws IOException {
        // Sequence: get_order_list -> common.error_auth
        //           auth/access_token/get -> new tokens
        //           get_order_list (retry with new token) -> ok
        // JDK's HttpServer cannot be restarted after stop() - create a new instance
        server.stop(0);
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleAuthFlow);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();

        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("sg", host, SHOP_ID, "stale-token", "old-refresh"))
                .build();
        final long[] seenScope = {0L};
        final String[] seenAt = {null};
        final String[] seenRt = {null};
        ShopeeClient client = new ShopeeClientBuilder()
                .registry(registry)
                .tokenUpdateListener((scopeId, at, rt) -> {
                    seenScope[0] = scopeId;
                    seenAt[0] = at;
                    seenRt[0] = rt;
                })
                .build();
        ShopeeOrderApi orderApi = new ShopeeOrderApi(client);

        ShopeeApiResponse<GetOrderListResult> resp = orderApi.getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        assertEquals("b937c04e554847789cbf3fe33a0ad5f1", resp.getRequestId());

        // three HTTP calls happened
        assertEquals(3, captured.size());
        assertEquals("/api/v2/order/get_order_list",
                captured.get(0).pathAndQuery.split("\\?")[0]);
        assertTrue(captured.get(1).pathAndQuery.startsWith("/api/v2/auth/access_token/get"));
        assertEquals("/api/v2/order/get_order_list",
                captured.get(2).pathAndQuery.split("\\?")[0]);

        // the refresh request carried the refresh token in its JSON body
        assertTrue(captured.get(1).body.contains("old-refresh"));
        assertTrue(captured.get(1).body.contains("\"shop_id\":" + SHOP_ID));

        // the retry used the new token
        Map<String, String> q = splitQuery(URI.create(captured.get(2).pathAndQuery).getQuery());
        assertEquals("new-token", q.get("access_token"));

        // the registry was updated in place
        assertEquals("new-token", registry.target(SHOP_ID).getAccessToken());
        assertEquals("new-refresh", registry.target(SHOP_ID).getRefreshToken());

        // the persistence listener fired with the fresh tokens
        assertEquals(SHOP_ID, seenScope[0]);
        assertEquals("new-token", seenAt[0]);
        assertEquals("new-refresh", seenRt[0]);
    }

    // ------------------------------------------------------------------
    // multi-instance: self-heal + refresh lock
    // ------------------------------------------------------------------

    /** Order answered by the presented token: stale -> auth error, anything else -> ok. */
    private void handleSelfHealFlow(HttpExchange ex) throws IOException {
        capture(ex);
        String path = ex.getRequestURI().getPath();
        String body;
        if (path.equals("/api/v2/auth/access_token/get")) {
            body = refreshFails
                    ? "{\"error\":\"common.error_auth_refresh\","
                            + "\"message\":\"Invalid refresh_token.\",\"request_id\":\"req-r\"}"
                    : "{\"access_token\":\"new-token\",\"refresh_token\":\"new-refresh\","
                            + "\"expire_in\":14400,\"request_id\":\"req-1\","
                            + "\"error\":\"\",\"message\":\"\",\"shop_id\":" + SHOP_ID + "}";
        } else {
            String at = splitQuery(ex.getRequestURI().getQuery()).get("access_token");
            body = "stale-token".equals(at)
                    ? "{\"error\":\"common.error_auth\",\"message\":\"Invalid access_token.\","
                            + "\"request_id\":\"req-0\"}"
                    : ORDER_LIST_OK;
        }
        byte[] resp = body.getBytes("UTF-8");
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private ShopeeClientBuilder storeBuilder(DataSource ds) {
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", String.valueOf(PARTNER_ID));
        p.setProperty("shopee.api-partner-key", PARTNER_KEY);
        p.setProperty("shopee.host", host);
        p.setProperty("shopee.shops[0].name", "sg");
        p.setProperty("shopee.shops[0].shop-id", String.valueOf(SHOP_ID));
        p.setProperty("shopee.shops[0].site", host);
        p.setProperty("shopee.shops[0].access-token", "stale-token");
        p.setProperty("shopee.shops[0].refresh-token", "old-refresh");
        p.setProperty("shopee.token-store.type", "database");
        p.setProperty("shopee.token-store.db.table", "shopee_shop_token");
        return ShopeeClientBuilder.fromProperties(p).dataSource(ds);
    }

    private JdbcDataSource emptyDbWithTokenTable(String name) throws Exception {
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:" + name + "_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE shopee_shop_token (shop_id BIGINT PRIMARY KEY, "
                    + "access_token VARCHAR(255) NOT NULL, refresh_token VARCHAR(255))");
        }
        return ds;
    }

    @Test
    void selfHealsFromStoreWhenRefreshFails() throws Exception {
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_heal");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'healed-token', 'healed-refresh')");
        }
        restartServer(this::handleSelfHealFlow);
        refreshFails = true;

        ShopeeClient client = storeBuilder(ds).build();
        makeMemoryStaleStoreHealed2(client, ds);

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        // order(stale) -> refresh(fails) -> order(healed, retry)
        assertEquals(3, captured.size());
        assertTrue(captured.get(1).pathAndQuery.startsWith("/api/v2/auth/access_token/get"));
        Map<String, String> q = splitQuery(URI.create(captured.get(2).pathAndQuery).getQuery());
        assertEquals("healed-token", q.get("access_token"));
        // the in-memory pair was updated from the store
        assertEquals("healed-token", client.registry().target(SHOP_ID).getAccessToken());
        assertEquals("healed-refresh", client.registry().target(SHOP_ID).getRefreshToken());
    }

    @Test
    void selfHealIsNoopWhenStoreInSyncWithMemory() throws Exception {
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_heal_noop");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'stale-token', 'old-refresh')");
        }
        restartServer(this::handleSelfHealFlow);
        refreshFails = true;

        ShopeeClient client = storeBuilder(ds).build();
        // store == memory: nobody refreshed, nothing to heal with

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertFalse(resp.isSuccess());
        assertEquals("common.error_auth", resp.getError());
        // order(stale) -> refresh(fails); no retry, no third call
        assertEquals(2, captured.size());
        assertTrue(captured.get(1).pathAndQuery.startsWith("/api/v2/auth/access_token/get"));
    }

    @Test
    void lockLoserReloadsFromStoreWithoutCallingRefresh() throws Exception {
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_lock_lose");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'healed-token', 'healed-refresh')");
        }
        restartServer(this::handleSelfHealFlow);
        refreshFails = true; // would fail if ever called - it must not be

        final boolean[] endCalled = {false};
        ShopeeClient client = storeBuilder(ds)
                .refreshCoordinator(new TokenRefreshCoordinator() {
                    @Override
                    public boolean tryBeginRefresh(long shopId) {
                        return false; // another instance holds the lock
                    }

                    @Override
                    public void endRefresh(long shopId) {
                        endCalled[0] = true; // a loser must never release
                    }
                })
                .build();
        makeMemoryStaleStoreHealed2(client, ds);

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        // order(stale) -> order(healed, retry): the refresh endpoint was never hit
        assertEquals(2, captured.size());
        for (CapturedRequest c : captured) {
            assertFalse(c.pathAndQuery.startsWith("/api/v2/auth/access_token/get"),
                    "the lock loser must not call the refresh endpoint");
        }
        assertFalse(endCalled[0]);
        assertEquals("healed-token", client.registry().target(SHOP_ID).getAccessToken());
    }

    @Test
    void brokenCoordinatorDegradesToUnlockedRefresh() throws Exception {
        // no store at all + a coordinator that throws: the client must degrade
        // to the plain (unlocked) refresh flow instead of failing
        restartServer(this::handleAuthFlow);

        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("sg", host, SHOP_ID, "stale-token", "old-refresh"))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .registry(registry)
                .host(host)
                .refreshCoordinator(new TokenRefreshCoordinator() {
                    @Override
                    public boolean tryBeginRefresh(long shopId) {
                        throw new IllegalStateException("coordinator down");
                    }

                    @Override
                    public void endRefresh(long shopId) {
                        // must not be called: the lock was never acquired
                        throw new IllegalStateException("endRefresh must not run without a lock");
                    }
                })
                .build();

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        assertEquals(3, captured.size());
        assertTrue(captured.get(1).pathAndQuery.startsWith("/api/v2/auth/access_token/get"));
        Map<String, String> q = splitQuery(URI.create(captured.get(2).pathAndQuery).getQuery());
        assertEquals("new-token", q.get("access_token"));
    }

    @Test
    void storeReloadSelfHealWorksWithAutoRefreshDisabled() throws Exception {
        // autoRefreshTokens=false must NOT disable the store-reload self-heal:
        // memory stale + store healed -> reload, update memory, retry once,
        // and the refresh endpoint is never called.
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_disabled_heal");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'healed-token', 'healed-refresh')");
        }
        restartServer(this::handleSelfHealFlow);
        refreshFails = true; // would fail if ever called - it must not be

        ShopeeClient client = storeBuilder(ds).autoRefreshTokens(false).build();
        makeMemoryStaleStoreHealed2(client, ds);

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        // order(stale) -> order(healed, retry): the refresh endpoint was never hit
        assertEquals(2, captured.size());
        for (CapturedRequest c : captured) {
            assertFalse(c.pathAndQuery.startsWith("/api/v2/auth/access_token/get"),
                    "auto-refresh disabled: the refresh endpoint must not be called");
        }
        // the in-memory pair was updated from the store
        assertEquals("healed-token", client.registry().target(SHOP_ID).getAccessToken());
        assertEquals("healed-refresh", client.registry().target(SHOP_ID).getRefreshToken());
    }

    @Test
    void storeReloadIsNoopWithAutoRefreshDisabledWhenStoreInSync() throws Exception {
        // autoRefreshTokens=false + nobody refreshed (store == memory):
        // nothing to heal with -> the auth error is returned as-is, no retry.
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_disabled_insync");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'stale-token', 'old-refresh')");
        }
        restartServer(this::handleSelfHealFlow);
        refreshFails = true;

        ShopeeClient client = storeBuilder(ds).autoRefreshTokens(false).build();

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertFalse(resp.isSuccess());
        assertEquals("common.error_auth", resp.getError());
        // order(stale) only: no retry, no refresh call
        assertEquals(1, captured.size());
    }

    @Test
    void storeReloadSelfHealWorksWithoutRefreshToken() throws Exception {
        // autoRefreshTokens=true but the shop has no refresh token: capability
        // A cannot run; capability B still heals from the store.
        JdbcDataSource ds = emptyDbWithTokenTable("shopee_no_rt_heal");
        restartServer(this::handleSelfHealFlow);
        refreshFails = true;

        Properties p = new Properties();
        p.setProperty("shopee.partner-id", String.valueOf(PARTNER_ID));
        p.setProperty("shopee.api-partner-key", PARTNER_KEY);
        p.setProperty("shopee.host", host);
        p.setProperty("shopee.shops[0].name", "sg");
        p.setProperty("shopee.shops[0].shop-id", String.valueOf(SHOP_ID));
        p.setProperty("shopee.shops[0].site", host);
        p.setProperty("shopee.shops[0].access-token", "stale-token");
        // no refresh-token: the refresh endpoint can never be called
        p.setProperty("shopee.token-store.type", "database");
        // build BEFORE seeding the store: the registry then keeps the config
        // pair (stale, no refresh token) instead of loading a stored one
        ShopeeClient client = ShopeeClientBuilder.fromProperties(p).dataSource(ds).build();
        // another instance (or an external refresher) wrote a fresh pair meanwhile
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("INSERT INTO shopee_shop_token VALUES (" + SHOP_ID
                    + ", 'healed-token', 'healed-refresh')");
        }

        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(validRequest(), "sg");

        assertTrue(resp.isSuccess());
        assertEquals(2, captured.size());
        for (CapturedRequest c : captured) {
            assertFalse(c.pathAndQuery.startsWith("/api/v2/auth/access_token/get"),
                    "no refresh token: the refresh endpoint must not be called");
        }
        assertEquals("healed-token", client.registry().target(SHOP_ID).getAccessToken());
    }

    private void restartServer(HttpHandler handler) throws IOException {
        server.stop(0);
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", handler);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    private void makeMemoryStaleStoreHealed2(ShopeeClient client, DataSource ds) throws Exception {
        client.registry().updateTokens(SHOP_ID, "stale-token", "old-refresh");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("UPDATE shopee_shop_token SET access_token = 'healed-token', "
                    + "refresh_token = 'healed-refresh' WHERE shop_id = " + SHOP_ID);
        }
    }

    private void handleAuthFlow(HttpExchange ex) throws IOException {
        capture(ex);
        String path = ex.getRequestURI().getPath();
        String body;
        if (path.equals("/api/v2/auth/access_token/get")) {
            body = "{\"access_token\":\"new-token\",\"refresh_token\":\"new-refresh\","
                    + "\"expire_in\":14400,\"request_id\":\"req-1\","
                    + "\"error\":\"\",\"message\":\"\",\"shop_id\":" + SHOP_ID + "}";
        } else if (captured.size() == 1) {
            body = "{\"error\":\"common.error_auth\",\"message\":\"Invalid access_token.\","
                    + "\"request_id\":\"req-0\"}";
        } else {
            body = ORDER_LIST_OK;
        }
        byte[] resp = body.getBytes("UTF-8");
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }
}
