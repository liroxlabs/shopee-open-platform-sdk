package io.github.liroxlabs.shopee.api.toppicks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.toppicks.model.request.AddTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.request.DeleteTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.request.UpdateTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.response.AddTopPicksResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.DeleteTopPicksResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.GetTopPicksListResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.TopPicksCollectionEntry;
import io.github.liroxlabs.shopee.api.toppicks.model.response.UpdateTopPicksResult;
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
 * End-to-end tests of the TopPicks (v2.top_picks.*) module against a
 * local {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link TopPicksFixtures}.
 */
class ShopeeTopPicksApiTest {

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
        cannedBodies.put("/api/v2/top_picks/add_top_picks",
                TopPicksFixtures.ADD_TOP_PICKS_OK);
        cannedBodies.put("/api/v2/top_picks/delete_top_picks",
                TopPicksFixtures.DELETE_TOP_PICKS_OK);
        cannedBodies.put("/api/v2/top_picks/get_top_picks_list",
                TopPicksFixtures.GET_TOP_PICKS_LIST_OK);
        cannedBodies.put("/api/v2/top_picks/update_top_picks",
                TopPicksFixtures.UPDATE_TOP_PICKS_OK);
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

    private ShopeeTopPicksApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeTopPicksApi(client);
    }

    private ShopeeTopPicksApi registryApi() {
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
        return new ShopeeTopPicksApi(client);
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
    void addTopPicksEndToEnd() {
        AddTopPicksRequest req = AddTopPicksRequest.builder()
                .name("test create4")
                .itemIdList(Arrays.asList(2200040632L, 3000043257L, 2800026288L, 3600031776L))
                .isActivated(false)
                .build();
        ShopeeApiResponse<AddTopPicksResult> resp = api().addTopPicks(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddTopPicksResult data = resp.requireData();
        assertEquals(1, data.getCollectionList().size());
        TopPicksCollectionEntry collection = data.getCollectionList().get(0);
        assertEquals(Integer.valueOf(62), collection.getTopPicksId());
        assertEquals("test1234", collection.getName());
        assertEquals(Boolean.FALSE, collection.getIsActivated());
        TopPicksCollectionEntry.ItemEntry item = collection.getItemList().get(0);
        assertEquals(Long.valueOf(3400134771L), item.getItemId());
        assertEquals("tools Sep 28 2020 16:57:068", item.getItemName());
        assertEquals(Double.valueOf(2000.00D), item.getCurrentPrice());
        assertEquals(Double.valueOf(3000.00D), item.getInflatedPriceOfCurrentPrice());
        assertEquals(Integer.valueOf(0), item.getSales());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/top_picks/add_top_picks", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
        assertTrue(c.body.contains("\"name\":\"test create4\""));
        assertTrue(c.body.contains("\"item_id_list\":[2200040632,3000043257,2800026288,3600031776]"));
        assertTrue(c.body.contains("\"is_activated\":false"));
    }

    @Test
    void updateTopPicksEndToEnd() {
        UpdateTopPicksRequest req = UpdateTopPicksRequest.builder()
                .topPicksId(62)
                .name("hotsale3")
                .itemIdList(Arrays.asList(13232, 1321, 11213))
                .isActivated(false)
                .build();
        ShopeeApiResponse<UpdateTopPicksResult> resp = api().updateTopPicks(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateTopPicksResult data = resp.requireData();
        assertEquals(1, data.getCollectionList().size());
        TopPicksCollectionEntry collection = data.getCollectionList().get(0);
        assertEquals(Integer.valueOf(62), collection.getTopPicksId());
        assertEquals(Double.valueOf(2000.00D),
                collection.getItemList().get(0).getInflatedPriceOfCurrentPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/top_picks/update_top_picks", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
        assertTrue(c.body.contains("\"top_picks_id\":62"));
        assertTrue(c.body.contains("\"item_id_list\":[13232,1321,11213]"));
    }

    @Test
    void deleteTopPicksEndToEnd() {
        DeleteTopPicksRequest req = DeleteTopPicksRequest.builder()
                .topPicksId(62)
                .build();
        ShopeeApiResponse<DeleteTopPicksResult> resp =
                api().deleteTopPicks(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(62), resp.requireData().getTopPicksId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/top_picks/delete_top_picks", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
        assertTrue(c.body.contains("\"top_picks_id\":62"));
    }

    @Test
    void getTopPicksListEndToEnd() {
        ShopeeApiResponse<GetTopPicksListResult> resp =
                api().getTopPicksList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetTopPicksListResult data = resp.requireData();
        assertEquals(1, data.getCollectionList().size());
        TopPicksCollectionEntry collection = data.getCollectionList().get(0);
        assertEquals(Integer.valueOf(62), collection.getTopPicksId());
        assertEquals("test1234", collection.getName());
        assertEquals(Double.valueOf(2100.00D),
                collection.getItemList().get(0).getInflatedPriceOfCurrentPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/top_picks/get_top_picks_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void shopIdOverloadResolvesFromRegistry() {
        GetTopPicksListResult data = registryApi().getTopPicksList(SHOP_ID).requireData();

        assertEquals(1, data.getCollectionList().size());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        GetTopPicksListResult data = registryApi().getTopPicksList("main").requireData();

        assertEquals(1, data.getCollectionList().size());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getTopPicksList("ghost"));
        assertTrue(e.getMessage().contains("ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void addRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> AddTopPicksRequest.builder()
                        .name("")
                        .itemIdList(Collections.singletonList(1L))
                        .isActivated(false)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddTopPicksRequest.builder()
                        .name("ok")
                        .itemIdList(Collections.<Long>emptyList())
                        .isActivated(false)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddTopPicksRequest.builder()
                        .name("ok")
                        .itemIdList(Collections.singletonList(1L))
                        .build());
        assertNotNull(AddTopPicksRequest.builder()
                .name("ok")
                .itemIdList(Collections.singletonList(1L))
                .isActivated(true)
                .build().toPayload());
    }

    @Test
    void updateRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateTopPicksRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateTopPicksRequest.builder()
                        .topPicksId(1)
                        .name("")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateTopPicksRequest.builder()
                        .topPicksId(1)
                        .itemIdList(Collections.<Integer>emptyList())
                        .build());
        Map<String, Object> payload = UpdateTopPicksRequest.builder()
                .topPicksId(1)
                .build().toPayload();
        assertEquals(1, payload.size());
        assertFalse(payload.containsKey("name"));
    }

    @Test
    void deleteRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteTopPicksRequest.builder().build());
        assertNotNull(DeleteTopPicksRequest.builder()
                .topPicksId(1)
                .build().toPayload());
    }
}