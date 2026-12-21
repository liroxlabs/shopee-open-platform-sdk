package io.github.liroxlabs.shopee.api.firstmile;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.firstmile.model.request.BindCourierDeliveryFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.BindFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.CancelCourierDeliveryFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.FirstMileOrderEntry;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GenerateAndBindFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GenerateFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetChannelListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetCourierDeliveryChannelListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetCourierDeliveryDetailRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetCourierDeliveryTrackingNumberListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetCourierDeliveryWaybillRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetDetailRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetTrackingNumberListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetTransitWarehouseListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetUnbindOrderListRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetWaybillFilelinkRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.GetWaybillRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.UnbindFirstMileTrackingNumberAllRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.UnbindFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.response.BindCourierDeliveryFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.BindFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.CancelCourierDeliveryFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GenerateAndBindFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GenerateFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetChannelListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetCourierDeliveryChannelListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetCourierDeliveryDetailResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetCourierDeliveryTrackingNumberListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetCourierDeliveryWaybillResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.FirstMileDetailOrderEntry;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetDetailResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetTrackingNumberListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetTransitWarehouseListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetUnbindOrderListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetWaybillFilelinkResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.UnbindFirstMileTrackingNumberAllResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.UnbindFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the FirstMile (v2.first_mile.*) module against a
 * local {@link HttpServer}. Fixtures come from the official doc samples
 * in {@link FirstMileFixtures}.
 *
 * <p>{@code get_waybill} returns the binary waybill file instead of the
 * JSON envelope; the mock serves a fake PDF for it.
 */
class ShopeeFirstMileApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    private static final byte[] WAYBILL_BYTES =
            "%PDF-1.4 fake waybill content".getBytes(Charset.forName("UTF-8"));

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
    private final Map<String, byte[]> cannedBinary = new HashMap<String, byte[]>();
    private final Map<String, String> cannedContentTypes =
            new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/first_mile/bind_courier_delivery_first_mile_tracking_number",
                FirstMileFixtures.BIND_COURIER_DELIVERY_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/bind_first_mile_tracking_number",
                FirstMileFixtures.BIND_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/cancel_courier_delivery_first_mile_tracking_number",
                FirstMileFixtures.CANCEL_COURIER_DELIVERY_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/generate_and_bind_first_mile_tracking_number",
                FirstMileFixtures.GENERATE_AND_BIND_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/generate_first_mile_tracking_number",
                FirstMileFixtures.GENERATE_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/get_channel_list",
                FirstMileFixtures.GET_CHANNEL_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_courier_delivery_channel_list",
                FirstMileFixtures.GET_COURIER_DELIVERY_CHANNEL_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_courier_delivery_detail",
                FirstMileFixtures.GET_COURIER_DELIVERY_DETAIL_OK);
        cannedBodies.put("/api/v2/first_mile/get_courier_delivery_tracking_number_list",
                FirstMileFixtures.GET_COURIER_DELIVERY_TRACKING_NUMBER_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_courier_delivery_waybill",
                FirstMileFixtures.GET_COURIER_DELIVERY_WAYBILL_OK);
        cannedBodies.put("/api/v2/first_mile/get_detail",
                FirstMileFixtures.GET_DETAIL_OK);
        cannedBodies.put("/api/v2/first_mile/get_tracking_number_list",
                FirstMileFixtures.GET_TRACKING_NUMBER_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_transit_warehouse_list",
                FirstMileFixtures.GET_TRANSIT_WAREHOUSE_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_unbind_order_list",
                FirstMileFixtures.GET_UNBIND_ORDER_LIST_OK);
        cannedBodies.put("/api/v2/first_mile/get_waybill_filelink",
                FirstMileFixtures.GET_WAYBILL_FILELINK_OK);
        cannedBodies.put("/api/v2/first_mile/unbind_first_mile_tracking_number",
                FirstMileFixtures.UNBIND_FIRST_MILE_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/first_mile/unbind_first_mile_tracking_number_all",
                FirstMileFixtures.UNBIND_FIRST_MILE_TRACKING_NUMBER_ALL_OK);
        cannedBinary.put("/api/v2/first_mile/get_waybill", WAYBILL_BYTES);
        cannedContentTypes.put("/api/v2/first_mile/get_waybill", "application/pdf");
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp;
        String contentType;
        byte[] binary = cannedBinary.get(c.path);
        if (binary != null) {
            resp = binary;
            contentType = cannedContentTypes.get(c.path);
        } else {
            resp = cannedBodies.get(c.path).getBytes(Charset.forName("UTF-8"));
            contentType = "application/json";
        }
        if (contentType != null) {
            ex.getResponseHeaders().add("Content-Type", contentType);
        }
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

    private ShopeeFirstMileApi api() {
        return new ShopeeFirstMileApi(newClient());
    }

    private ShopeeFirstMileApi registryApi() {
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
        return new ShopeeFirstMileApi(client);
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
    // unbind order list & detail
    // ------------------------------------------------------------------

    @Test
    void getUnbindOrderListEndToEnd() {
        GetUnbindOrderListRequest req = GetUnbindOrderListRequest.builder()
                .pageSize(10)
                .responseOptionalFields("logistics_status,package_number")
                .build();
        ShopeeApiResponse<GetUnbindOrderListResult> resp =
                api().getUnbindOrderList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetUnbindOrderListResult data = resp.requireData();
        assertFalse(data.getMore());
        assertEquals("", data.getNextCursor());
        assertEquals(1, data.getOrderList().size());
        GetUnbindOrderListResult.UnbindOrderEntry order = data.getOrderList().get(0);
        assertEquals("201224EM1FMFG1", order.getOrderSn());
        assertEquals("91238191238123", order.getPackageNumber());
        assertEquals("LOGISTICS_PICKUP_DONE", order.getLogisticsStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_unbind_order_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("10", q.get("page_size"));
        assertEquals("logistics_status,package_number", q.get("response_optional_fields"));
        assertEquals(7, q.size());
    }

    @Test
    void getDetailEndToEnd() {
        GetDetailRequest req = GetDetailRequest.builder()
                .firstMileTrackingNumber("CNF731738838434210105")
                .build();
        ShopeeApiResponse<GetDetailResult> resp =
                api().getDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetDetailResult data = resp.requireData();
        assertEquals("CNF731738838434210105", data.getFirstMileTrackingNumber());
        assertEquals("pickup", data.getShipmentMethod());
        assertEquals(Integer.valueOf(813), data.getLogisticsChannelId());
        assertEquals("PICKED_UP", data.getStatus());
        assertEquals("2020-05-19", data.getDeclareDate());
        assertFalse(data.getMore());
        assertEquals(1, data.getOrderList().size());
        FirstMileDetailOrderEntry order = data.getOrderList().get(0);
        assertEquals("20012328KKGVR0", order.getOrderSn());
        assertEquals("TW211342705212345", order.getSlsTrackingNumber());
        assertFalse(order.getPickUpDone());
        assertFalse(order.getArrivedTransitWarehouse());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("CNF731738838434210105", q.get("first_mile_tracking_number"));
        assertEquals(6, q.size());
    }

    // ------------------------------------------------------------------
    // generate & bind
    // ------------------------------------------------------------------

    @Test
    void generateFirstMileTrackingNumberEndToEnd() {
        GenerateFirstMileTrackingNumberRequest req = GenerateFirstMileTrackingNumberRequest.builder()
                .declareDate("2025-11-20")
                .quantity(2)
                .build();
        ShopeeApiResponse<GenerateFirstMileTrackingNumberResult> resp =
                api().generateFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GenerateFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals(Collections.singletonList("CNF487059659800210120"),
                data.getFirstMileTrackingNumberList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/generate_first_mile_tracking_number", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"declare_date\":\"2025-11-20\""));
        assertTrue(c.body.contains("\"quantity\":2"));
    }

    @Test
    void bindFirstMileTrackingNumberEndToEnd() {
        BindFirstMileTrackingNumberRequest req = BindFirstMileTrackingNumberRequest.builder()
                .firstMileTrackingNumber("CNF081531393648221122")
                .shipmentMethod("pickup")
                .region("cn")
                .logisticsChannelId(813)
                .weight(0.5D)
                .orderList(Arrays.asList(
                        new FirstMileOrderEntry("221120K01C37DU", "OFG1156498731071468")))
                .build();
        ShopeeApiResponse<BindFirstMileTrackingNumberResult> resp =
                api().bindFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BindFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals("CNF081531393648221122", data.getFirstMileTrackingNumber());
        assertEquals(14, data.getOrderList().size());
        assertEquals("221120K01C37DU", data.getOrderList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/bind_first_mile_tracking_number", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"first_mile_tracking_number\":\"CNF081531393648221122\""));
        assertTrue(c.body.contains("\"shipment_method\":\"pickup\""));
        assertTrue(c.body.contains("\"region\":\"cn\""));
        assertTrue(c.body.contains("\"logistics_channel_id\":813"));
        assertTrue(c.body.contains("\"weight\":0.5"));
        assertTrue(c.body.contains("\"order_sn\":\"221120K01C37DU\""));
    }

    @Test
    void unbindFirstMileTrackingNumberEndToEnd() {
        UnbindFirstMileTrackingNumberRequest req = UnbindFirstMileTrackingNumberRequest.builder()
                .firstMileTrackingNumber("CNF918114805245200519")
                .orderList(Arrays.asList(new FirstMileOrderEntry("2004239MRBBFPJ", null)))
                .build();
        ShopeeApiResponse<UnbindFirstMileTrackingNumberResult> resp =
                api().unbindFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("", resp.getWarning());
        UnbindFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals("CNF918114805245200519", data.getFirstMileTrackingNumber());
        assertEquals(2, data.getOrderList().size());
        assertEquals("2004239MRBBFPJ", data.getOrderList().get(0).getOrderSn());
        assertEquals("firstmile.invalid_order_status",
                data.getOrderList().get(0).getFailError());
        assertEquals("The status of order(order_sn: 2004239MRBBFPJ) is invalid.",
                data.getOrderList().get(0).getFailMessage());
        assertEquals("error_network", data.getOrderList().get(1).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/unbind_first_mile_tracking_number", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"first_mile_tracking_number\":\"CNF918114805245200519\""));
        assertTrue(c.body.contains("\"order_sn\":\"2004239MRBBFPJ\""));
    }

    // ------------------------------------------------------------------
    // tracking numbers & waybills
    // ------------------------------------------------------------------

    @Test
    void getTrackingNumberListEndToEnd() {
        GetTrackingNumberListRequest req = GetTrackingNumberListRequest.builder()
                .fromDate("2020-01-05")
                .toDate("2020-01-09")
                .build();
        ShopeeApiResponse<GetTrackingNumberListResult> resp =
                api().getTrackingNumberList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetTrackingNumberListResult data = resp.requireData();
        assertEquals("CNF029419739732200105",
                data.getFirstMileTrackingNumberList().get(0).getFirstMileTrackingNumber());
        assertEquals("INIT", data.getFirstMileTrackingNumberList().get(0).getStatus());
        assertEquals("2020-01-05",
                data.getFirstMileTrackingNumberList().get(0).getDeclareDate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_tracking_number_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2020-01-05", q.get("from_date"));
        assertEquals("2020-01-09", q.get("to_date"));
        assertEquals(7, q.size());
    }

    @Test
    void getWaybillEndToEnd() {
        byte[] bytes = api().getWaybill(GetWaybillRequest.builder()
                .firstMileTrackingNumberList(Arrays.asList("CNF731738838434210105"))
                .build(), SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(WAYBILL_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/get_waybill", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"first_mile_tracking_number_list\""));
        assertTrue(c.body.contains("CNF731738838434210105"));
    }

    @Test
    void getWaybillAsResponseExposesContentType() {
        BinaryHttpResponse resp = api().getWaybillAsResponse(GetWaybillRequest.builder()
                .firstMileTrackingNumberList(Arrays.asList("CNF731738838434210105"))
                .build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.is2xx());
        assertEquals("application/pdf", resp.getContentType());
        assertArrayEquals(WAYBILL_BYTES, resp.getBodyBytes());
    }

    @Test
    void getWaybillFilelinkEndToEnd() {
        GetWaybillFilelinkResult data = api().getWaybillFilelink(GetWaybillFilelinkRequest.builder()
                .firstMileTrackingNumberList(Arrays.asList("CNF731738838434210105"))
                .build(), SHOP_ID, SHOP_TOKEN).requireData();

        assertEquals("https://sfile-origin.sp-cdn.susercontent.com/sd-sg-1/"
                + "global-0001_4325667--normal_pdf_shipping_label.pdf", data.getFileLink());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/get_waybill_filelink", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"first_mile_tracking_number_list\""));
    }

    // ------------------------------------------------------------------
    // channels & warehouses
    // ------------------------------------------------------------------

    @Test
    void getChannelListEndToEnd() {
        GetChannelListResult data = api().getChannelList(GetChannelListRequest.builder()
                .region("cn")
                .build(), SHOP_ID, SHOP_TOKEN).requireData();

        assertEquals(5, data.getLogisticsChannelList().size());
        GetChannelListResult.ChannelEntry first = data.getLogisticsChannelList().get(0);
        assertEquals(Integer.valueOf(1), first.getLogisticsChannelId());
        assertEquals("金岸物流", first.getLogisticsChannelName());
        assertEquals("dropoff", first.getShipmentMethod());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_channel_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("cn", q.get("region"));
        assertEquals(6, q.size());
    }

    @Test
    void getCourierDeliveryChannelListEndToEnd() {
        GetCourierDeliveryChannelListResult data =
                api().getCourierDeliveryChannelList(GetCourierDeliveryChannelListRequest.builder()
                        .region("cn")
                        .build(), SHOP_ID, SHOP_TOKEN).requireData();

        assertEquals(1, data.getLogisticsChannelList().size());
        GetCourierDeliveryChannelListResult.ChannelEntry first =
                data.getLogisticsChannelList().get(0);
        assertEquals(Long.valueOf(1010003L), first.getLogisticsProductId());
        assertEquals("kuaidi100 to C", first.getLogisticsProductName());
        GetCourierDeliveryChannelListResult.ChannelEntry.CourierEntry courier =
                first.getCourierList().get(0);
        assertEquals("LCN80001", courier.getCourierServiceId());
        assertEquals("JD", courier.getCourierCode());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_courier_delivery_channel_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("cn", q.get("region"));
        assertEquals(6, q.size());
    }

    @Test
    void getTransitWarehouseListEndToEnd() {
        GetTransitWarehouseListResult data =
                api().getTransitWarehouseList(GetTransitWarehouseListRequest.builder()
                        .region("cn")
                        .build(), SHOP_ID, SHOP_TOKEN).requireData();

        assertEquals("ECP03", data.getTransitWarehouseList().get(0).getWarehouseId());
        assertEquals("Shopee Quanzhou Transit Warehouse",
                data.getTransitWarehouseList().get(0).getWarehouseNameEn());
        assertEquals(Integer.valueOf(0),
                data.getTransitWarehouseList().get(0).getWarehouseType());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_transit_warehouse_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("cn", q.get("region"));
        assertEquals(6, q.size());
    }

    // ------------------------------------------------------------------
    // courier delivery
    // ------------------------------------------------------------------

    @Test
    void generateAndBindFirstMileTrackingNumberEndToEnd() {
        GenerateAndBindFirstMileTrackingNumberRequest req =
                GenerateAndBindFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("courier_delivery")
                        .region("cn")
                        .orderList(Arrays.asList(new FirstMileOrderEntry("2410106R7TSAJR", null)))
                        .courierDeliveryInfo(new GenerateAndBindFirstMileTrackingNumberRequest
                                .CourierDeliveryInfoEntry(12345L, "ECP03", 1010003L, 67890L,
                                        "LCN80001"))
                        .build();
        ShopeeApiResponse<GenerateAndBindFirstMileTrackingNumberResult> resp =
                api().generateAndBindFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GenerateAndBindFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals("DCN247547439397PU", data.getBindingId());
        assertEquals(1, data.getSuccessList().size());
        assertEquals("2410106R7TSAJR", data.getSuccessList().get(0).getOrderSn());
        assertTrue(data.getFailList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/generate_and_bind_first_mile_tracking_number", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipment_method\":\"courier_delivery\""));
        assertTrue(c.body.contains("\"address_id\":12345"));
        assertTrue(c.body.contains("\"warehouse_id\":\"ECP03\""));
        assertTrue(c.body.contains("\"logistics_product_id\":1010003"));
        assertTrue(c.body.contains("\"prepaid_account_id\":67890"));
        assertTrue(c.body.contains("\"courier_service_id\":\"LCN80001\""));
    }

    @Test
    void bindCourierDeliveryFirstMileTrackingNumberEndToEnd() {
        BindCourierDeliveryFirstMileTrackingNumberRequest req =
                BindCourierDeliveryFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("courier_delivery")
                        .bindingId("DCN247547439397PU")
                        .orderList(Arrays.asList(new FirstMileOrderEntry("2410106R7DE3BX", null)))
                        .build();
        ShopeeApiResponse<BindCourierDeliveryFirstMileTrackingNumberResult> resp =
                api().bindCourierDeliveryFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BindCourierDeliveryFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals("DCN247547439397PU", data.getBindingId());
        assertEquals("2410106R7DE3BX", data.getSuccessList().get(0).getOrderSn());
        assertEquals("2004239MRBBFPJ", data.getFailList().get(0).getOrderSn());
        assertEquals("firstmile.invalid_order_status",
                data.getFailList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/bind_courier_delivery_first_mile_tracking_number",
                c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"binding_id\":\"DCN247547439397PU\""));
    }

    @Test
    void unbindFirstMileTrackingNumberAllEndToEnd() {
        UnbindFirstMileTrackingNumberAllRequest req = UnbindFirstMileTrackingNumberAllRequest.builder()
                .orderList(Arrays.asList(new FirstMileOrderEntry("2410215AMTPJ2N", null)))
                .build();
        ShopeeApiResponse<UnbindFirstMileTrackingNumberAllResult> resp =
                api().unbindFirstMileTrackingNumberAll(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UnbindFirstMileTrackingNumberAllResult data = resp.requireData();
        UnbindFirstMileTrackingNumberAllResult.SuccessEntry success =
                data.getSuccessList().get(0);
        assertEquals("2410215AMTPJ2N", success.getOrderSn());
        assertEquals("DCN240065737910MU", success.getBindingId());
        assertEquals("", success.getFirstMileTrackingNumber());
        assertEquals("241023AX7W8DMY", data.getFailList().get(0).getOrderSn());
        assertEquals("firstmile.order_not_exist", data.getFailList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/unbind_first_mile_tracking_number_all", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"2410215AMTPJ2N\""));
    }

    @Test
    void getCourierDeliveryDetailEndToEnd() {
        GetCourierDeliveryDetailRequest req = GetCourierDeliveryDetailRequest.builder()
                .bindingId("DCN249237197572VU")
                .build();
        ShopeeApiResponse<GetCourierDeliveryDetailResult> resp =
                api().getCourierDeliveryDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCourierDeliveryDetailResult data = resp.requireData();
        assertEquals("DCN249237197572VU", data.getBindingId());
        assertEquals("ZJS1729224232", data.getFirstMileTrackingNumber());
        assertEquals("ORDER_RECEIVED", data.getStatus());
        assertEquals("2024-10-18", data.getDeclareDate());
        assertFalse(data.getMore());
        assertEquals(2, data.getOrderList().size());
        assertEquals("2410106R6X5Q85", data.getOrderList().get(0).getOrderSn());
        assertEquals("SG246207786489JU", data.getOrderList().get(0).getSlsTrackingNumber());
        assertFalse(data.getOrderList().get(0).getPickUpDone());
        assertFalse(data.getOrderList().get(0).getArrivedTransitWarehouse());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/first_mile/get_courier_delivery_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("DCN249237197572VU", q.get("binding_id"));
        assertEquals(6, q.size());
    }

    @Test
    void getCourierDeliveryWaybillEndToEnd() {
        GetCourierDeliveryWaybillRequest req = GetCourierDeliveryWaybillRequest.builder()
                .bindingIdList(Arrays.asList("DCN248699144540RU"))
                .build();
        ShopeeApiResponse<GetCourierDeliveryWaybillResult> resp =
                api().getCourierDeliveryWaybill(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCourierDeliveryWaybillResult data = resp.requireData();
        GetCourierDeliveryWaybillResult.WaybillEntry waybill = data.getWaybillList().get(0);
        assertEquals("DCN248699144540RU", waybill.getBindingId());
        assertEquals("http://api.kuaidi100.com/label/getImage/20240620/"
                + "AE6449DBB3FF4E7F80A36EA1A0DF17E2", waybill.getShippingLabelUrl());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/get_courier_delivery_waybill", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"binding_id_list\""));
        assertTrue(c.body.contains("DCN248699144540RU"));
    }

    @Test
    void getCourierDeliveryTrackingNumberListEndToEnd() {
        GetCourierDeliveryTrackingNumberListRequest req =
                GetCourierDeliveryTrackingNumberListRequest.builder()
                        .fromDate("2024-10-21")
                        .toDate("2024-10-23")
                        .timeRangeType("create_time")
                        .build();
        ShopeeApiResponse<GetCourierDeliveryTrackingNumberListResult> resp =
                api().getCourierDeliveryTrackingNumberList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCourierDeliveryTrackingNumberListResult data = resp.requireData();
        assertFalse(data.getMore());
        assertEquals("", data.getNextCursor());
        GetCourierDeliveryTrackingNumberListResult.TrackingNumberEntry first =
                data.getTrackingNumberList().get(0);
        assertEquals("DCN240065737910MU", first.getBindingId());
        assertEquals("", first.getFirstMileTrackingNumber());
        assertEquals("NOT_AVAILABLE", first.getStatus());
        assertEquals("2024-10-23", first.getDeclareDate());
        assertNull(first.getReason());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/get_courier_delivery_tracking_number_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"from_date\":\"2024-10-21\""));
        assertTrue(c.body.contains("\"to_date\":\"2024-10-23\""));
        assertTrue(c.body.contains("\"time_range_type\":\"create_time\""));
    }

    @Test
    void cancelCourierDeliveryFirstMileTrackingNumberEndToEnd() {
        CancelCourierDeliveryFirstMileTrackingNumberRequest req =
                CancelCourierDeliveryFirstMileTrackingNumberRequest.builder()
                        .bindingId("DCN247547439397PU")
                        .build();
        ShopeeApiResponse<CancelCourierDeliveryFirstMileTrackingNumberResult> resp =
                api().cancelCourierDeliveryFirstMileTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CancelCourierDeliveryFirstMileTrackingNumberResult data = resp.requireData();
        assertEquals("-", data.getBindingId());
        assertEquals(1, data.getUnbindedOrderList().size());
        assertEquals("-", data.getUnbindedOrderList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/first_mile/cancel_courier_delivery_first_mile_tracking_number",
                c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"binding_id\":\"DCN247547439397PU\""));
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void shopOverloadResolvesFromRegistry() {
        GetUnbindOrderListResult data = registryApi().getUnbindOrderList(
                GetUnbindOrderListRequest.builder().build(), SHOP_ID).requireData();

        assertEquals("201224EM1FMFG1", data.getOrderList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        GetUnbindOrderListResult data = registryApi().getUnbindOrderList(
                GetUnbindOrderListRequest.builder().build(), "main").requireData();

        assertEquals("201224EM1FMFG1", data.getOrderList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        GetUnbindOrderListRequest req = GetUnbindOrderListRequest.builder().build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getUnbindOrderList(req, "ghost"));
        assertTrue(e.getMessage().contains("ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void getDetailRequiresTrackingNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> GetDetailRequest.builder().build());
    }

    @Test
    void generateRejectsInvalidDeclareDate() {
        assertThrows(IllegalArgumentException.class,
                () -> GenerateFirstMileTrackingNumberRequest.builder()
                        .declareDate("2025/11/20")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GenerateFirstMileTrackingNumberRequest.builder()
                        .declareDate("2025-11-20")
                        .quantity(21)
                        .build());
    }

    @Test
    void bindValidatesRequiredFields() {
        BindFirstMileTrackingNumberRequest.Builder b =
                BindFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("pickup")
                        .region("cn")
                        .logisticsChannelId(1)
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)));
        assertThrows(IllegalArgumentException.class, b::build);
        BindFirstMileTrackingNumberRequest.Builder b2 =
                BindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .shipmentMethod("pickup")
                        .logisticsChannelId(1)
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)));
        assertThrows(IllegalArgumentException.class, b2::build);
        BindFirstMileTrackingNumberRequest.Builder b2ok =
                BindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .shipmentMethod("pickup")
                        .region("cn")
                        .logisticsChannelId(1)
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)));
        assertNotNull(b2ok.build());
        BindFirstMileTrackingNumberRequest.Builder b3 =
                BindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .shipmentMethod("self")
                        .region("cn")
                        .logisticsChannelId(1)
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)));
        assertThrows(IllegalArgumentException.class, b3::build);
    }

    @Test
    void orderListValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> UnbindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .orderList(Collections.emptyList())
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UnbindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .orderList(Arrays.asList(new FirstMileOrderEntry(null, null)))
                        .build());
        List<FirstMileOrderEntry> tooMany = new ArrayList<FirstMileOrderEntry>();
        for (int i = 0; i < 51; i++) {
            tooMany.add(new FirstMileOrderEntry("SN" + i, null));
        }
        assertThrows(IllegalArgumentException.class,
                () -> UnbindFirstMileTrackingNumberRequest.builder()
                        .firstMileTrackingNumber("CNF001")
                        .orderList(tooMany)
                        .build());
    }

    @Test
    void waybillRejectsTooManyTrackingNumbers() {
        List<String> tooMany = new ArrayList<String>();
        for (int i = 0; i < 51; i++) {
            tooMany.add("CNF001" + i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetWaybillRequest.builder()
                        .firstMileTrackingNumberList(tooMany)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetWaybillRequest.builder()
                        .firstMileTrackingNumberList(Collections.emptyList())
                        .build());
    }

    @Test
    void generateAndBindValidatesCourierDeliveryInfo() {
        GenerateAndBindFirstMileTrackingNumberRequest.Builder b =
                GenerateAndBindFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("pickup")
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)))
                        .courierDeliveryInfo(new GenerateAndBindFirstMileTrackingNumberRequest
                                .CourierDeliveryInfoEntry(1L, "ECP03", 1010003L, 2L, "LCN80001"));
        assertThrows(IllegalArgumentException.class, b::build);
        GenerateAndBindFirstMileTrackingNumberRequest.Builder b2 =
                GenerateAndBindFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("courier_delivery")
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)));
        assertThrows(IllegalArgumentException.class, b2::build);
        GenerateAndBindFirstMileTrackingNumberRequest.Builder b3 =
                GenerateAndBindFirstMileTrackingNumberRequest.builder()
                        .shipmentMethod("courier_delivery")
                        .orderList(Arrays.asList(new FirstMileOrderEntry("SN1", null)))
                        .courierDeliveryInfo(new GenerateAndBindFirstMileTrackingNumberRequest
                                .CourierDeliveryInfoEntry(null, "ECP03", 1010003L, 2L,
                                        "LCN80001"));
        assertThrows(IllegalArgumentException.class, b3::build);
    }

    @Test
    void courierDeliveryTrackingNumberListRequiresRange() {
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryTrackingNumberListRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryTrackingNumberListRequest.builder()
                        .fromDate("2024-10-21")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryTrackingNumberListRequest.builder()
                        .fromTimestamp(1L)
                        .toTimestamp(0L)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryTrackingNumberListRequest.builder()
                        .fromDate("2024-10-21")
                        .toDate("2024-10-23")
                        .timeRangeType("wrong")
                        .build());
    }

    @Test
    void cancelAndChannelsValidate() {
        assertThrows(IllegalArgumentException.class,
                () -> CancelCourierDeliveryFirstMileTrackingNumberRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetChannelListRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetChannelListRequest.builder().region("sg").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryChannelListRequest.builder().region("kr").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetTransitWarehouseListRequest.builder()
                        .region("cn")
                        .shipmentMethod("unknown")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCourierDeliveryWaybillRequest.builder()
                        .bindingIdList(Collections.<String>emptyList())
                        .build());
    }

    @Test
    void dateRangesValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetTrackingNumberListRequest.builder()
                        .fromDate("2020-01-05")
                        .toDate("bad")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetUnbindOrderListRequest.builder().pageSize(0).build());
    }
}