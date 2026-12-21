package io.github.liroxlabs.shopee.api.accounthealth;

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

import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetLateOrdersRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetListingsWithIssuesRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetMetricSourceDetailRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetPenaltyPointHistoryRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetPunishmentHistoryRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetLateOrdersResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetListingsWithIssuesResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetMetricSourceDetailResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetPenaltyPointHistoryResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetPunishmentHistoryResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetShopPerformanceResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the account health module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples.
 */
class ShopeeAccountHealthApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String GET_SHOP_PERFORMANCE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"086b7ce7cece47d2217cb4ffa0bd9f41\","
                    + "\"response\":{\"metric_list\":["
                    + "{\"current_period\":null,\"last_period\":null,"
                    + "\"metric_id\":3,\"metric_name\":\"non_fulfillment_rate\","
                    + "\"metric_type\":1,\"parent_metric_id\":0,"
                    + "\"target\":{\"comparator\":\"<\",\"value\":10},\"unit\":2},"
                    + "{\"current_period\":null,\"last_period\":null,"
                    + "\"metric_id\":42,\"metric_name\":\"cancellation_rate\","
                    + "\"metric_type\":1,\"parent_metric_id\":3,"
                    + "\"target\":{\"comparator\":\"<\",\"value\":5},\"unit\":2},"
                    + "{\"current_period\":null,\"last_period\":null,"
                    + "\"metric_id\":43,\"metric_name\":\"return_refund_rate\","
                    + "\"metric_type\":1,\"parent_metric_id\":3,"
                    + "\"target\":{\"comparator\":\"<\",\"value\":5},\"unit\":2},"
                    + "{\"current_period\":null,\"last_period\":null,"
                    + "\"metric_id\":22,\"metric_name\":\"shop_rating\","
                    + "\"metric_type\":3,\"parent_metric_id\":0,"
                    + "\"target\":{\"comparator\":\">=\",\"value\":4.5},\"unit\":1}],"
                    + "\"overall_performance\":{\"custom_service_failed\":1,"
                    + "\"fulfillment_failed\":0,\"listing_failed\":0,\"rating\":3}}}";

    private static final String GET_METRIC_SOURCE_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"09855e0f8a632a69e51e03d9d26d0f7c\","
                    + "\"response\":{\"lsr_order_list\":["
                    + "{\"actual_shipping_time\":1729741935,\"late_by_days\":2,"
                    + "\"order_sn\":\"220809NFJV4X01\","
                    + "\"shipping_deadline\":1729543934},"
                    + "{\"actual_shipping_time\":1729743050,\"late_by_days\":1,"
                    + "\"order_sn\":\"220809NFKJ2W9J\","
                    + "\"shipping_deadline\":1729631449}],"
                    + "\"metrics_id\":1,\"total_count\":13}}";

    private static final String GET_PENALTY_POINT_HISTORY_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32548a9975af4ea6b51bd3c01:01000278f354dc17:00000049413a0a7b\","
                    + "\"response\":{\"penalty_point_list\":["
                    + "{\"issue_time\":1728634527,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,"
                    + "\"reference_id\":764883879797459160,\"violation_type\":12},"
                    + "{\"issue_time\":1728633960,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,"
                    + "\"reference_id\":764881498321979246,\"violation_type\":3064},"
                    + "{\"issue_time\":1728633764,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,"
                    + "\"reference_id\":764880677236639231,\"violation_type\":13},"
                    + "{\"issue_time\":1728552596,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,"
                    + "\"reference_id\":764540236400165696,\"violation_type\":3072},"
                    + "{\"issue_time\":1728552398,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,"
                    + "\"reference_id\":764539404640322244,\"violation_type\":23},"
                    + "{\"issue_time\":1728552246,\"latest_point_num\":3,"
                    + "\"original_point_num\":3,"
                    + "\"reference_id\":764538765474529390,\"violation_type\":13},"
                    + "{\"issue_time\":1728489600,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,\"reference_id\":17286145180003722,"
                    + "\"violation_type\":24},"
                    + "{\"issue_time\":1728489600,\"latest_point_num\":1,"
                    + "\"original_point_num\":1,\"reference_id\":17286145690002512,"
                    + "\"violation_type\":24}],"
                    + "\"total_count\":8}}";

    private static final String GET_PUNISHMENT_HISTORY_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32548e92b41e998f5fdaaa601:0100028f2ced96f3:0000004e400ff9e3\","
                    + "\"response\":{\"punishment_list\":["
                    + "{\"end_time\":1731053730,\"issue_time\":1728634530,"
                    + "\"punishment_type\":1110,\"reason\":1110,"
                    + "\"reference_id\":764883890656512286,\"start_time\":1728634530},"
                    + "{\"end_time\":1731053161,\"issue_time\":1728633961,"
                    + "\"punishment_type\":602,\"reason\":3,"
                    + "\"reference_id\":764881502478534572,\"start_time\":1728633961},"
                    + "{\"end_time\":1731053161,\"issue_time\":1728633961,"
                    + "\"punishment_type\":108,\"reason\":3,"
                    + "\"reference_id\":764881502478534575,\"start_time\":1728633961},"
                    + "{\"end_time\":1731053161,\"issue_time\":1728633961,"
                    + "\"punishment_type\":107,\"reason\":3,"
                    + "\"reference_id\":764881502478534574,\"start_time\":1728633961},"
                    + "{\"end_time\":1730971452,\"issue_time\":1728552252,"
                    + "\"punishment_type\":1109,\"reason\":1109,"
                    + "\"reference_id\":764538790430638657,\"start_time\":1728552252}],"
                    + "\"total_count\":5}}";

    private static final String GET_LISTINGS_WITH_ISSUES_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32549047c2083b6f047624c01:0100020ab84cd22c:0000007ad1030734\","
                    + "\"response\":{\"listing_list\":["
                    + "{\"item_id\":100963774,\"reason\":1},"
                    + "{\"item_id\":100920076,\"reason\":2},"
                    + "{\"item_id\":100920056,\"reason\":3},"
                    + "{\"item_id\":100920055,\"reason\":4},"
                    + "{\"item_id\":100902880,\"reason\":5},"
                    + "{\"item_id\":100816024,\"reason\":6},"
                    + "{\"item_id\":100816023,\"reason\":7}],"
                    + "\"total_count\":7}}";

    private static final String GET_LATE_ORDERS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32549cec1ed79152920795b01:0100029e3921e1ec:000000f2bd9ada23\","
                    + "\"response\":{\"late_order_list\":["
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NFFEFF12\","
                    + "\"shipping_deadline\":1660211779},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NF5W9WT1\","
                    + "\"shipping_deadline\":1660297860},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NF57C0G7\","
                    + "\"shipping_deadline\":1660297837},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NF4HDXGV\","
                    + "\"shipping_deadline\":1660297814},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NEJN7FC3\","
                    + "\"shipping_deadline\":1660210813},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220809NDKMEGXD\","
                    + "\"shipping_deadline\":1660209773},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220728M3MWKHMF\","
                    + "\"shipping_deadline\":1659164718},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220728M3J8QMB9\","
                    + "\"shipping_deadline\":1659164629},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220728M3ER6JFB\","
                    + "\"shipping_deadline\":1659164512},"
                    + "{\"late_by_days\":1,\"order_sn\":\"220728M3ARD35J\","
                    + "\"shipping_deadline\":1659164377}],"
                    + "\"total_count\":19}}";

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
        cannedBodies.put("/api/v2/account_health/get_shop_performance",
                GET_SHOP_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/account_health/get_metric_source_detail",
                GET_METRIC_SOURCE_DETAIL_OK);
        cannedBodies.put("/api/v2/account_health/get_penalty_point_history",
                GET_PENALTY_POINT_HISTORY_OK);
        cannedBodies.put("/api/v2/account_health/get_punishment_history",
                GET_PUNISHMENT_HISTORY_OK);
        cannedBodies.put("/api/v2/account_health/get_listings_with_issues",
                GET_LISTINGS_WITH_ISSUES_OK);
        cannedBodies.put("/api/v2/account_health/get_late_orders", GET_LATE_ORDERS_OK);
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

    private ShopeeAccountHealthApi api() {
        return new ShopeeAccountHealthApi(newClient());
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
    void getShopPerformanceEndToEnd() {
        ShopeeApiResponse<GetShopPerformanceResult> resp =
                api().getShopPerformance(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopPerformanceResult data = resp.requireData();
        GetShopPerformanceResult.OverallPerformance overall =
                data.getOverallPerformance();
        assertEquals(Integer.valueOf(3), overall.getRating());
        assertEquals(Integer.valueOf(0), overall.getFulfillmentFailed());
        assertEquals(Integer.valueOf(0), overall.getListingFailed());
        assertEquals(Integer.valueOf(1), overall.getCustomServiceFailed());
        assertEquals(4, data.getMetricList().size());
        GetShopPerformanceResult.MetricEntry first = data.getMetricList().get(0);
        assertEquals(Long.valueOf(3L), first.getMetricId());
        assertEquals("non_fulfillment_rate", first.getMetricName());
        assertEquals(Integer.valueOf(1), first.getMetricType());
        assertNull(first.getCurrentPeriod());
        assertEquals("<", first.getTarget().getComparator());
        assertEquals(Double.valueOf(10.0), first.getTarget().getValue());
        GetShopPerformanceResult.MetricEntry last = data.getMetricList().get(3);
        assertEquals("shop_rating", last.getMetricName());
        assertEquals(Double.valueOf(4.5), last.getTarget().getValue());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/account_health/get_shop_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getMetricSourceDetailEndToEnd() {
        GetMetricSourceDetailRequest req = GetMetricSourceDetailRequest.builder()
                .metricId(1L)
                .pageNo(1)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetMetricSourceDetailResult> resp =
                api().getMetricSourceDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMetricSourceDetailResult data = resp.requireData();
        assertEquals(Long.valueOf(1L), data.getMetricsId());
        assertEquals(Integer.valueOf(13), data.getTotalCount());
        assertNull(data.getNfrOrderList());
        assertEquals(2, data.getLsrOrderList().size());
        GetMetricSourceDetailResult.LsrOrderEntry first =
                data.getLsrOrderList().get(0);
        assertEquals("220809NFJV4X01", first.getOrderSn());
        assertEquals(Long.valueOf(1729543934L), first.getShippingDeadline());
        assertEquals(Long.valueOf(1729741935L), first.getActualShippingTime());
        assertEquals(Long.valueOf(2L), first.getLateByDays());
        assertNull(first.getShippingChannel());
        assertNull(first.getDiagnosisScenario());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("metric_id"));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
    }

    @Test
    void getPenaltyPointHistoryEndToEnd() {
        GetPenaltyPointHistoryRequest req = GetPenaltyPointHistoryRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .violationType(5L)
                .build();
        ShopeeApiResponse<GetPenaltyPointHistoryResult> resp =
                api().getPenaltyPointHistory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPenaltyPointHistoryResult data = resp.requireData();
        assertEquals(Integer.valueOf(8), data.getTotalCount());
        assertEquals(8, data.getPenaltyPointList().size());
        GetPenaltyPointHistoryResult.PenaltyPointEntry first =
                data.getPenaltyPointList().get(0);
        assertEquals(Long.valueOf(1728634527L), first.getIssueTime());
        assertEquals(Integer.valueOf(1), first.getLatestPointNum());
        assertEquals(Integer.valueOf(1), first.getOriginalPointNum());
        assertEquals(Long.valueOf(764883879797459160L), first.getReferenceId());
        assertEquals(Integer.valueOf(12), first.getViolationType());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
        assertEquals("5", q.get("violation_type"));
    }

    @Test
    void getPunishmentHistoryEndToEnd() {
        GetPunishmentHistoryRequest req = GetPunishmentHistoryRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .punishmentStatus(1)
                .build();
        ShopeeApiResponse<GetPunishmentHistoryResult> resp =
                api().getPunishmentHistory(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPunishmentHistoryResult data = resp.requireData();
        assertEquals(Integer.valueOf(5), data.getTotalCount());
        assertEquals(5, data.getPunishmentList().size());
        GetPunishmentHistoryResult.PunishmentEntry first =
                data.getPunishmentList().get(0);
        assertEquals(Long.valueOf(1728634530L), first.getIssueTime());
        assertEquals(Long.valueOf(1728634530L), first.getStartTime());
        assertEquals(Long.valueOf(1731053730L), first.getEndTime());
        assertEquals(Integer.valueOf(1110), first.getPunishmentType());
        assertEquals(Integer.valueOf(1110), first.getReason());
        assertEquals(Long.valueOf(764883890656512286L), first.getReferenceId());
        assertNull(first.getListingLimit());
        assertNull(first.getOrderLimit());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
        assertEquals("1", q.get("punishment_status"));
    }

    @Test
    void getListingsWithIssuesEndToEnd() {
        GetListingsWithIssuesRequest req = GetListingsWithIssuesRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetListingsWithIssuesResult> resp =
                api().getListingsWithIssues(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetListingsWithIssuesResult data = resp.requireData();
        assertEquals(Integer.valueOf(7), data.getTotalCount());
        assertEquals(7, data.getListingList().size());
        assertEquals(Long.valueOf(100963774L),
                data.getListingList().get(0).getItemId());
        assertEquals(Integer.valueOf(1), data.getListingList().get(0).getReason());
        assertEquals(Integer.valueOf(7), data.getListingList().get(6).getReason());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
    }

    @Test
    void getLateOrdersEndToEnd() {
        GetLateOrdersRequest req = GetLateOrdersRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetLateOrdersResult> resp =
                api().getLateOrders(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetLateOrdersResult data = resp.requireData();
        assertEquals(Integer.valueOf(19), data.getTotalCount());
        assertEquals(10, data.getLateOrderList().size());
        GetLateOrdersResult.LateOrderEntry first = data.getLateOrderList().get(0);
        assertEquals("220809NFFEFF12", first.getOrderSn());
        assertEquals(Long.valueOf(1660211779L), first.getShippingDeadline());
        assertEquals(Integer.valueOf(1), first.getLateByDays());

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
    void getMetricSourceDetailRejectsInvalidMetricId() {
        assertThrows(IllegalArgumentException.class, () ->
                GetMetricSourceDetailRequest.builder()
                        .metricId(0L)
                        .pageNo(1)
                        .pageSize(10)
                        .build());
    }

    @Test
    void getPenaltyPointHistoryRejectsMissingViolationType() {
        assertThrows(IllegalArgumentException.class, () ->
                GetPenaltyPointHistoryRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .build());
    }

    @Test
    void getPunishmentHistoryRejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                GetPunishmentHistoryRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .punishmentStatus(3)
                        .build());
    }

    @Test
    void getListingsWithIssuesRejectsZeroPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetListingsWithIssuesRequest.builder().pageNo(0).pageSize(10).build());
    }

    @Test
    void getLateOrdersRejectsZeroPageSize() {
        assertThrows(IllegalArgumentException.class, () ->
                GetLateOrdersRequest.builder().pageNo(1).pageSize(0).build());
    }
}