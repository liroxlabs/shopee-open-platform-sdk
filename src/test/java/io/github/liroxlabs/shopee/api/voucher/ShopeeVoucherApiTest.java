package io.github.liroxlabs.shopee.api.voucher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.voucher.model.request.AddVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.DeleteVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.EndVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.GetVoucherListRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.GetVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.UpdateVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.response.GetVoucherListResult;
import io.github.liroxlabs.shopee.api.voucher.model.response.GetVoucherResult;
import io.github.liroxlabs.shopee.api.voucher.model.response.VoucherIdResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the voucher module against a local {@link HttpServer}.
 */
class ShopeeVoucherApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    private static final String ADD_VOUCHER_OK =
            "{\"response\":{\"voucher_id\":123},\"request_id\":\"4e5d881ac1bc11ebba0dacde48001122\","
                    + "\"error\":\"\",\"message\":\"\"}";

    private static final String UPDATE_VOUCHER_OK =
            "{\"response\":{\"voucher_id\":123},\"request_id\":\"7d23ab68bf7b11eba385acde48001122\","
                    + "\"error\":\"\",\"message\":\"\"}";

    private static final String DELETE_VOUCHER_OK =
            "{\"response\":{\"voucher_id\":1104340665},"
                    + "\"request_id\":\"034f813abf5e11eb9c4eacde48001122\",\"error\":\"\",\"message\":\"\"}";

    private static final String END_VOUCHER_OK =
            "{\"response\":{\"voucher_id\":1104340665},"
                    + "\"request_id\":\"034f813abf5e11eb9c4eacde48001122\",\"error\":\"\",\"message\":\"\"}";

    private static final String GET_VOUCHER_OK =
            "{\"response\":{\"voucher_id\":123,\"voucher_code\":\"MKTSRWE\","
                    + "\"voucher_name\":\"test\",\"voucher_type\":1,\"reward_type\":1,"
                    + "\"usage_quantity\":1,\"current_usage\":0,\"start_time\":1622198847,"
                    + "\"end_time\":1622807247,\"is_admin\":false,\"voucher_purpose\":0,"
                    + "\"discount_amount\":12,\"cmt_voucher_status\":1,\"min_basket_price\":20,"
                    + "\"display_channel_list\":[],\"display_start_time\":162078900},"
                    + "\"request_id\":\"6737e37ec1b411ebb7fbacde48001122\",\"error\":\"\",\"message\":\"\"}";

    private static final String VOUCHER_LIST_OK =
            "{\"response\":{\"more\":true,\"voucher_list\":[{\"voucher_id\":395841407827968,"
                    + "\"voucher_code\":\"TESTTEST1\",\"voucher_name\":\"test voucher\","
                    + "\"voucher_type\":1,\"reward_type\":1,\"usage_quantity\":11,"
                    + "\"current_usage\":0,\"start_time\":1656647700,\"end_time\":1659243300,"
                    + "\"is_admin\":false,\"voucher_purpose\":0,\"discount_amount\":60,"
                    + "\"target_voucher\":0,\"display_start_time\":0},"
                    + "{\"voucher_id\":136496996696064,\"voucher_code\":\"SFP-136496996696064\","
                    + "\"voucher_name\":\"67657\",\"voucher_type\":1,\"reward_type\":3,"
                    + "\"usage_quantity\":4,\"current_usage\":0,\"start_time\":1626249840,"
                    + "\"end_time\":1627027500,\"is_admin\":false,\"voucher_purpose\":3,"
                    + "\"percentage\":5,\"target_voucher\":0,\"display_start_time\":0}]},"
                    + "\"request_id\":\"c926b49d489a143f415e7197adc9686b\",\"error\":\"\",\"message\":\"\"}";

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
        cannedBodies.put("/api/v2/voucher/add_voucher", ADD_VOUCHER_OK);
        cannedBodies.put("/api/v2/voucher/update_voucher", UPDATE_VOUCHER_OK);
        cannedBodies.put("/api/v2/voucher/delete_voucher", DELETE_VOUCHER_OK);
        cannedBodies.put("/api/v2/voucher/end_voucher", END_VOUCHER_OK);
        cannedBodies.put("/api/v2/voucher/get_voucher", GET_VOUCHER_OK);
        cannedBodies.put("/api/v2/voucher/get_voucher_list", VOUCHER_LIST_OK);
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
        assertTrue(q.get("timestamp") != null, "timestamp");
        assertTrue(q.get("sign") != null, "sign");
        return q;
    }

    @Test
    void getVoucherEndToEnd() {
        ShopeeApiResponse<GetVoucherResult> resp = new ShopeeVoucherApi(newClient())
                .getVoucher(GetVoucherRequest.builder().voucherId(123L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetVoucherResult data = resp.requireData();
        assertEquals(Long.valueOf(123L), data.getVoucherId());
        assertEquals("MKTSRWE", data.getVoucherCode());
        assertEquals("test", data.getVoucherName());
        assertEquals(Integer.valueOf(1), data.getVoucherType());
        assertEquals(Integer.valueOf(1), data.getRewardType());
        assertEquals(Integer.valueOf(1), data.getUsageQuantity());
        assertEquals(Integer.valueOf(0), data.getCurrentUsage());
        assertEquals(Long.valueOf(1622198847L), data.getStartTime());
        assertEquals(Long.valueOf(1622807247L), data.getEndTime());
        assertEquals(Boolean.FALSE, data.getIsAdmin());
        assertEquals(Double.valueOf(12.0), data.getDiscountAmount());
        assertEquals(Double.valueOf(20.0), data.getMinBasketPrice());
        assertEquals(Integer.valueOf(1), data.getCmtVoucherStatus());
        assertEquals(Long.valueOf(162078900L), data.getDisplayStartTime());
        assertTrue(data.getDisplayChannelList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("123", q.get("voucher_id"));
    }

    @Test
    void getVoucherListEndToEnd() {
        ShopeeApiResponse<GetVoucherListResult> resp = new ShopeeVoucherApi(newClient())
                .getVoucherList(GetVoucherListRequest.builder()
                        .status("all").pageNo(1).pageSize(100).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetVoucherListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(2, data.getVoucherList().size());
        GetVoucherListResult.VoucherEntry e0 = data.getVoucherList().get(0);
        assertEquals(Long.valueOf(395841407827968L), e0.getVoucherId());
        assertEquals("TESTTEST1", e0.getVoucherCode());
        assertEquals(Integer.valueOf(11), e0.getUsageQuantity());
        assertEquals(Double.valueOf(60.0), e0.getDiscountAmount());
        GetVoucherListResult.VoucherEntry e1 = data.getVoucherList().get(1);
        assertEquals("SFP-136496996696064", e1.getVoucherCode());
        assertEquals(Integer.valueOf(3), e1.getRewardType());
        assertEquals(Integer.valueOf(5), e1.getPercentage());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("all", q.get("status"));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
    }

    @Test
    void addVoucherEndToEnd() {
        AddVoucherRequest req = AddVoucherRequest.builder()
                .voucherName("testamount")
                .voucherCode("test")
                .startTime(1624719600L)
                .endTime(1624978800L)
                .voucherType(1)
                .rewardType(1)
                .usageQuantity(20000)
                .minBasketPrice(12.01)
                .discountAmount(1.55)
                .maxPrice(12.0)
                .displayChannelList(Collections.singletonList(1))
                .itemIdList(Arrays.asList(1223223L, 1223213L))
                .displayStartTime(162078900L)
                .build();
        ShopeeApiResponse<VoucherIdResult> resp = new ShopeeVoucherApi(newClient())
                .addVoucher(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(123L), resp.requireData().getVoucherId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/voucher/add_voucher", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.contains("application/json"), String.valueOf(c.contentType));
        assertTrue(c.body.contains("\"voucher_name\":\"testamount\""), c.body);
        assertTrue(c.body.contains("\"voucher_code\":\"test\""), c.body);
        assertTrue(c.body.contains("\"start_time\":1624719600"), c.body);
        assertTrue(c.body.contains("\"end_time\":1624978800"), c.body);
        assertTrue(c.body.contains("\"voucher_type\":1"), c.body);
        assertTrue(c.body.contains("\"reward_type\":1"), c.body);
        assertTrue(c.body.contains("\"usage_quantity\":20000"), c.body);
        assertTrue(c.body.contains("\"min_basket_price\":12.01"), c.body);
        assertTrue(c.body.contains("\"discount_amount\":1.55"), c.body);
        assertTrue(c.body.contains("\"max_price\":12.0"), c.body);
        assertTrue(c.body.contains("\"display_channel_list\":[1]"), c.body);
        assertTrue(c.body.contains("\"item_id_list\":[1223223,1223213]"), c.body);
    }

    @Test
    void updateVoucherEndToEnd() {
        UpdateVoucherRequest req = UpdateVoucherRequest.builder()
                .voucherId(123L)
                .voucherName("test")
                .startTime(1624327200L)
                .endTime(1632448798L)
                .usageQuantity(11)
                .minBasketPrice(1.0)
                .discountAmount(1.0)
                .percentage(11)
                .maxPrice(1.0)
                .displayChannelList(Arrays.asList(3, 4))
                .itemIdList(Arrays.asList(121331L, 12332323L))
                .displayStartTime(162078900L)
                .build();
        ShopeeApiResponse<VoucherIdResult> resp = new ShopeeVoucherApi(newClient())
                .updateVoucher(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(123L), resp.requireData().getVoucherId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/voucher/update_voucher", c.path);
        assertTrue(c.body.contains("\"voucher_id\":123"), c.body);
        assertTrue(c.body.contains("\"voucher_name\":\"test\""), c.body);
        assertTrue(c.body.contains("\"display_channel_list\":[3,4]"), c.body);
        assertTrue(c.body.contains("\"item_id_list\":[121331,12332323]"), c.body);
    }

    @Test
    void deleteVoucherEndToEnd() {
        ShopeeApiResponse<VoucherIdResult> resp = new ShopeeVoucherApi(newClient())
                .deleteVoucher(DeleteVoucherRequest.builder().voucherId(1104340665L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(1104340665L), resp.requireData().getVoucherId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/voucher/delete_voucher", c.path);
        assertTrue(c.body.contains("\"voucher_id\":1104340665"), c.body);
    }

    @Test
    void endVoucherEndToEnd() {
        ShopeeApiResponse<VoucherIdResult> resp = new ShopeeVoucherApi(newClient())
                .endVoucher(EndVoucherRequest.builder().voucherId(1104340665L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(1104340665L), resp.requireData().getVoucherId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/voucher/end_voucher", c.path);
        assertTrue(c.body.contains("\"voucher_id\":1104340665"), c.body);
    }

    @Test
    void voucherApiRejectsNullClient() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeVoucherApi(null));
    }
}