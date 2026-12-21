package io.github.liroxlabs.shopee.api.order;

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
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.order.enums.CancelOrderReason;
import io.github.liroxlabs.shopee.api.order.model.request.CancelOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.response.CancelOrderResult;
import io.github.liroxlabs.shopee.api.order.enums.CancellationOperation;
import io.github.liroxlabs.shopee.api.order.model.response.DownloadFbsInvoicesResult;
import io.github.liroxlabs.shopee.api.order.model.request.DownloadInvoiceDocRequest;
import io.github.liroxlabs.shopee.api.order.model.request.FbsBatchDownload;
import io.github.liroxlabs.shopee.api.order.model.request.FbsRequestIdList;
import io.github.liroxlabs.shopee.api.order.model.request.GenerateFbsInvoicesRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GenerateFbsInvoicesResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetBookingDetailRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetBookingDetailResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetBookingListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetBookingListResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetBuyerInvoiceInfoRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetBuyerInvoiceInfoResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetEstimateCancelValueRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetEstimateCancelValueResult;
import io.github.liroxlabs.shopee.api.order.model.response.GetFbsInvoicesResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetFbsInvoicesResultRequest;
import io.github.liroxlabs.shopee.api.order.model.request.GetOrderDetailRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetOrderDetailResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetPackageDetailRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetPackageDetailResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetPendingBuyerInvoiceOrderListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetPendingBuyerInvoiceOrderListResult;
import io.github.liroxlabs.shopee.api.order.model.request.GetShipmentListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetShipmentListResult;
import io.github.liroxlabs.shopee.api.order.model.response.GetWarehouseFilterConfigResult;
import io.github.liroxlabs.shopee.api.order.model.request.HandleBuyerCancellationRequest;
import io.github.liroxlabs.shopee.api.order.model.response.HandleBuyerCancellationResult;
import io.github.liroxlabs.shopee.api.order.model.request.HandlePrescriptionCheckRequest;
import io.github.liroxlabs.shopee.api.order.model.response.HandlePrescriptionCheckResult;
import io.github.liroxlabs.shopee.api.order.model.request.PartialCancelItem;
import io.github.liroxlabs.shopee.api.order.model.request.PrescriptionCheckItem;
import io.github.liroxlabs.shopee.api.order.enums.BookingStatus;
import io.github.liroxlabs.shopee.api.order.enums.OrderStatus;
import io.github.liroxlabs.shopee.api.order.model.request.SearchPackageFilter;
import io.github.liroxlabs.shopee.api.order.model.request.SearchPackageListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.SearchPackageListResult;
import io.github.liroxlabs.shopee.api.common.Pagination;
import io.github.liroxlabs.shopee.api.order.model.request.SearchPackageSort;
import io.github.liroxlabs.shopee.api.order.model.request.SetNoteRequest;
import io.github.liroxlabs.shopee.api.order.model.request.SplitOrderItem;
import io.github.liroxlabs.shopee.api.order.model.request.SplitOrderPackage;
import io.github.liroxlabs.shopee.api.order.model.request.SplitOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.response.SplitOrderResult;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.api.order.model.request.UnsplitOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.request.UploadInvoiceDocRequest;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.sign.ShopeeSigner;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

/**
 * End-to-end tests of the whole order module against a local {@link HttpServer}:
 * verifies the exact wire shape of every endpoint (GET query params / POST
 * JSON bodies / multipart upload / binary download) and the response
 * envelope parsing, including the special cases (top-level data fields,
 * numeric {@code error=0}, empty payloads).
 */
class ShopeeOrderApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples, trimmed where noted)
    // ------------------------------------------------------------------

    private static final String ORDER_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"023c50ace933ba38473a5fb2a7dc8821\","
                    + "\"response\":{\"order_list\":[{"
                    + "\"order_sn\":\"2404098R48U37H\",\"region\":\"VN\",\"currency\":\"VND\",\"cod\":true,"
                    + "\"total_amount\":32119,\"order_status\":\"COMPLETED\","
                    + "\"create_time\":1712601591,\"update_time\":1713139948,"
                    + "\"days_to_ship\":2,\"ship_by_date\":1712671200,"
                    + "\"buyer_user_id\":1170319091,\"buyer_username\":\"xt4fdsf96j\","
                    + "\"recipient_address\":{\"name\":\"P******n\",\"phone\":\"******64\","
                    + "\"city\":\"Huyen Phuoc Long\",\"state\":\"Bac Lieu\",\"region\":\"VN\",\"zipcode\":\"\"},"
                    + "\"note\":\"\",\"note_update_time\":0,"
                    + "\"item_list\":[{\"item_id\":23620853561,\"item_name\":\"Kem no nguc SADOER\","
                    + "\"model_id\":221404189791,\"model_name\":\"60g\",\"model_sku\":\"QAZ-SADOER-05\","
                    + "\"model_quantity_purchased\":1,\"model_original_price\":300000,"
                    + "\"model_discounted_price\":48000,"
                    + "\"image_info\":{\"image_url\":\"https://cf.shopee.vn/file/x\"},"
                    + "\"product_location_id\":[\"VN10XX2UZ\"],\"order_item_id\":23620853561,"
                    + "\"promotion_group_id\":0}],"
                    + "\"package_list\":[{\"package_number\":\"OFG166300791210964\","
                    + "\"logistics_status\":\"LOGISTICS_DELIVERY_DONE\",\"logistics_channel_id\":18080,"
                    + "\"parcel_chargeable_weight_gram\":10,"
                    + "\"item_list\":[{\"item_id\":23620853561,\"model_id\":221404189791,"
                    + "\"model_quantity\":1,\"order_item_id\":23620853561,"
                    + "\"product_location_id\":\"VN10XX2UZ\"}]}],"
                    + "\"pay_time\":1712817766,\"payment_method\":\"Cash on Delivery\","
                    + "\"booking_sn\":\"201214JASXYXY6\"}]}}";

    private static final String SHIPMENT_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\","
                    + "\"response\":{\"more\":true,\"next_cursor\":\"abc\",\"order_list\":["
                    + "{\"order_sn\":\"2003160SXK2A3T\",\"package_number\":\"38027870177402\"},"
                    + "{\"order_sn\":\"200313Q1GR98GC\",\"package_number\":\"37791910064652\"}]}}";

    private static final String SEARCH_PACKAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"69ee3f61ec6f4e3f85836391e5b78dbc\","
                    + "\"response\":{\"packages_list\":[{\"order_sn\":\"250211UJM7EVM7\","
                    + "\"package_number\":\"OFG192947720204989\",\"logistics_channel_id\":50021,"
                    + "\"product_location_id\":\"VN0005EIZ\",\"sorting_group\":\"North\","
                    + "\"is_shipment_arranged\":false}],"
                    + "\"pagination\":{\"total_count\":320,"
                    + "\"next_cursor\":\"1730437200,184066343203459\",\"more\":true},"
                    + "\"sort\":{\"sort_type\":1,\"is_asc\":false}},\"warning\":\"high load\"}";

    private static final String PACKAGE_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"69ee3f61ec6f4e3f85836391e5b78dbc\","
                    + "\"response\":{\"package_list\":[{\"order_sn\":\"220831EGF1JMXF\","
                    + "\"package_number\":\"OFG1156498731071468\","
                    + "\"fulfillment_status\":\"LOGISTICS_READY\","
                    + "\"update_time\":1661950674,\"logistics_channel_id\":80008,"
                    + "\"shipping_carrier\":\"JNE Trucking (JTR) LPS\",\"allow_self_design_awb\":true,"
                    + "\"days_to_ship\":3,\"ship_by_date\":1662209873,"
                    + "\"pending_terms\":[\"SYSTEM_PENDING\"],"
                    + "\"pending_description\":[\"Order is being processed by Shopee\"],"
                    + "\"tracking_number\":\"-\",\"is_split_up\":false,"
                    + "\"item_list\":[{\"item_id\":2200149592,\"model_id\":0,"
                    + "\"model_quantity\":1,\"order_item_id\":2200149592,"
                    + "\"product_location_id\":\"-\"}],"
                    + "\"recipient_address\":{\"name\":\"b***r\",\"phone\":\"******78\","
                    + "\"full_address\":\"******11\","
                    + "\"geolocation\":{\"latitude\":-23.567851,\"longitude\":-46.6912611}},"
                    + "\"parcel_chargeable_weight_gram\":0,\"group_shipment_id\":0,"
                    + "\"sorting_group\":\"North\",\"is_shipment_arranged\":false,"
                    + "\"status_info_tag\":{\"tag_id\":0,\"timestamp\":0},"
                    + "\"can_split_order\":false,\"can_unsplit_order\":false,\"is_pre_order\":false,"
                    + "\"is_buyer_shop_collection\":true,\"preparation_end_time\":1772276400,"
                    + "\"driver_info\":{\"driver_name\":\"\",\"driver_phone\":\"\","
                    + "\"eta_start_time\":0,\"eta_end_time\":0,"
                    + "\"driver_status\":\"Driver is on the way\"},"
                    + "\"can_full_cancel_order\":true,\"can_partial_cancel_order\":false,"
                    + "\"pickup_time\":1772276400}]}}";

    private static final String SPLIT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"e54894ee0160e1e4a52b108b5a845f41\","
                    + "\"response\":{\"order_sn\":\"230914AV5TVWC2\",\"package_list\":["
                    + "{\"package_number\":\"OFG148375269133791\",\"item_list\":[{"
                    + "\"item_id\":101089151,\"model_id\":10004405040,\"model_quantity\":2,"
                    + "\"order_item_id\":1,\"promotion_group_id\":0}]},"
                    + "{\"package_number\":\"OFG148375269133792\",\"item_list\":[{"
                    + "\"item_id\":843019657,\"model_id\":0,\"model_quantity\":1,"
                    + "\"order_item_id\":2,\"promotion_group_id\":0}]}]}}";

    private static final String CANCEL_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"2ead12d461c34e7c9275c42c2f70fa7d\","
                    + "\"response\":{\"update_time\":1603184533}}";

    private static final String EMPTY_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"a081e75eb44346caa3d11c8bba5143de\"}";

    private static final String BUYER_INVOICE_OK =
            "{\"request_id\":\"a2c45ca2683caf1651ecab5a4d5942ce\",\"error\":\"\",\"message\":\"\","
                    + "\"invoice_info_list\":[{\"order_sn\":\"2209160VNPKXF7\","
                    + "\"invoice_type\":\"personal\",\"invoice_detail\":{"
                    + "\"name\":\"Kevin Yap\",\"email\":\"testing.just@op.pl\","
                    + "\"address\":\"Ordona 7B Warszawa, Warszawa, 01237\","
                    + "\"phone_number\":\"\",\"tax_id\":\"\","
                    + "\"address_breakdown\":{\"region\":\"Poland\",\"city\":\"Warszawa\","
                    + "\"postcode\":\"01237\",\"detailed_address\":\"Ordona 7B Warszawa\","
                    + "\"full_address\":\"Ordona 7B Warszawa, Warszawa, 01237\"}},"
                    + "\"is_requested\":false,\"error\":\"\"}]}";

    private static final String UPLOAD_OK =
            "{\"request_id\":\"andc\",\"error\":\"\",\"message\":\"\"}";

    private static final byte[] INVOICE_BYTES =
            "%PDF-1.4 fake invoice content".getBytes(Charset.forName("UTF-8"));

    private static final String PRESCRIPTION_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"31e9243595ff6f0ddd375106e8d18920\","
                    + "\"response\":{\"is_success\":true}}";

    private static final String WAREHOUSE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"\","
                    + "\"response\":{\"warehouse_filters\":[{\"warehouse_name\":\"Warehouse1\","
                    + "\"warehouse_type\":1,\"product_location_id\":\"VN001GGYZ\","
                    + "\"address_id\":200000016,\"address\":\"167/2 D. Nguyen Anh Thu\"}]}}";

    private static final String BOOKING_LIST_OK =
            "{\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"more\":false,\"booking_list\":[{\"booking_sn\":\"201218V2Y6E59M\","
                    + "\"order_sn\":\"201218V2Y6E59M\",\"booking_status\":\"READY_TO_SHIP\","
                    + "\"next_cursor\":\"20\"}]}}";

    private static final String BOOKING_DETAIL_OK =
            "{\"request_id\":\"a8e1b94f51d64540bf5762abe7783073\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"booking_list\":[{\"booking_sn\":\"201214JASXYXY6\","
                    + "\"order_sn\":\"201218V2Y6E59M\",\"region\":\"MY\","
                    + "\"booking_status\":\"CANCELLED\",\"match_status\":\"MATCH_PENDING\","
                    + "\"shipping_carrier\":\"Standard Delivery\","
                    + "\"create_time\":1607930885,\"update_time\":1608134691,\"ship_by_date\":1608017285,"
                    + "\"recipient_address\":{\"name\":\"Max\",\"phone\":\"3828203\",\"town\":\"Sara\","
                    + "\"city\":\"Asajaya\",\"state\":\"Sarawak\",\"region\":\"MY\",\"zipcode\":\"40009\","
                    + "\"full_address\":\"C-15-14 BLOK C JALAN 30/146\"},"
                    + "\"item_list\":[{\"item_name\":\"backpack\",\"item_sku\":\"sku\","
                    + "\"model_name\":\"-\",\"model_sku\":\"-\",\"weight\":12,"
                    + "\"product_location_id\":\"-\","
                    + "\"image_info\":{\"image_url\":\"-\"}}],"
                    + "\"dropshipper\":\"-\",\"cancel_by\":\"system\","
                    + "\"cancel_reason\":\"BACKEND_LOGISTICS_NOT_STARTED\","
                    + "\"fulfillment_flag\":\"fulfilled_by_shopee\",\"pickup_done_time\":0}]}}";

    private static final String GEN_FBS_OK =
            "{\"error\":0,\"error_msg\":\"\",\"request_id\":\"r1\","
                    + "\"result_list\":[{\"request_id\":987,\"fail_error\":\"\",\"fail_message\":\"\"}]}";

    private static final String FBS_RESULT_OK =
            "{\"error\":0,\"error_msg\":\"\",\"request_id\":\"r2\","
                    + "\"result_list\":[{\"request_id\":987,"
                    + "\"file_name\":\"invoice_202401.xml\",\"status\":\"READY\"}]}";

    private static final String FBS_DOWNLOAD_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"r3\",\"timestamp\":1712601591,"
                    + "\"response\":{\"request_id\":987,"
                    + "\"file_link\":\"https://fbs.shopee.co.id/download/x.pdf\"}}";

    private static final String ESTIMATE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"r4\","
                    + "\"response\":{\"cancel_value_price\":\"1000\"}}";

    private static final String PENDING_INVOICE_OK =
            "{\"request_id\":\"asdfs\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"more\":true,\"next_cursor\":\"20\","
                    + "\"order_list\":[{\"order_sn\":\"abc\"},{\"order_sn\":\"bcd\"}]}}";

    private static final String BUYER_CANCELLATION_OK =
            "{\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"update_time\":14981918191}}";

    // ------------------------------------------------------------------
    // mock server plumbing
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
    private final Map<String, String> cannedContentTypes = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/order/get_order_detail", ORDER_DETAIL_OK);
        cannedBodies.put("/api/v2/order/get_shipment_list", SHIPMENT_LIST_OK);
        cannedBodies.put("/api/v2/order/search_package_list", SEARCH_PACKAGE_OK);
        cannedBodies.put("/api/v2/order/get_package_detail", PACKAGE_DETAIL_OK);
        cannedBodies.put("/api/v2/order/split_order", SPLIT_OK);
        cannedBodies.put("/api/v2/order/cancel_order", CANCEL_OK);
        cannedBodies.put("/api/v2/order/unsplit_order", EMPTY_OK);
        cannedBodies.put("/api/v2/order/set_note", EMPTY_OK);
        cannedBodies.put("/api/v2/order/get_buyer_invoice_info", BUYER_INVOICE_OK);
        cannedBodies.put("/api/v2/order/upload_invoice_doc", UPLOAD_OK);
        cannedBodies.put("/api/v2/order/handle_prescription_check", PRESCRIPTION_OK);
        cannedBodies.put("/api/v2/order/get_warehouse_filter_config", WAREHOUSE_OK);
        cannedBodies.put("/api/v2/order/get_booking_list", BOOKING_LIST_OK);
        cannedBodies.put("/api/v2/order/get_booking_detail", BOOKING_DETAIL_OK);
        cannedBodies.put("/api/v2/order/generate_fbs_invoices", GEN_FBS_OK);
        cannedBodies.put("/api/v2/order/get_fbs_invoices_result", FBS_RESULT_OK);
        cannedBodies.put("/api/v2/order/download_fbs_invoices", FBS_DOWNLOAD_OK);
        cannedBodies.put("/api/v2/order/get_estimate_cancel_value", ESTIMATE_OK);
        cannedBodies.put("/api/v2/order/get_pending_buyer_invoice_order_list", PENDING_INVOICE_OK);
        cannedBodies.put("/api/v2/order/handle_buyer_cancellation", BUYER_CANCELLATION_OK);
        cannedBinary.put("/api/v2/order/download_invoice_doc", INVOICE_BYTES);
        cannedContentTypes.put("/api/v2/order/download_invoice_doc", "application/pdf");
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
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
    // GET endpoints
    // ------------------------------------------------------------------

    @Test
    void getOrderDetailEndToEnd() {
        GetOrderDetailRequest req = GetOrderDetailRequest.builder()
                .orderSnList("2404098R48U37H")
                .requestOrderStatusPending(true)
                .responseOptionalFields("total_amount,item_list,recipient_address,package_list")
                .build();
        ShopeeApiResponse<GetOrderDetailResult> resp =
                new ShopeeOrderApi(newClient()).getOrderDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetOrderDetailResult data = resp.requireData();
        assertEquals(1, data.getOrderList().size());
        io.github.liroxlabs.shopee.api.order.model.response.OrderDetail order = data.getOrderList().get(0);
        assertEquals("2404098R48U37H", order.getOrderSn());
        assertEquals(OrderStatus.COMPLETED, order.getOrderStatus());
        assertEquals(Boolean.TRUE, order.getCod());
        assertEquals(Double.valueOf(32119), order.getTotalAmount());
        assertEquals("P******n", order.getRecipientAddress().getName());
        assertEquals(1, order.getItemList().size());
        io.github.liroxlabs.shopee.api.order.model.response.OrderDetail.Item item = order.getItemList().get(0);
        assertEquals(Long.valueOf(23620853561L), item.getItemId());
        // the official sample sends product_location_id as an ARRAY
        assertEquals(Collections.singletonList("VN10XX2UZ"), item.getProductLocationId());
        assertEquals(1, order.getPackageList().size());
        assertEquals("OFG166300791210964", order.getPackageList().get(0).getPackageNumber());
        assertEquals("201214JASXYXY6", order.getBookingSn());

        // request shape
        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("", c.body);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2404098R48U37H", q.get("order_sn_list"));
        assertEquals("true", q.get("request_order_status_pending"));
        assertEquals("total_amount,item_list,recipient_address,package_list",
                q.get("response_optional_fields"));
        String expectedSign = new ShopeeSigner(PARTNER_KEY).sign(ApiType.SHOP,
                "/api/v2/order/get_order_detail", PARTNER_ID,
                Long.parseLong(q.get("timestamp")), SHOP_TOKEN, SHOP_ID);
        assertEquals(expectedSign, q.get("sign"));
    }

    @Test
    void getShipmentListEndToEnd() {
        ShopeeApiResponse<GetShipmentListResult> resp = new ShopeeOrderApi(newClient())
                .getShipmentList(GetShipmentListRequest.builder().pageSize(20).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShipmentListResult data = resp.requireData();
        assertEquals(true, data.isMore());
        assertEquals("abc", data.getNextCursor());
        assertEquals(2, data.getOrderList().size());
        assertEquals("2003160SXK2A3T", data.getOrderList().get(0).getOrderSn());
        assertEquals("38027870177402", data.getOrderList().get(0).getPackageNumber());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("20", q.get("page_size"));
    }

    @Test
    void getPackageDetailEndToEnd() {
        ShopeeApiResponse<GetPackageDetailResult> resp = new ShopeeOrderApi(newClient())
                .getPackageDetail(GetPackageDetailRequest.builder()
                        .packageNumberList("OFG1156498731071468").build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPackageDetailResult data = resp.requireData();
        assertEquals(1, data.getPackageList().size());
        io.github.liroxlabs.shopee.api.order.model.response.PackageDetail pkg =
                data.getPackageList().get(0);
        assertEquals("220831EGF1JMXF", pkg.getOrderSn());
        assertEquals("LOGISTICS_READY", pkg.getFulfillmentStatus());
        assertEquals(Collections.singletonList("SYSTEM_PENDING"), pkg.getPendingTerms());
        assertEquals(-23.567851, pkg.getRecipientAddress().getGeolocation().getLatitude(), 1e-9);
        assertEquals(Long.valueOf(1772276400L), pkg.getPreparationEndTime());
        assertEquals("Driver is on the way", pkg.getDriverInfo().getDriverStatus());
        assertEquals(Integer.valueOf(0), pkg.getStatusInfoTag().getTagId());
        assertEquals(Long.valueOf(1772276400L), pkg.getPickupTime());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("OFG1156498731071468", q.get("package_number_list"));
    }

    @Test
    void getPendingBuyerInvoiceOrderListEndToEnd() {
        ShopeeApiResponse<GetPendingBuyerInvoiceOrderListResult> resp =
                new ShopeeOrderApi(newClient()).getPendingBuyerInvoiceOrderList(
                        GetPendingBuyerInvoiceOrderListRequest.builder().pageSize(10).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPendingBuyerInvoiceOrderListResult data = resp.requireData();
        assertEquals(true, data.isMore());
        assertEquals("20", data.getNextCursor());
        assertEquals(2, data.getOrderList().size());
        assertEquals("abc", data.getOrderList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("10", q.get("page_size"));
    }

    @Test
    void getWarehouseFilterConfigEndToEnd() {
        ShopeeApiResponse<GetWarehouseFilterConfigResult> resp =
                new ShopeeOrderApi(newClient()).getWarehouseFilterConfig(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetWarehouseFilterConfigResult data = resp.requireData();
        assertEquals(1, data.getWarehouseFilters().size());
        io.github.liroxlabs.shopee.api.order.model.response.GetWarehouseFilterConfigResult.WarehouseFilter wf =
                data.getWarehouseFilters().get(0);
        assertEquals("Warehouse1", wf.getWarehouseName());
        assertEquals(Integer.valueOf(1), wf.getWarehouseType());
        assertEquals("VN001GGYZ", wf.getProductLocationId());
        assertEquals(Long.valueOf(200000016L), wf.getAddressId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        // no business parameters - only the common ones
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getBookingListEndToEnd() {
        GetBookingListRequest req = GetBookingListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1607235072L)
                .timeTo(1608271872L)
                .pageSize(20)
                .bookingStatus(BookingStatus.READY_TO_SHIP)
                .build();
        ShopeeApiResponse<GetBookingListResult> resp =
                new ShopeeOrderApi(newClient()).getBookingList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingListResult data = resp.requireData();
        assertEquals(false, data.isMore());
        assertEquals(1, data.getBookingList().size());
        GetBookingListResult.BookingListItem item = data.getBookingList().get(0);
        assertEquals("201218V2Y6E59M", item.getBookingSn());
        assertEquals(BookingStatus.READY_TO_SHIP, item.getBookingStatus());
        assertEquals("20", item.getNextCursor());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("create_time", q.get("time_range_field"));
        assertEquals("1607235072", q.get("time_from"));
        assertEquals("1608271872", q.get("time_to"));
        assertEquals("20", q.get("page_size"));
        assertEquals("READY_TO_SHIP", q.get("booking_status"));
    }

    @Test
    void getBookingDetailEndToEnd() {
        ShopeeApiResponse<GetBookingDetailResult> resp = new ShopeeOrderApi(newClient())
                .getBookingDetail(GetBookingDetailRequest.builder()
                        .bookingSnList("201214JASXYXY6")
                        .responseOptionalFields("item_list,recipient_address")
                        .build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingDetailResult data = resp.requireData();
        assertEquals(1, data.getBookingList().size());
        io.github.liroxlabs.shopee.api.order.model.response.BookingDetail booking =
                data.getBookingList().get(0);
        assertEquals("201214JASXYXY6", booking.getBookingSn());
        assertEquals(BookingStatus.CANCELLED, booking.getBookingStatus());
        assertEquals("MATCH_PENDING", booking.getMatchStatus());
        assertEquals("Max", booking.getRecipientAddress().getName());
        assertEquals(1, booking.getItemList().size());
        assertEquals("backpack", booking.getItemList().get(0).getItemName());
        assertEquals(Double.valueOf(12), booking.getItemList().get(0).getWeight());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("booking_sn_list"));
        assertEquals("item_list,recipient_address", q.get("response_optional_fields"));
    }

    // ------------------------------------------------------------------
    // POST endpoints (JSON)
    // ------------------------------------------------------------------

    @Test
    void searchPackageListEndToEnd() {
        SearchPackageFilter filter = new SearchPackageFilter();
        filter.setPackageStatus(2);
        filter.setProductLocationIds(Arrays.asList("VN0005EIZ"));
        filter.setLogisticsChannelIds(Arrays.asList(50021));

        Pagination pagination = new Pagination();
        pagination.setPageSize(5);
        SearchPackageSort sort = new SearchPackageSort();
        sort.setSortType(1);
        sort.setAscending(false);

        ShopeeApiResponse<SearchPackageListResult> resp = new ShopeeOrderApi(newClient())
                .searchPackageList(SearchPackageListRequest.builder()
                        .filter(filter).pagination(pagination).sort(sort).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SearchPackageListResult data = resp.requireData();
        assertEquals("high load", resp.getWarning());
        assertEquals(1, data.getPackagesList().size());
        assertEquals("250211UJM7EVM7", data.getPackagesList().get(0).getOrderSn());
        assertEquals("OFG192947720204989", data.getPackagesList().get(0).getPackageNumber());
        assertEquals(Long.valueOf(320L), data.getPagination().getTotalCount());
        assertEquals("1730437200,184066343203459", data.getPagination().getNextCursor());
        assertEquals(Boolean.TRUE, data.getPagination().getMore());
        assertEquals(Integer.valueOf(1), data.getSort().getSortType());
        assertEquals(Boolean.FALSE, data.getSort().getIsAsc());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("application/json;charset=UTF-8", c.contentType);
        assertEquals(
                "{\"filter\":{\"package_status\":2,\"product_location_ids\":[\"VN0005EIZ\"],"
                        + "\"logistics_channel_ids\":[50021]},"
                        + "\"pagination\":{\"page_size\":5},"
                        + "\"sort\":{\"sort_type\":1,\"ascending\":false}}",
                c.body);
        commonParams(splitQuery(c.query));
    }

    @Test
    void splitOrderEndToEnd() {
        SplitOrderRequest req = SplitOrderRequest.builder()
                .orderSn("230914AV5TVWC2")
                .packageList(Arrays.asList(
                        SplitOrderPackage.builder()
                                .itemList(Collections.singletonList(SplitOrderItem.builder()
                                        .itemId(101089151L).modelId(10004405040L)
                                        .modelQuantity(2).build()))
                                .build(),
                        SplitOrderPackage.builder()
                                .itemList(Collections.singletonList(SplitOrderItem.builder()
                                        .itemId(843019657L).modelId(0L).build()))
                                .build()))
                .build();

        ShopeeApiResponse<SplitOrderResult> resp =
                new ShopeeOrderApi(newClient()).splitOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SplitOrderResult data = resp.requireData();
        assertEquals("230914AV5TVWC2", data.getOrderSn());
        assertEquals(2, data.getPackageList().size());
        assertEquals("OFG148375269133791", data.getPackageList().get(0).getPackageNumber());
        assertEquals(Integer.valueOf(2),
                data.getPackageList().get(0).getItemList().get(0).getModelQuantity());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.startsWith("{\"order_sn\":\"230914AV5TVWC2\",\"package_list\":"));
        commonParams(splitQuery(c.query));
    }

    @Test
    void cancelOrderEndToEnd() {
        CancelOrderRequest req = CancelOrderRequest.builder()
                .orderSn("201020SQQ5K2EP")
                .cancelReason(CancelOrderReason.OUT_OF_STOCK)
                .itemList(Collections.singletonList(
                        io.github.liroxlabs.shopee.api.order.model.request.CancelOrderItem.builder()
                                .itemId(1680783L).modelId(327890123L).build()))
                .build();
        ShopeeApiResponse<CancelOrderResult> resp =
                new ShopeeOrderApi(newClient()).cancelOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(1603184533L), resp.requireData().getUpdateTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals(
                "{\"order_sn\":\"201020SQQ5K2EP\",\"cancel_reason\":\"OUT_OF_STOCK\","
                        + "\"item_list\":[{\"item_id\":1680783,\"model_id\":327890123}]}",
                c.body);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unsplitOrderEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeOrderApi(newClient()).unsplitOrder(
                UnsplitOrderRequest.builder().orderSn("2012312AVA7HVN").build(),
                SHOP_ID, SHOP_TOKEN);

        // empty payload endpoint: envelope without "response"
        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("{\"order_sn\":\"2012312AVA7HVN\"}", c.body);
    }

    @Test
    void setNoteEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeOrderApi(newClient()).setNote(
                SetNoteRequest.builder().orderSn("201224EM1FMFG1").note("Thank you").build(),
                SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"order_sn\":\"201224EM1FMFG1\",\"note\":\"Thank you\"}", c.body);
    }

    @Test
    void handleBuyerCancellationEndToEnd() {
        ShopeeApiResponse<HandleBuyerCancellationResult> resp =
                new ShopeeOrderApi(newClient()).handleBuyerCancellation(
                        HandleBuyerCancellationRequest.builder()
                                .orderSn("201016F6B94MQK")
                                .operation(CancellationOperation.REJECT)
                                .build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(14981918191L), resp.requireData().getUpdateTime());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"order_sn\":\"201016F6B94MQK\",\"operation\":\"REJECT\"}", c.body);
    }

    @Test
    void handlePrescriptionCheckEndToEnd() {
        HandlePrescriptionCheckRequest req = HandlePrescriptionCheckRequest.builder()
                .orderSn("201020SQQ5K2EP")
                .isApproved(Boolean.FALSE)
                .rejectReasonCode(5)
                .freeText("illegible")
                .items(Collections.singletonList(PrescriptionCheckItem.builder()
                        .itemId(1L).modelId(2L).groupId(0L).build()))
                .build();
        ShopeeApiResponse<HandlePrescriptionCheckResult> resp =
                new ShopeeOrderApi(newClient()).handlePrescriptionCheck(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Boolean.TRUE, resp.requireData().getIsSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"order_sn\":\"201020SQQ5K2EP\",\"is_approved\":false,\"reject_reason_code\":5,"
                        + "\"items\":[{\"item_id\":1,\"model_id\":2,\"group_id\":0}],"
                        + "\"free_text\":\"illegible\"}",
                c.body);
    }

    @Test
    void getEstimateCancelValueEndToEnd() {
        GetEstimateCancelValueRequest req = GetEstimateCancelValueRequest.builder()
                .orderSn("2012300NQJVTYN")
                .partialCancelItemList(Collections.singletonList(PartialCancelItem.builder()
                        .itemId(1680783L).modelId(327890123L).modelQuantity(2L).build()))
                .build();
        ShopeeApiResponse<GetEstimateCancelValueResult> resp =
                new ShopeeOrderApi(newClient()).getEstimateCancelValue(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("1000", resp.requireData().getCancelValuePrice());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"order_sn\":\"2012300NQJVTYN\",\"partial_cancel_item_list\":"
                        + "[{\"item_id\":1680783,\"model_id\":327890123,\"model_quantity\":2}]}",
                c.body);
    }

    // ------------------------------------------------------------------
    // special envelope shapes
    // ------------------------------------------------------------------

    @Test
    void getBuyerInvoiceInfoEndToEnd() {
        GetBuyerInvoiceInfoRequest req = GetBuyerInvoiceInfoRequest.builder()
                .queries(Collections.singletonList(
                        io.github.liroxlabs.shopee.api.order.model.request.BuyerInvoiceQuery.builder()
                                .orderSn("2209160VNPKXF7").build()))
                .build();
        ShopeeApiResponse<GetBuyerInvoiceInfoResult> resp =
                new ShopeeOrderApi(newClient()).getBuyerInvoiceInfo(req, SHOP_ID, SHOP_TOKEN);

        // payload lives at the TOP level (invoice_info_list), not under "response",
        // and IS the list itself
        assertTrue(resp.isSuccess());
        GetBuyerInvoiceInfoResult data = resp.requireData();
        assertNotNull(data);
        assertEquals(1, data.size());
        GetBuyerInvoiceInfoResult.BuyerInvoiceInfo info = data.get(0);
        assertEquals("2209160VNPKXF7", info.getOrderSn());
        assertEquals("personal", info.getInvoiceType());
        assertEquals("Kevin Yap", info.getInvoiceDetail().getName());
        assertEquals("Poland", info.getInvoiceDetail().getAddressBreakdown().getRegion());
        assertEquals("01237", info.getInvoiceDetail().getAddressBreakdown().getPostcode());
        assertEquals(Boolean.FALSE, info.getIsRequested());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"queries\":[{\"order_sn\":\"2209160VNPKXF7\"}]}", c.body);
    }

    @Test
    void generateFbsInvoicesEndToEnd() {
        GenerateFbsInvoicesRequest req = GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240101L).end(20240131L)
                        .documentType(1).fileType(3)
                        .cnpj("00.000.000/0000-00")
                        .build())
                .build();
        ShopeeApiResponse<GenerateFbsInvoicesResult> resp =
                new ShopeeOrderApi(newClient()).generateFbsInvoices(req, SHOP_ID, SHOP_TOKEN);

        // numeric error=0 counts as success; payload in top-level "result_list",
        // which IS the list itself
        assertTrue(resp.isSuccess());
        assertEquals("", resp.getError());
        GenerateFbsInvoicesResult data = resp.requireData();
        assertNotNull(data);
        assertEquals(1, data.size());
        assertEquals(Long.valueOf(987L), data.get(0).getRequestId());
        assertEquals("", data.get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"batch_download\":{\"start\":20240101,\"end\":20240131,\"document_type\":1,"
                        + "\"file_type\":3,\"cnpj\":\"00.000.000/0000-00\"}}",
                c.body);
    }

    @Test
    void getFbsInvoicesResultEndToEnd() {
        GetFbsInvoicesResultRequest req = GetFbsInvoicesResultRequest.builder()
                .requestIdList(FbsRequestIdList.builder()
                        .requestId(Arrays.asList(123L, 234L, 456L)).build())
                .build();
        ShopeeApiResponse<GetFbsInvoicesResult> resp =
                new ShopeeOrderApi(newClient()).getFbsInvoicesResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetFbsInvoicesResult data = resp.requireData();
        assertNotNull(data);
        assertEquals(1, data.size());
        GetFbsInvoicesResult.FbsTaskStatus status = data.get(0);
        assertEquals(Long.valueOf(987L), status.getRequestId());
        assertEquals("invoice_202401.xml", status.getFileName());
        assertEquals("READY", status.getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"request_id_list\":{\"request_id\":[123,234,456]}}", c.body);
    }

    @Test
    void downloadFbsInvoicesEndToEnd() {
        // standard envelope: payload under "response"
        ShopeeApiResponse<DownloadFbsInvoicesResult> resp = new ShopeeOrderApi(newClient())
                .downloadFbsInvoices(987L, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DownloadFbsInvoicesResult data = resp.requireData();
        assertEquals(Long.valueOf(987L), data.getRequestId());
        assertEquals("https://fbs.shopee.co.id/download/x.pdf", data.getFileLink());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"request_id_list\":{\"request_id\":[987]}}", c.body);
    }

    // ------------------------------------------------------------------
    // file upload / download
    // ------------------------------------------------------------------

    @Test
    void uploadInvoiceDocEndToEnd() {
        byte[] file = "PDF-CONTENT".getBytes(Charset.forName("UTF-8"));
        UploadInvoiceDocRequest req = UploadInvoiceDocRequest.builder()
                .orderSn("201218V2Y6E59M")
                .fileType(1)
                .fileName("invoice.pdf")
                .fileBytes(file)
                .build();
        ShopeeApiResponse<Void> resp =
                new ShopeeOrderApi(newClient()).uploadInvoiceDoc(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertNotNull(c.contentType);
        assertTrue(c.contentType.startsWith("multipart/form-data; boundary=shopee-sdk-"),
                "unexpected content type: " + c.contentType);
        String boundary = c.contentType.substring(
                c.contentType.indexOf("boundary=") + "boundary=".length());
        // text fields
        assertTrue(c.body.contains("name=\"order_sn\""), c.body);
        assertTrue(c.body.contains("201218V2Y6E59M"), c.body);
        assertTrue(c.body.contains("name=\"file_type\""), c.body);
        // the binary part
        assertTrue(c.body.contains("name=\"file\"; filename=\"invoice.pdf\""), c.body);
        assertTrue(c.body.contains("Content-Type: application/pdf"), c.body);
        assertTrue(c.body.contains("PDF-CONTENT"), c.body);
        // correct framing + terminator
        assertTrue(c.body.startsWith("--" + boundary + "\r\n"), "missing first boundary");
        assertTrue(c.body.endsWith("--" + boundary + "--\r\n"), "missing terminator");
    }

    @Test
    void downloadInvoiceDocEndToEnd() {
        byte[] bytes = new ShopeeOrderApi(newClient()).downloadInvoiceDoc(
                DownloadInvoiceDocRequest.builder().orderSn("201218V2Y6E59M").build(),
                SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(INVOICE_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201218V2Y6E59M", q.get("order_sn"));
    }

    @Test
    void downloadInvoiceDocAsResponseExposesContentType() {
        BinaryHttpResponse resp = new ShopeeOrderApi(newClient()).downloadInvoiceDocAsResponse(
                DownloadInvoiceDocRequest.builder().orderSn("201218V2Y6E59M").build(),
                SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.is2xx());
        assertEquals("application/pdf", resp.getContentType());
        assertArrayEquals(INVOICE_BYTES, resp.getBodyBytes());
    }

    @Test
    void orderApiRejectsNullClient() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeOrderApi(null));
    }
}