package io.github.liroxlabs.shopee.api.push;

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

import io.github.liroxlabs.shopee.api.push.model.request.ConfirmConsumedLostPushMessageRequest;
import io.github.liroxlabs.shopee.api.push.model.request.SetAppPushConfigRequest;
import io.github.liroxlabs.shopee.api.push.model.response.GetAppPushConfigResult;
import io.github.liroxlabs.shopee.api.push.model.response.GetLostPushMessageResult;
import io.github.liroxlabs.shopee.api.push.model.response.SetAppPushConfigResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the push module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples
 * (placeholders {@code "-"} normalized to {@code ""}).
 */
class ShopeePushApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples, normalized)
    // ------------------------------------------------------------------

    private static final String SET_APP_PUSH_CONFIG_OK =
            "{\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result\":\"success\"}}";

    private static final String GET_APP_PUSH_CONFIG_OK =
            "{\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"callback_url\":\"https://open.shopee.com/\","
                    + "\"live_push_status\":\"suspended\",\"suspended_time\":1577416181,"
                    + "\"blocked_shop_id\":[10010,20020,30030],"
                    + "\"push_config_on_list\":[1,2,3],"
                    + "\"push_config_off_list\":[4,5,6,7,8,9,10,11,12,13]}}";

    private static final String GET_LOST_PUSH_MESSAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"1f34a2c99335ffe85744d98e07fe7d41\","
                    + "\"response\":{\"push_message_list\":[{\"shop_id\":727720655,"
                    + "\"code\":3,\"timestamp\":1660123127,"
                    + "\"data\":\"{\\\"data\\\":{\\\"items\\\":[],"
                    + "\\\"ordersn\\\":\\\"220810QSK8S7BX\\\","
                    + "\\\"status\\\":\\\"PROCESSED\\\","
                    + "\\\"completed_scenario\\\":\\\"\\\","
                    + "\\\"update_time\\\":1660123127},"
                    + "\\\"shop_id\\\":727720655,\\\"code\\\":3,\\\"timestamp\\\":1660123127}\"}],"
                    + "\"has_next_page\":false,\"last_message_id\":176610}}";

    private static final String CONFIRM_CONSUMED_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"668ea92da2a19f7d2e72bf98bd530c41\"}";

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
        cannedBodies.put("/api/v2/push/set_app_push_config", SET_APP_PUSH_CONFIG_OK);
        cannedBodies.put("/api/v2/push/get_app_push_config", GET_APP_PUSH_CONFIG_OK);
        cannedBodies.put("/api/v2/push/get_lost_push_message", GET_LOST_PUSH_MESSAGE_OK);
        cannedBodies.put("/api/v2/push/confirm_consumed_lost_push_message",
                CONFIRM_CONSUMED_OK);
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

    private ShopeePushApi api() {
        return new ShopeePushApi(newClient());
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
    void setAppPushConfigEndToEnd() {
        SetAppPushConfigRequest req = SetAppPushConfigRequest.builder()
                .callbackUrl("https://open.shopee.com/")
                .setPushConfigOn(Arrays.asList(1, 2, 3, 4, 5, 8, 9, 10))
                .setPushConfigOff(Arrays.asList(6, 7, 11, 12, 13))
                .blockedShopIdList(Arrays.asList(10010L, 20020L, 30030L))
                .build();
        ShopeeApiResponse<SetAppPushConfigResult> resp =
                api().setAppPushConfig(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("success", resp.requireData().getResult());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/push/set_app_push_config", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"callback_url\":\"https://open.shopee.com/\""), c.body);
        assertTrue(c.body.contains("\"set_push_config_on\":[1,2,3,4,5,8,9,10]"), c.body);
        assertTrue(c.body.contains("\"set_push_config_off\":[6,7,11,12,13]"), c.body);
        assertTrue(c.body.contains("\"blocked_shop_id_list\":[10010,20020,30030]"), c.body);
    }

    @Test
    void getAppPushConfigEndToEnd() {
        ShopeeApiResponse<GetAppPushConfigResult> resp =
                api().getAppPushConfig(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAppPushConfigResult data = resp.requireData();
        assertEquals("https://open.shopee.com/", data.getCallbackUrl());
        assertEquals("suspended", data.getLivePushStatus());
        assertEquals(Long.valueOf(1577416181L), data.getSuspendedTime());
        assertEquals(Arrays.asList(10010L, 20020L, 30030L), data.getBlockedShopId());
        assertEquals(Arrays.asList(1, 2, 3), data.getPushConfigOnList());
        assertEquals(Arrays.asList(4, 5, 6, 7, 8, 9, 10, 11, 12, 13),
                data.getPushConfigOffList());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/push/get_app_push_config", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getLostPushMessageEndToEnd() {
        ShopeeApiResponse<GetLostPushMessageResult> resp =
                api().getLostPushMessage(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetLostPushMessageResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getHasNextPage());
        assertEquals(Long.valueOf(176610L), data.getLastMessageId());
        assertEquals(1, data.getPushMessageList().size());
        GetLostPushMessageResult.PushMessageEntry msg = data.getPushMessageList().get(0);
        assertEquals(Long.valueOf(727720655L), msg.getShopId());
        assertEquals(Integer.valueOf(3), msg.getCode());
        assertEquals(Long.valueOf(1660123127L), msg.getTimestamp());
        // the data field is itself a JSON document
        String expectedData = "{\"data\":{\"items\":[],\"ordersn\":\"220810QSK8S7BX\","
                + "\"status\":\"PROCESSED\",\"completed_scenario\":\"\","
                + "\"update_time\":1660123127},"
                + "\"shop_id\":727720655,\"code\":3,\"timestamp\":1660123127}";
        assertEquals(expectedData, msg.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/push/get_lost_push_message", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void confirmConsumedLostPushMessageEndToEnd() {
        ConfirmConsumedLostPushMessageRequest req =
                ConfirmConsumedLostPushMessageRequest.builder().lastMessageId(176610L).build();
        ShopeeApiResponse<Void> resp =
                api().confirmConsumedLostPushMessage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());
        assertEquals("", resp.getError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/push/confirm_consumed_lost_push_message", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"last_message_id\":176610"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void setAppPushConfigRejectsMissingCallbackUrl() {
        assertThrows(IllegalArgumentException.class, () ->
                SetAppPushConfigRequest.builder()
                        .setPushConfigOn(Collections.<Integer>emptyList())
                        .setPushConfigOff(Collections.<Integer>emptyList())
                        .blockedShopIdList(Collections.<Long>emptyList())
                        .build());
    }

    @Test
    void setAppPushConfigRejectsOversizedBlockList() {
        List<Long> tooMany = new ArrayList<Long>();
        for (long i = 0; i < SetAppPushConfigRequest.MAX_BLOCKED_SHOP_COUNT + 1; i++) {
            tooMany.add(i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                SetAppPushConfigRequest.builder()
                        .callbackUrl("https://open.shopee.com/")
                        .setPushConfigOn(Collections.<Integer>emptyList())
                        .setPushConfigOff(Collections.<Integer>emptyList())
                        .blockedShopIdList(tooMany)
                        .build());
    }

    @Test
    void confirmConsumedRejectsMissingLastMessageId() {
        assertThrows(IllegalArgumentException.class,
                () -> ConfirmConsumedLostPushMessageRequest.builder().build());
    }
}