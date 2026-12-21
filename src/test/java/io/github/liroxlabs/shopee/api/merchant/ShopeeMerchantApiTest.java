package io.github.liroxlabs.shopee.api.merchant;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetMerchantPrepaidAccountListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetMerchantWarehouseListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetShopListByMerchantRequest;
import io.github.liroxlabs.shopee.api.merchant.model.request.GetWarehouseEligibleShopListRequest;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantInfoResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantPrepaidAccountListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetMerchantWarehouseListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetShopListByMerchantResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.GetWarehouseEligibleShopListResult;
import io.github.liroxlabs.shopee.api.merchant.model.response.WarehouseLocationEntry;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the merchant module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples.
 *
 * <p>The merchant endpoints are merchant scoped: the common parameters
 * carry a {@code merchant_id} instead of a {@code shop_id}.
 */
class ShopeeMerchantApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long MERCHANT_ID = 50001L;
    private static final String MERCHANT_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String GET_MERCHANT_INFO_OK =
            "{\"merchant_name\":\"CNSC Company 7\",\"is_cnsc\":true,"
                    + "\"request_id\":\"4022b2fcf376045bba533b504e02476a\","
                    + "\"auth_time\":1650624369,\"expire_time\":1682179199,"
                    + "\"merchant_currency\":\"CNY\",\"merchant_region\":\"CN\","
                    + "\"is_upgraded_cbsc\":true,\"error\":\"\","
                    + "\"message\":\"\"}";

    private static final String GET_SHOP_LIST_BY_MERCHANT_OK =
            "{\"request_id\":\"nGwxMqhTRqgbpfmNlbvgcTZEenLPmyyo\","
                    + "\"is_cnsc\":true,\"shop_list\":[{\"shop_id\":601306294}],"
                    + "\"more\":false}";

    private static final String GET_MERCHANT_WAREHOUSE_LOCATION_LIST_OK =
            "{\"error\":null,\"message\":null,"
                    + "\"request_id\":\"7131251eb8519f10dd18e03167a42d71\","
                    + "\"response\":[{\"location_id\":\"CNZ\","
                    + "\"warehouse_name\":\"warehouse1\"}]}";

    private static final String GET_MERCHANT_WAREHOUSE_LIST_OK =
            "{\"error\":null,\"message\":null,"
                    + "\"request_id\":\"9b73908eb0237c86670147a8883b7210\","
                    + "\"response\":{\"cursor\":{\"next_id\":null,"
                    + "\"page_size\":30,\"prev_id\":null},\"total_count\":12,"
                    + "\"warehouse_list\":["
                    + "{\"address\":{\"address\":\"Calle Becal, MZ28 LT23, test\","
                    + "\"address_name\":\"mx tester\",\"city\":\"Tlalpan\","
                    + "\"district\":\"Ciudad de M\u00e9xico\",\"region\":\"MX\","
                    + "\"state\":\"Ciudad de M\u00e9xico\","
                    + "\"town\":\"Lomas de Padierna\",\"zip_code\":\"14240\"},"
                    + "\"enterprise_info\":null,\"location_id\":\"MX1004MQZ\","
                    + "\"warehouse_id\":10001027,\"warehouse_name\":\"MX Warehouse 1\","
                    + "\"warehouse_region\":\"MX\",\"warehouse_type\":1},"
                    + "{\"address\":{\"address\":\"Rodovia Raposo Tavares, 001\","
                    + "\"address_name\":\"xinjian chen\",\"city\":\"Sorocaba\","
                    + "\"district\":\"Parque Reserva Fazenda Imperial\","
                    + "\"region\":\"BR\",\"state\":\"S\u00e3o Paulo\",\"town\":\"\","
                    + "\"zip_code\":\"18052775\"},"
                    + "\"enterprise_info\":{\"cnpj\":\"52069476000182\","
                    + "\"company_name\":\"J.filho Comercio Atacado e Var\","
                    + "\"is_freight_payer\":true,"
                    + "\"state_registration_number\":\"798873714116\"},"
                    + "\"location_id\":\"BR1004MQZ\",\"warehouse_id\":10001024,"
                    + "\"warehouse_name\":\"BR Warehouse 1\","
                    + "\"warehouse_region\":\"BR\",\"warehouse_type\":1},"
                    + "{\"address\":{\"address\":\"\u5357\u5c71\u8857\u9053\","
                    + "\"address_name\":\"yuangx\",\"city\":\"\u6df1\u5733\u5e02\","
                    + "\"district\":\"\u5357\u5c71\u533a\",\"region\":\"CN\","
                    + "\"state\":\"\u5e7f\u4e1c\u7701\",\"town\":\"\","
                    + "\"zip_code\":\"518000\"},\"enterprise_info\":null,"
                    + "\"location_id\":\"CNZ\",\"warehouse_id\":10001022,"
                    + "\"warehouse_name\":\"CN Warehouse\","
                    + "\"warehouse_region\":\"CN\",\"warehouse_type\":1}]}}";

    private static final String GET_WAREHOUSE_ELIGIBLE_SHOP_LIST_OK =
            "{\"error\":null,\"message\":null,"
                    + "\"request_id\":\"94bec7620823b3e78ed50fa6c8ec8381\","
                    + "\"response\":{\"cursor\":{\"next_id\":222859324,"
                    + "\"page_size\":4,\"prev_id\":null},\"shop_list\":["
                    + "{\"shop_id\":222859294,\"shop_name\":\"test_shop11\"},"
                    + "{\"shop_id\":222859295,\"shop_name\":\"test_shop12\"},"
                    + "{\"shop_id\":222859296,\"shop_name\":\"test_shop13\"},"
                    + "{\"shop_id\":222859324,\"shop_name\":\"test_shop14\"}]}}";

    private static final String GET_MERCHANT_PREPAID_ACCOUNT_LIST_OK =
            "{\"error\":\"\","
                    + "\"request_id\":\"77d031430cb946209c877fef646be9f5\","
                    + "\"response\":{\"list\":["
                    + "{\"prepaid_account_check_man\":\"\","
                    + "\"prepaid_account_courier_key\":\"jd\","
                    + "\"prepaid_account_courier_name\":\"\u4eac\u4e1c\u5feb\u9012\","
                    + "\"prepaid_account_id\":19,\"prepaid_account_is_default\":true,"
                    + "\"prepaid_account_partner_code\":\"\","
                    + "\"prepaid_account_partner_id\":\"020K3075414\","
                    + "\"prepaid_account_partner_name\":\"\","
                    + "\"prepaid_account_partner_net\":\"\"},"
                    + "{\"prepaid_account_check_man\":\"\","
                    + "\"prepaid_account_courier_key\":\"shunfeng\","
                    + "\"prepaid_account_courier_name\":\"\u987a\u4e30\uff08\u4e30\u5bc6\u9762\u5355\uff09\","
                    + "\"prepaid_account_id\":139,\"prepaid_account_is_default\":false,"
                    + "\"prepaid_account_partner_code\":\"qingqiang test\","
                    + "\"prepaid_account_partner_id\":\"qingqiang test\","
                    + "\"prepaid_account_partner_key\":\"***********est\","
                    + "\"prepaid_account_partner_name\":\"\","
                    + "\"prepaid_account_partner_net\":\"\","
                    + "\"prepaid_account_partner_secret\":\"***********est\"},"
                    + "{\"prepaid_account_check_man\":\"232323\","
                    + "\"prepaid_account_courier_key\":\"yundadiantongda\","
                    + "\"prepaid_account_courier_name\":\"\u97f3\u8fbe\u70b9\u901a\u8fbe\","
                    + "\"prepaid_account_id\":134,\"prepaid_account_is_default\":false,"
                    + "\"prepaid_account_partner_code\":\"\","
                    + "\"prepaid_account_partner_id\":\"\","
                    + "\"prepaid_account_partner_name\":\"\","
                    + "\"prepaid_account_partner_net\":\"2323\"}],"
                    + "\"more\":false,\"total\":8}}";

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
        cannedBodies.put("/api/v2/merchant/get_merchant_info",
                GET_MERCHANT_INFO_OK);
        cannedBodies.put("/api/v2/merchant/get_shop_list_by_merchant",
                GET_SHOP_LIST_BY_MERCHANT_OK);
        cannedBodies.put("/api/v2/merchant/get_merchant_warehouse_location_list",
                GET_MERCHANT_WAREHOUSE_LOCATION_LIST_OK);
        cannedBodies.put("/api/v2/merchant/get_merchant_warehouse_list",
                GET_MERCHANT_WAREHOUSE_LIST_OK);
        cannedBodies.put("/api/v2/merchant/get_warehouse_eligible_shop_list",
                GET_WAREHOUSE_ELIGIBLE_SHOP_LIST_OK);
        cannedBodies.put("/api/v2/merchant/get_merchant_prepaid_account_list",
                GET_MERCHANT_PREPAID_ACCOUNT_LIST_OK);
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

    private ShopeeMerchantApi api() {
        return new ShopeeMerchantApi(newClient());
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
        assertEquals(String.valueOf(MERCHANT_ID), q.get("merchant_id"));
        assertEquals(MERCHANT_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // endpoints
    // ------------------------------------------------------------------

    @Test
    void getMerchantInfoEndToEnd() {
        ShopeeApiResponse<GetMerchantInfoResult> resp =
                api().getMerchantInfo(MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetMerchantInfoResult data = resp.requireData();
        assertEquals("CNSC Company 7", data.getMerchantName());
        assertEquals(Long.valueOf(1650624369L), data.getAuthTime());
        assertEquals(Long.valueOf(1682179199L), data.getExpireTime());
        assertEquals("CNY", data.getMerchantCurrency());
        assertEquals("CN", data.getMerchantRegion());
        assertEquals(Boolean.TRUE, data.getIsUpgradedCbsc());
        assertEquals(Boolean.TRUE, data.getIsCnsc());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/merchant/get_merchant_info", c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getShopListByMerchantEndToEnd() {
        GetShopListByMerchantRequest req = GetShopListByMerchantRequest.builder()
                .pageNo(1)
                .pageSize(100)
                .build();
        ShopeeApiResponse<GetShopListByMerchantResult> resp =
                api().getShopListByMerchant(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopListByMerchantResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(Boolean.TRUE, data.getIsCnsc());
        assertEquals(1, data.getShopList().size());
        assertEquals(Long.valueOf(601306294L), data.getShopList().get(0).getShopId());
        assertNull(data.getShopList().get(0).getSipAffiShops());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
    }

    @Test
    void getMerchantWarehouseLocationListEndToEnd() {
        ShopeeApiResponse<List<WarehouseLocationEntry>> resp =
                api().getMerchantWarehouseLocationList(MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        List<WarehouseLocationEntry> data = resp.requireData();
        assertEquals(1, data.size());
        assertEquals("CNZ", data.get(0).getLocationId());
        assertEquals("warehouse1", data.get(0).getWarehouseName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/merchant/get_merchant_warehouse_location_list",
                c.path);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getMerchantWarehouseListEndToEnd() {
        DoubleSidedCursor cursor = new DoubleSidedCursor();
        cursor.setPageSize(30);

        GetMerchantWarehouseListRequest req =
                GetMerchantWarehouseListRequest.builder()
                        .warehouseType(1)
                        .cursor(cursor)
                        .build();
        ShopeeApiResponse<GetMerchantWarehouseListResult> resp =
                api().getMerchantWarehouseList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetMerchantWarehouseListResult data = resp.requireData();
        assertEquals(Integer.valueOf(12), data.getTotalCount());
        assertEquals(30, data.getCursor().getPageSize());
        assertNull(data.getCursor().getNextId());
        assertEquals(3, data.getWarehouseList().size());
        GetMerchantWarehouseListResult.WarehouseEntry mx =
                data.getWarehouseList().get(0);
        assertEquals(Long.valueOf(10001027L), mx.getWarehouseId());
        assertEquals("MX Warehouse 1", mx.getWarehouseName());
        assertEquals("Tlalpan", mx.getAddress().getCity());
        assertEquals("Ciudad de M\u00e9xico", mx.getAddress().getDistrict());
        assertNull(mx.getEnterpriseInfo());
        GetMerchantWarehouseListResult.WarehouseEntry br =
                data.getWarehouseList().get(1);
        assertEquals("52069476000182", br.getEnterpriseInfo().getCnpj());
        assertEquals(Boolean.TRUE, br.getEnterpriseInfo().getIsFreightPayer());
        assertEquals("\u5357\u5c71\u8857\u9053",
                data.getWarehouseList().get(2).getAddress().getAddress());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/merchant/get_merchant_warehouse_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"warehouse_type\":1"), c.body);
        assertTrue(c.body.contains("\"cursor\":{\"page_size\":30}"), c.body);
    }

    @Test
    void getWarehouseEligibleShopListEndToEnd() {
        DoubleSidedCursor cursor = new DoubleSidedCursor();
        cursor.setNextId(0L);
        cursor.setPageSize(4);

        GetWarehouseEligibleShopListRequest req =
                GetWarehouseEligibleShopListRequest.builder()
                        .warehouseId(100L)
                        .warehouseType(1)
                        .cursor(cursor)
                        .build();
        ShopeeApiResponse<GetWarehouseEligibleShopListResult> resp =
                api().getWarehouseEligibleShopList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetWarehouseEligibleShopListResult data = resp.requireData();
        assertEquals(4, data.getShopList().size());
        assertEquals(Long.valueOf(222859294L),
                data.getShopList().get(0).getShopId());
        assertEquals("test_shop11", data.getShopList().get(0).getShopName());
        assertEquals(Long.valueOf(222859324L), data.getCursor().getNextId());
        assertEquals(Integer.valueOf(4), data.getCursor().getPageSize());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/merchant/get_warehouse_eligible_shop_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"warehouse_id\":100"), c.body);
        assertTrue(c.body.contains("\"warehouse_type\":1"), c.body);
        assertTrue(c.body.contains("\"next_id\":0"), c.body);
        assertTrue(c.body.contains("\"page_size\":4"), c.body);
    }

    @Test
    void getMerchantPrepaidAccountListEndToEnd() {
        GetMerchantPrepaidAccountListRequest req =
                GetMerchantPrepaidAccountListRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .build();
        ShopeeApiResponse<GetMerchantPrepaidAccountListResult> resp =
                api().getMerchantPrepaidAccountList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetMerchantPrepaidAccountListResult data = resp.requireData();
        assertEquals(Integer.valueOf(8), data.getTotal());
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(3, data.getList().size());
        GetMerchantPrepaidAccountListResult.PrepaidAccountEntry jd =
                data.getList().get(0);
        assertEquals(Long.valueOf(19L), jd.getPrepaidAccountId());
        assertEquals("jd", jd.getPrepaidAccountCourierKey());
        assertEquals("\u4eac\u4e1c\u5feb\u9012", jd.getPrepaidAccountCourierName());
        assertEquals("020K3075414", jd.getPrepaidAccountPartnerId());
        assertEquals(Boolean.TRUE, jd.getPrepaidAccountIsDefault());
        assertNull(jd.getPrepaidAccountPartnerKey());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void getMerchantWarehouseListRejectsInvalidWarehouseType() {
        DoubleSidedCursor cursor = new DoubleSidedCursor();
        cursor.setPageSize(30);
        assertThrows(IllegalArgumentException.class, () ->
                GetMerchantWarehouseListRequest.builder()
                        .warehouseType(9)
                        .cursor(cursor)
                        .build());
    }

    @Test
    void getMerchantWarehouseListRejectsOversizedCursor() {
        DoubleSidedCursor cursor = new DoubleSidedCursor();
        cursor.setPageSize(31);
        assertThrows(IllegalArgumentException.class, () ->
                GetMerchantWarehouseListRequest.builder()
                        .warehouseType(1)
                        .cursor(cursor)
                        .build());
    }

    @Test
    void getWarehouseEligibleShopListRejectsMissingWarehouseId() {
        DoubleSidedCursor cursor = new DoubleSidedCursor();
        cursor.setPageSize(4);
        assertThrows(IllegalArgumentException.class, () ->
                GetWarehouseEligibleShopListRequest.builder()
                        .warehouseType(1)
                        .cursor(cursor)
                        .build());
    }

    @Test
    void getShopListByMerchantRejectsZeroPageSize() {
        assertThrows(IllegalArgumentException.class, () ->
                GetShopListByMerchantRequest.builder().pageNo(1).pageSize(0).build());
    }

    @Test
    void getMerchantPrepaidAccountListRejectsZeroPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetMerchantPrepaidAccountListRequest.builder()
                        .pageNo(0)
                        .pageSize(10)
                        .build());
    }
}