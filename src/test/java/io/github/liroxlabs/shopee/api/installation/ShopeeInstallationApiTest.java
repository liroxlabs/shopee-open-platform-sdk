package io.github.liroxlabs.shopee.api.installation;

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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.installation.model.request.ReceiveInstallationOrderRequest;
import io.github.liroxlabs.shopee.api.installation.model.request.ValidateInstallationOtpCodeRequest;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the Installation (v2.installation.*) module
 * against a local {@link HttpServer}. Both endpoints are public
 * partner-level APIs: the query must carry only partner_id +
 * timestamp + sign, and the answer is a plain success envelope.
 */
class ShopeeInstallationApiTest {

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
        cannedBodies.put("/api/v2/installation/receive_installation_order",
                InstallationFixtures.RECEIVE_INSTALLATION_ORDER_OK);
        cannedBodies.put("/api/v2/installation/validate_installation_otp_code",
                InstallationFixtures.VALIDATE_INSTALLATION_OTP_CODE_OK);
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

    private ShopeeInstallationApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeInstallationApi(client);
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
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    /** Public endpoints must not leak any scope or token parameter. */
    private static void assertNoScopeParams(Map<String, String> q) {
        assertNull(q.get("shop_id"));
        assertNull(q.get("merchant_id"));
        assertNull(q.get("user_id"));
        assertNull(q.get("principal_id"));
        assertNull(q.get("access_token"));
    }

    // ------------------------------------------------------------------
    // e2e
    // ------------------------------------------------------------------

    @Test
    void receiveInstallationOrderEndToEnd() {
        ReceiveInstallationOrderRequest req = ReceiveInstallationOrderRequest.builder()
                .installationOrderId(59501429094404694L)
                .reason("")
                .build();
        ShopeeApiResponse<Void> resp = api().receiveInstallationOrder(req);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());
        assertEquals("80b43aec4bb30ae7444b06c8f8036c00", resp.getRequestId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/installation/receive_installation_order", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertNoScopeParams(q);
        assertEquals(3, q.size());
        assertTrue(c.body.contains("\"installation_order_id\":59501429094404694"));
        assertTrue(c.body.contains("\"reason\":\"\""));
    }

    @Test
    void validateInstallationOtpCodeEndToEnd() {
        ValidateInstallationOtpCodeRequest req = ValidateInstallationOtpCodeRequest.builder()
                .installationOrderId(59501429094404694L)
                .installationOtp("OTPABC")
                .build();
        ShopeeApiResponse<Void> resp = api().validateInstallationOtpCode(req);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/installation/validate_installation_otp_code", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertNoScopeParams(q);
        assertEquals(3, q.size());
        assertTrue(c.body.contains("\"installation_order_id\":59501429094404694"));
        assertTrue(c.body.contains("\"installation_otp\":\"OTPABC\""));
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void receiveRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> ReceiveInstallationOrderRequest.builder()
                        .reason("")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> ReceiveInstallationOrderRequest.builder()
                        .installationOrderId(1L)
                        .build());
        assertNotNull(ReceiveInstallationOrderRequest.builder()
                .installationOrderId(1L)
                .reason("")
                .build().toPayload());
    }

    @Test
    void otpRequestValidates() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidateInstallationOtpCodeRequest.builder()
                        .installationOtp("OTP")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> ValidateInstallationOtpCodeRequest.builder()
                        .installationOrderId(1L)
                        .installationOtp("")
                        .build());
        assertNotNull(ValidateInstallationOtpCodeRequest.builder()
                .installationOrderId(1L)
                .installationOtp("OTP")
                .build().toPayload());
    }
}