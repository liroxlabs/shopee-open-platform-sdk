package io.github.liroxlabs.shopee.api.shop;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.shop.model.request.GetAuthorisedResellerBrandRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.GetShopNotificationRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.GetWarehouseDetailRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.SetShopHolidayModeRequest;
import io.github.liroxlabs.shopee.api.shop.model.request.UpdateProfileRequest;
import io.github.liroxlabs.shopee.api.shop.model.response.GetAuthorisedResellerBrandResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetBrShopOnboardingInfoResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetProfileResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetShopHolidayModeResult;
import io.github.liroxlabs.shopee.api.shop.model.response.GetShopNotificationResult;
import io.github.liroxlabs.shopee.api.shop.model.response.SetShopHolidayModeResult;
import io.github.liroxlabs.shopee.api.shop.model.response.ShopInfoResult;
import io.github.liroxlabs.shopee.api.shop.model.response.UpdateProfileResult;
import io.github.liroxlabs.shopee.api.shop.model.response.WarehouseDetailEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the shop module against a local {@link HttpServer}:
 * verifies the exact wire shape (GET query params, JSON bodies) and the
 * response envelope variants of the module (standard {@code response}
 * wrapper, top-level flat payload, JSON array payload, cursor+data
 * top-level payload).
 */
class ShopeeShopApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String SHOP_INFO_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"e3e3e7f3314a5c09fbf56b4649990b01\","
                    + "\"auth_time\":1741944925,\"expire_time\":1773503999,\"shop_name\":\"mysipuat\","
                    + "\"region\":\"MY\",\"status\":\"NORMAL\",\"shop_fulfillment_flag\":\"Others\","
                    + "\"is_cb\":false,\"is_upgraded_cbsc\":false,\"merchant_id\":null,\"is_sip\":true,"
                    + "\"sip_affi_shops\":[],\"is_main_shop\":true,\"is_direct_shop\":false,"
                    + "\"linked_direct_shop_list\":[{\"direct_shop_id\":223009454,"
                    + "\"direct_shop_region\":\"SG\"}],\"linked_main_shop_id\":0}";

    private static final String PROFILE_OK =
            "{\"message\":\"\",\"request_id\":\"142b43ff8d9b7799a4fbcca440104167\","
                    + "\"response\":{\"shop_logo\":\"https://cf.shopee.sg/file/4d4f2e34c6d27cd3838a49a575f251bf\","
                    + "\"description\":\"shop description test\",\"shop_name\":\"OpenAPIChange\"},"
                    + "\"error\":\"\"}";

    private static final String UPDATE_PROFILE_OK =
            "{\"message\":\"\",\"request_id\":\"241cce8492e455f0babeadc939e4b3cb\","
                    + "\"response\":{},\"error\":\"\"}";

    private static final String WAREHOUSE_OK =
            "{\"request_id\":\"16488d76e337c606s5504f26\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":[{\"warehouse_id\":6,\"warehouse_name\":\"warehouse1\","
                    + "\"warehouse_type\":1,\"location_id\":\"IDZ\",\"address_id\":118454205,"
                    + "\"region\":\"ID\",\"state\":\"ACEH\",\"city\":\"KAB. ACEH UTARA\","
                    + "\"district\":\"Mato Grosso\",\"town\":\"Av Maria H A dos Santos\","
                    + "\"address\":\"Parque Sagrada Familia\",\"zipcode\":\"24379\","
                    + "\"state_code\":\"12345\",\"holiday_mode_state\":0}]}";

    private static final String NOTIFICATION_OK =
            "{\"cursor\":0,\"data\":{\"create_time\":0,\"content\":\"shop content\","
                    + "\"title\":\"shop title\",\"url\":\"https://seller.shopee.sg/test\"}}";

    private static final String RESSELLER_BRAND_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"b8b833d5a7284dfd80f3fe8b108a1a15\","
                    + "\"response\":{\"authorised_brand_list\":[{\"brand_id\":1,"
                    + "\"brand_name\":\"test brand 1\"},{\"brand_id\":2,"
                    + "\"brand_name\":\"test brand 2\"}],\"is_authorised_reseller\":true,"
                    + "\"more\":false,\"total_count\":2}}";

    private static final String BR_ONBOARDING_OK =
            "{\"response\":{\"billing_address\":{\"address\":\"api, str, \",\"city\":\"Barrac\\u00e3o\","
                    + "\"name\":\"\",\"neighborhood\":\"Operario\",\"phone\":\"\",\"state\":\"Rio Grande do Sul\","
                    + "\"zipcode\":\"95370000\"},\"cnae_main\":\"47.51-2-01\","
                    + "\"cnae_secondary\":\"[]\",\"cnpj_id\":\"55585487000103\","
                    + "\"legal_entity_name\":\"55.585.487 Luiz Felipe Santos Spanholi\","
                    + "\"mei_check\":\"1\",\"onboarding_passed\":true,\"onboarding_status\":7,"
                    + "\"state_registration\":\"8003688866\",\"submission_time\":1761559361,"
                    + "\"tax_id\":\"55585487000103\",\"tax_id_type\":2},"
                    + "\"request_id\":\"2e17701b64d646e293bfa53f1882d440\"}";

    private static final String HOLIDAY_GET_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"6745b892295d750abf83a29430510400\","
                    + "\"response\":{\"holiday_mode_on\":true,\"holiday_mode_mtime\":1763435974,"
                    + "\"holiday_mode_type\":1,\"holiday_mode_start_time\":1770883200,"
                    + "\"holiday_mode_end_time\":1773305999,"
                    + "\"holiday_mode_description\":\"Spring Festival\",\"debug_msg\":\"\"}}";

    private static final String HOLIDAY_SET_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"6745b892295d750abf83a29430510400\","
                    + "\"response\":{\"debug_msg\":\"\"}}";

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
        cannedBodies.put("/api/v2/shop/get_shop_info", SHOP_INFO_OK);
        cannedBodies.put("/api/v2/shop/get_profile", PROFILE_OK);
        cannedBodies.put("/api/v2/shop/update_profile", UPDATE_PROFILE_OK);
        cannedBodies.put("/api/v2/shop/get_warehouse_detail", WAREHOUSE_OK);
        cannedBodies.put("/api/v2/shop/get_shop_notification", NOTIFICATION_OK);
        cannedBodies.put("/api/v2/shop/get_authorised_reseller_brand", RESSELLER_BRAND_OK);
        cannedBodies.put("/api/v2/shop/get_br_shop_onboarding_info", BR_ONBOARDING_OK);
        cannedBodies.put("/api/v2/shop/get_shop_holiday_mode", HOLIDAY_GET_OK);
        cannedBodies.put("/api/v2/shop/set_shop_holiday_mode", HOLIDAY_SET_OK);
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(java.nio.charset.Charset.forName("UTF-8"));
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
    void getShopInfoEndToEnd() {
        // top-level flat payload (no response wrapper)
        ShopeeApiResponse<ShopInfoResult> resp = new ShopeeShopApi(newClient())
                .getShopInfo(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ShopInfoResult data = resp.requireData();
        assertNull(data.getMerchantId());
        assertEquals("mysipuat", data.getShopName());
        assertEquals("MY", data.getRegion());
        assertEquals("NORMAL", data.getStatus());
        assertEquals(Boolean.TRUE, data.getIsSip());
        assertEquals(Boolean.FALSE, data.getIsCb());
        assertEquals(Long.valueOf(1741944925L), data.getAuthTime());
        assertEquals(Long.valueOf(1773503999L), data.getExpireTime());
        assertEquals(Boolean.TRUE, data.getIsMainShop());
        assertEquals(1, data.getLinkedDirectShopList().size());
        assertEquals(Long.valueOf(223009454L),
                data.getLinkedDirectShopList().get(0).getDirectShopId());
        assertEquals("SG", data.getLinkedDirectShopList().get(0).getDirectShopRegion());
        assertEquals(Long.valueOf(0L), data.getLinkedMainShopId());
        assertTrue(data.getSipAffiShops().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/shop/get_shop_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getProfileEndToEnd() {
        ShopeeApiResponse<GetProfileResult> resp = new ShopeeShopApi(newClient())
                .getProfile(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetProfileResult data = resp.requireData();
        assertEquals("OpenAPIChange", data.getShopName());
        assertEquals("https://cf.shopee.sg/file/4d4f2e34c6d27cd3838a49a575f251bf",
                data.getShopLogo());
        assertEquals("shop description test", data.getDescription());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        commonParams(splitQuery(c.query));
    }

    @Test
    void updateProfileEndToEnd() {
        UpdateProfileRequest req = UpdateProfileRequest.builder()
                .shopName("Shopee 24h Offical Shop")
                .shopLogo("https://cf.shopee.sg/file/8424390be4677b0b3c37ce6499ce261a")
                .description("Welcome to our shop. All checp prices while good quality")
                .build();
        ShopeeApiResponse<UpdateProfileResult> resp = new ShopeeShopApi(newClient())
                .updateProfile(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        // the doc sample carries an empty response object
        UpdateProfileResult data = resp.getData();
        assertNotNull(data);
        assertEquals("", resp.getMessage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop/update_profile", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.contains("application/json"), String.valueOf(c.contentType));
        assertTrue(c.body.contains("\"shop_name\":\"Shopee 24h Offical Shop\""), c.body);
        assertTrue(c.body.contains("\"shop_logo\":\"https://cf.shopee.sg/file/"
                + "8424390be4677b0b3c37ce6499ce261a\""), c.body);
        assertTrue(c.body.contains("\"description\":\"Welcome to our shop."
                + " All checp prices while good quality\""), c.body);
    }

    @Test
    void getWarehouseDetailEndToEnd() {
        // the response field is a JSON array
        ShopeeApiResponse<List<WarehouseDetailEntry>> resp = new ShopeeShopApi(newClient())
                .getWarehouseDetail(GetWarehouseDetailRequest.builder()
                        .warehouseType(1).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<WarehouseDetailEntry> data = resp.requireData();
        assertEquals(1, data.size());
        WarehouseDetailEntry w = data.get(0);
        assertEquals(Long.valueOf(6L), w.getWarehouseId());
        assertEquals("warehouse1", w.getWarehouseName());
        assertEquals(Integer.valueOf(1), w.getWarehouseType());
        assertEquals("IDZ", w.getLocationId());
        assertEquals(Long.valueOf(118454205L), w.getAddressId());
        assertEquals("ACEH", w.getState());
        assertEquals("24379", w.getZipcode());
        assertEquals(Integer.valueOf(0), w.getHolidayModeState());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("warehouse_type"));
    }

    @Test
    void getShopNotificationEndToEnd() {
        // top-level cursor + data payload
        ShopeeApiResponse<GetShopNotificationResult> resp = new ShopeeShopApi(newClient())
                .getShopNotification(GetShopNotificationRequest.builder()
                        .cursor(0L).pageSize(5).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopNotificationResult data = resp.requireData();
        assertEquals(Long.valueOf(0L), data.getCursor());
        assertEquals("shop title", data.getData().getTitle());
        assertEquals("shop content", data.getData().getContent());
        assertEquals("https://seller.shopee.sg/test", data.getData().getUrl());
        assertEquals(Long.valueOf(0L), data.getData().getCreateTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("cursor"));
        assertEquals("5", q.get("page_size"));
    }

    @Test
    void getAuthorisedResellerBrandEndToEnd() {
        ShopeeApiResponse<GetAuthorisedResellerBrandResult> resp = new ShopeeShopApi(newClient())
                .getAuthorisedResellerBrand(GetAuthorisedResellerBrandRequest.builder()
                        .pageNo(1).pageSize(10).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAuthorisedResellerBrandResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getIsAuthorisedReseller());
        assertEquals(Long.valueOf(2L), data.getTotalCount());
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(2, data.getAuthorisedBrandList().size());
        assertEquals(Long.valueOf(2L),
                data.getAuthorisedBrandList().get(1).getBrandId());
        assertEquals("test brand 2", data.getAuthorisedBrandList().get(1).getBrandName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
    }

    @Test
    void getBrShopOnboardingInfoEndToEnd() {
        ShopeeApiResponse<GetBrShopOnboardingInfoResult> resp = new ShopeeShopApi(newClient())
                .getBrShopOnboardingInfo(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBrShopOnboardingInfoResult data = resp.requireData();
        assertEquals(Integer.valueOf(2), data.getTaxIdType());
        assertEquals("55585487000103", data.getCnpjId());
        assertEquals("55.585.487 Luiz Felipe Santos Spanholi", data.getLegalEntityName());
        assertEquals(Boolean.TRUE, data.getOnboardingPassed());
        assertEquals(Integer.valueOf(7), data.getOnboardingStatus());
        assertEquals(Long.valueOf(1761559361L), data.getSubmissionTime());
        assertEquals("Barrac\u00e3o", data.getBillingAddress().getCity());
        assertEquals("95370000", data.getBillingAddress().getZipcode());
        assertEquals("", data.getBillingAddress().getPhone());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getShopHolidayModeEndToEnd() {
        ShopeeApiResponse<GetShopHolidayModeResult> resp = new ShopeeShopApi(newClient())
                .getShopHolidayMode(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopHolidayModeResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getHolidayModeOn());
        assertEquals(Integer.valueOf(1), data.getHolidayModeType());
        assertEquals(Long.valueOf(1770883200L), data.getHolidayModeStartTime());
        assertEquals(Long.valueOf(1773305999L), data.getHolidayModeEndTime());
        assertEquals("Spring Festival", data.getHolidayModeDescription());
        assertEquals(Long.valueOf(1763435974L), data.getHolidayModeMtime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        commonParams(splitQuery(c.query));
    }

    @Test
    void setShopHolidayModeEndToEnd() {
        SetShopHolidayModeRequest req = SetShopHolidayModeRequest.builder()
                .holidayModeOn(true)
                .holidayModeType(1)
                .holidayModeStartTime(1770883200L)
                .holidayModeEndTime(1773305999L)
                .holidayModeDescription("Spring Festival")
                .build();
        ShopeeApiResponse<SetShopHolidayModeResult> resp = new ShopeeShopApi(newClient())
                .setShopHolidayMode(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("", resp.requireData().getDebugMsg());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/shop/set_shop_holiday_mode", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"holiday_mode_on\":true"), c.body);
        assertTrue(c.body.contains("\"holiday_mode_type\":1"), c.body);
        assertTrue(c.body.contains("\"holiday_mode_start_time\":1770883200"), c.body);
        assertTrue(c.body.contains("\"holiday_mode_end_time\":1773305999"), c.body);
        assertTrue(c.body.contains("\"holiday_mode_description\":\"Spring Festival\""), c.body);
    }

    @Test
    void shopApiRejectsNullClient() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeShopApi(null));
    }
}