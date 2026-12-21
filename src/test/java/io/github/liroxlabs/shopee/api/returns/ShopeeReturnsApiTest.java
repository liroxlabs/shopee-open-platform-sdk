package io.github.liroxlabs.shopee.api.returns;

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
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.returns.model.request.AcceptOfferRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.CancelDisputeRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.ConfirmRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.ConvertImageRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.DisputeRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetAvailableSolutionsRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetReturnDetailRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetReturnDisputeReasonRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetReturnListRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetReverseTrackingInfoRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.GetShippingCarrierRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.OfferRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.QueryProofRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.UploadProofRequest;
import io.github.liroxlabs.shopee.api.returns.model.request.UploadShippingProofRequest;
import io.github.liroxlabs.shopee.api.returns.model.response.CancelDisputeResult;
import io.github.liroxlabs.shopee.api.returns.model.response.ConvertImageResult;
import io.github.liroxlabs.shopee.api.returns.model.response.DisputeResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetAvailableSolutionsResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetReturnDetailResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetReturnDisputeReasonResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetReturnListResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetReverseTrackingInfoResult;
import io.github.liroxlabs.shopee.api.returns.model.response.GetShippingCarrierResult;
import io.github.liroxlabs.shopee.api.returns.model.response.QueryProofResult;
import io.github.liroxlabs.shopee.api.returns.model.response.ReturnSnResult;
import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the returns module against a local
 * {@link HttpServer}: verifies the exact wire shape (GET query params,
 * JSON / multipart bodies) and the response envelope variants. All
 * fixtures come from the official doc samples (placeholders {@code "-"}
 * and {@code " "} normalized to {@code ""}).
 */
class ShopeeReturnsApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples, normalized)
    // ------------------------------------------------------------------

    private static final String GET_RETURN_LIST_OK =
            "{\"request_id\":\"33e099960cdf420393ca5d5c35016f6d\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"more\":true,\"return\":[{\"image\":"
                    + "[\"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826\"],"
                    + "\"reason\":\"PHYSICAL_DMG\",\"text_reason\":\"return reason\","
                    + "\"return_sn\":\"200203171852695\",\"refund_amount\":1409,"
                    + "\"currency\":\"SGD\",\"create_time\":1580721513,"
                    + "\"update_time\":1580729377,\"status\":\"CANCELLED\","
                    + "\"due_date\":1580721513,\"tracking_number\":\"RNSHS00177569\","
                    + "\"dispute_reason\":[\"UNKNOWN\"],\"dispute_text_reason\":[\"reason\"],"
                    + "\"needs_logistics\":true,\"amount_before_discount\":1409,"
                    + "\"user\":{\"username\":\"abcdefg\","
                    + "\"email\":\"***********r1@shopee.com\","
                    + "\"portrait\":\"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826\"},"
                    + "\"item\":[{\"model_id\":0,\"name\":\"agsabdmnambd\",\"images\":"
                    + "[\"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826\"],"
                    + "\"amount\":1,\"item_price\":1409.9,\"is_add_on_deal\":false,"
                    + "\"is_main_item\":false,\"add_on_deal_id\":0,\"item_id\":2147533133,"
                    + "\"item_sku\":\"USB\",\"variation_sku\":\"RED\"}],"
                    + "\"order_sn\":\"200203C6W0AR27\",\"return_ship_due_date\":1655438336,"
                    + "\"return_seller_due_date\":1655438336,"
                    + "\"negotiation_status\":\"PENDING_RESPOND\","
                    + "\"seller_proof_status\":\"PENDING\","
                    + "\"seller_compensation_status\":\"PENDING_REQUEST\","
                    + "\"return_refund_type\":\"RRAOC\",\"return_solution\":0,"
                    + "\"is_seller_arrange\":false,\"is_shipping_proof_mandatory\":false,"
                    + "\"return_refund_request_type\":0,"
                    + "\"validation_type\":\"seller_validation\","
                    + "\"is_arrived_at_warehouse\":3,\"follow_up_action_list\":["
                    + "{\"item_id\":2700126223,\"model_id\":2000458802,\"qty\":2,"
                    + "\"current_status\":2,\"related_order_sn_list\":[],"
                    + "\"resell_failed_next_step\":\"\"}]}]}}";

    private static final String GET_RETURN_DETAIL_OK =
            "{\"request_id\":\"d52ca43b277a4f9292fb8be658bfd33d\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"image\":[\"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826\"],"
                    + "\"buyer_videos\":[{\"thumbnail_url\":"
                    + "\"https://down-ws-sg.img.susercontent.com/sg-11110158-23040-t1taxpkdkgpvf7\","
                    + "\"video_url\":\"https://play-ws.vod.shopee.com/api/v4/11110158/mms/sg-11110158-6jrnk-lf6a3juz7hw96f.ori.mp4\"}],"
                    + "\"reason\":\"NOT_RECEIPT\",\"text_reason\":\"not received\","
                    + "\"return_sn\":\"2206140TA5PM808\",\"refund_amount\":13.97,"
                    + "\"currency\":\"SGD\",\"create_time\":1655205084,"
                    + "\"update_time\":1655219544,\"status\":\"ACCEPTED\","
                    + "\"due_date\":1655377883,\"tracking_number\":\"RNSHS00177569\","
                    + "\"dispute_reason\":[\"UNKNOWN\"],\"dispute_text_reason\":[\"reason\"],"
                    + "\"needs_logistics\":false,\"amount_before_discount\":13.99,"
                    + "\"user\":{\"username\":\"gwlsg01\",\"email\":\"********oo@shopee.com\","
                    + "\"portrait\":\"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826\"},"
                    + "\"item\":[{\"model_id\":2001586745,"
                    + "\"name\":\"[Self collection point] Orange macaron\",\"images\":"
                    + "[\"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12\"],"
                    + "\"amount\":1,\"item_price\":10,\"is_add_on_deal\":false,"
                    + "\"is_main_item\":false,\"add_on_deal_id\":0,\"item_id\":2700126223,"
                    + "\"item_sku\":\"USB\",\"variation_sku\":\"RED\",\"refund_amount\":12.34}],"
                    + "\"order_sn\":\"220614T9XV8JTN\",\"return_ship_due_date\":1655438205,"
                    + "\"return_seller_due_date\":1655438205,\"activity\":["
                    + "{\"activity_id\":123456789,\"activity_type\":\"BUNDLE\","
                    + "\"original_price\":\"12.34\",\"discounted_price\":\"12.34\","
                    + "\"items\":[{\"item_id\":12345678,\"variation_id\":12345678,"
                    + "\"quantity_purchased\":2,\"original_price\":\"12.34\"}],"
                    + "\"refund_amount\":12.34}],"
                    + "\"seller_proof\":{\"seller_proof_status\":\"PENDING\","
                    + "\"seller_evidence_deadline\":1655438336},"
                    + "\"seller_compensation\":{\"seller_compensation_status\":\"PENDING_REQUEST\","
                    + "\"seller_compensation_due_date\":1655438336,\"compensation_amount\":100},"
                    + "\"negotiation\":{\"negotiation_status\":\"PENDING_RESPOND\","
                    + "\"latest_solution\":\"RETURN_REFUND\",\"latest_offer_amount\":12.34,"
                    + "\"latest_offer_creator\":\"username\",\"counter_limit\":0,"
                    + "\"offer_due_date\":1655438336},"
                    + "\"logistics_status\":\"LOGISTICS_REQUEST_CREATED\","
                    + "\"reverse_logistic_status\":\"LOGISTICS_REQUEST_CREATED\","
                    + "\"return_pickup_address\":{\"address\":\"BLOCK 106, HENDERSON CRESCENT\","
                    + "\"name\":\"name\",\"phone\":\"6512345678\",\"town\":\"Batino\","
                    + "\"district\":\"Calamba City\",\"city\":\"Laguna\",\"state\":\"South Luzon\","
                    + "\"region\":\"SG\",\"zipcode\":\"150106\"},"
                    + "\"virtual_contact_number\":\"0928000886\","
                    + "\"package_query_number\":\"66668888\","
                    + "\"return_address\":{\"whs_id\":\"SGC\"},"
                    + "\"return_refund_type\":\"RRAOC\",\"return_solution\":0,"
                    + "\"is_seller_arrange\":true,\"is_shipping_proof_mandatory\":true,"
                    + "\"has_uploaded_shipping_proof\":false,"
                    + "\"is_reverse_logistics_channel_integrated\":false,"
                    + "\"reverse_logistic_channel_name\":\"test_reverse_logistic_channel_name\","
                    + "\"return_refund_request_type\":0,"
                    + "\"validation_type\":\"seller_validation\","
                    + "\"is_arrived_at_warehouse\":3,\"follow_up_action_list\":["
                    + "{\"item_id\":2700126223,\"model_id\":2000458802,\"qty\":2,"
                    + "\"current_status\":2,\"related_order_sn_list\":[],"
                    + "\"resell_failed_next_step\":\"\"}]}}";

    private static final String RETURN_SN_OK =
            "{\"request_id\":\"772aff4cd09f4f649e32efa36d4546fd\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"return_sn\":\"211101140608253\"}}";

    private static final String DISPUTE_OK =
            "{\"request_id\":\"33e099960cdf420393ca5d5c35016f6d\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"return_sn\":\"200203171852695\","
                    + "\"msg\":\"dispute return success\"}}";

    private static final String GET_AVAILABLE_SOLUTIONS_OK =
            "{\"request_id\":\"fdeb0c1463fc46349f7d6f448e1f00d6\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"return_sn\":\"220106202649696\","
                    + "\"offer_return_refund\":{\"eligibility\":true,"
                    + "\"refund_amount_adjustable\":true,\"max_refund_amount\":15.0,"
                    + "\"min_refund_amount\":5.0},"
                    + "\"offer_refund\":{\"eligibility\":true,"
                    + "\"refund_amount_adjustable\":true,\"max_refund_amount\":10.0,"
                    + "\"min_refund_amount\":5.0}}}";

    private static final String CONVERT_IMAGE_OK =
            "{\"request_id\":\"openapi-5c30ac4af4a567464b3bcb85f327d0de\","
                    + "\"error\":\"\",\"message\":\"success\","
                    + "\"response\":{\"url\":"
                    + "\"https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png\","
                    + "\"thumbnail\":\"https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png\"}}";

    private static final String VOID_OK =
            "{\"request_id\":\"openapi-a158bf23ecfa3f34a17a19ed8b12dbc9\","
                    + "\"error\":\"\",\"message\":\"success\",\"response\":{}}";

    private static final String QUERY_PROOF_OK =
            "{\"request_id\":\"\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"image\":[{\"url\":\"\",\"thumbnail\":\"\"}],"
                    + "\"video\":[{\"url\":\"\",\"thumbnail\":\"\"}],\"description\":\"\"}}";

    private static final String GET_RETURN_DISPUTE_REASON_OK =
            "{\"error\":\"\",\"message\":\"success\","
                    + "\"request_id\":\"openapi-e3e3e7f32a7c6d903377b902ac7e7a00:01000237d706e07e:0000004e4d5c1f2f\","
                    + "\"response\":{\"dispute_reason_list\":["
                    + "{\"dispute_reason\":50,"
                    + "\"dispute_requirement\":\"Regarding to your refund request, Shopee would like to request more information as follows :\\n\\n\","
                    + "\"evidence_module_list\":["
                    + "{\"is_required\":true,\"module_index\":1,"
                    + "\"requirement\":\"Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill).\"},"
                    + "{\"is_required\":true,\"module_index\":2,"
                    + "\"requirement\":\"Photo(s) or Video of all returned item(s) \"},"
                    + "{\"is_required\":true,\"module_index\":3,"
                    + "\"requirement\":\"Photo(s) or Video while packing the parcel with the consignment note (Airway Bill).\"},"
                    + "{\"is_required\":true,\"module_index\":4,"
                    + "\"requirement\":\"Photo or Video  of the product that is follow the details in description.\"}],"
                    + "\"sample_evidence\":["
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_e9c9e5473d3345d08671a8cc3bc1a6de_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_e9c9e5473d3345d08671a8cc3bc1a6de.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1733e9f051994b56ae748d4ebd40d0ee_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1733e9f051994b56ae748d4ebd40d0ee.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_7ba5c34525ef401ea326388c45c5cece_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_7ba5c34525ef401ea326388c45c5cece.jpg\"}]},"
                    + "{\"dispute_reason\":49,"
                    + "\"dispute_requirement\":\"Regarding to your refund request, Shopee would like to request more information as follows ;\","
                    + "\"evidence_module_list\":["
                    + "{\"is_required\":true,\"module_index\":1,"
                    + "\"requirement\":\"Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill). \"},"
                    + "{\"is_required\":true,\"module_index\":2,"
                    + "\"requirement\":\"Photo(s) or Video of all returned item(s) \"},"
                    + "{\"is_required\":true,\"module_index\":3,"
                    + "\"requirement\":\"Photo(s) or Video while packing the parcel with the consignment note (Airway Bill).\"}],"
                    + "\"sample_evidence\":["
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_fa3b61a46dda4e95b0dfbc6c68c6dd17_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_fa3b61a46dda4e95b0dfbc6c68c6dd17.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_fef717d33acc402098d8e526d25b1e24_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_fef717d33acc402098d8e526d25b1e24.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_11cfc95634cd461ab4b2d672b169f12a_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_11cfc95634cd461ab4b2d672b169f12a.jpg\"}]},"
                    + "{\"dispute_reason\":48,"
                    + "\"dispute_requirement\":\"Regarding to your refund request, Shopee would like to request more information as follows ;:\","
                    + "\"evidence_module_list\":["
                    + "{\"is_required\":true,\"module_index\":1,"
                    + "\"requirement\":\"Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill). \"},"
                    + "{\"is_required\":true,\"module_index\":2,"
                    + "\"requirement\":\"Photo(s) or Video of all returned item(s) \"},"
                    + "{\"is_required\":true,\"module_index\":3,"
                    + "\"requirement\":\"Photo(s) or Video while packing the parcel with the consignment note (Airway Bill).\"},"
                    + "{\"is_required\":true,\"module_index\":4,"
                    + "\"requirement\":\"Clear Video or Photo showing the weight measurement of parcel with all items (able to see the weight and all items clearly).\"}],"
                    + "\"sample_evidence\":["
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_295ac2f409ef472ea4296f32d3cc3780_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_295ac2f409ef472ea4296f32d3cc3780.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1fbc593ce18940bdbdc6f86b1b7bd856_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1fbc593ce18940bdbdc6f86b1b7bd856.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_7a6295db5fda4c7691fbeb05e1162526_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_7a6295db5fda4c7691fbeb05e1162526.jpg\"}]},"
                    + "{\"dispute_reason\":47,"
                    + "\"dispute_requirement\":\"Regarding to your refund request, Shopee would like to request more information as follows ;\","
                    + "\"evidence_module_list\":["
                    + "{\"is_required\":true,\"module_index\":1,"
                    + "\"requirement\":\"Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill).\"},"
                    + "{\"is_required\":true,\"module_index\":2,"
                    + "\"requirement\":\"Photo(s) or Video showing the damaged point(s) of returned item(s).\"},"
                    + "{\"is_required\":true,\"module_index\":3,"
                    + "\"requirement\":\"Photo(s) or Video while packing the parcel with the consignment note (Airway Bill).\"},"
                    + "{\"is_required\":true,\"module_index\":4,"
                    + "\"requirement\":\"Photo(s) showing all side of the received parcel.\"}],"
                    + "\"sample_evidence\":["
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_2b6fc7719dce44daa2982c6444028498_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_2b6fc7719dce44daa2982c6444028498.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_15ff73d4f4a34d6fbb2944ceb49bdd19_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_15ff73d4f4a34d6fbb2944ceb49bdd19.jpg\"},"
                    + "{\"thumbnail\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_6c884dd6f7924b7e9f8d54a2a9d100e6_tn.jpg\","
                    + "\"type\":1,"
                    + "\"url\":\"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_6c884dd6f7924b7e9f8d54a2a9d100e6.jpg\"}]}]}}";

    private static final String CANCEL_DISPUTE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f328e6f2826eb18357c247bd01:010002a762916751:0000006d8199499e\","
                    + "\"response\":{\"return_sn\":\"2412100F5217W3H\",\"message\":\"SUCCESS\"}}";

    private static final String GET_SHIPPING_CARRIER_OK =
            "{\"request_id\":\"d52ca43b277a4f9292fb8be658bfd33d\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"is_shipping_proof_mandatory\":true,"
                    + "\"has_uploaded_seller_arrange_proof\":false,"
                    + "\"shipping_proof_template\":[{\"is_tracking_number_required\":true,"
                    + "\"is_shipping_image_file_mandatory\":true}],"
                    + "\"reverse_logistics_carrier_list\":[{\"reverse_logistics_carrier_id\":0,"
                    + "\"reverse_logistics_carrier_name\":\"test_reverse_logistics_carrier_name\"}]}}";

    private static final String UPLOAD_SHIPPING_PROOF_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"200203171852695\",\"response\":{}}";

    private static final String GET_REVERSE_TRACKING_INFO_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"d52ca43b277a4f9292fb8be658bfd33d\","
                    + "\"response\":{\"return_sn\":\"2206150VT13E3MQ\","
                    + "\"return_refund_request_type\":0,"
                    + "\"validation_type\":\"seller_validation\","
                    + "\"reverse_logistics_status\":\"LOGISTICS_REQUEST_CREATED\","
                    + "\"reverse_logistics_update_time\":1740728119,"
                    + "\"estimated_delivery_date_max\":\"1740728121\","
                    + "\"estimated_delivery_date_min\":\"1740626000\","
                    + "\"tracking_number\":\"MY257829361436J\",\"tracking_info\":["
                    + "{\"update_time\":1740728119,"
                    + "\"tracking_description\":\"Parcel has been picked up by our logistics partner\","
                    + "\"epop_image_list\":[\"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12\"],"
                    + "\"epod_image_list\":[\"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12\"]}]}}";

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
    private Path pngFile;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        pngFile = Files.createTempFile("proof", ".png");
        // minimal 1x1 PNG
        Files.write(pngFile, new byte[]{
                (byte) 0x89, (byte) 0x50, (byte) 0x4E, (byte) 0x47, 0x0D, 0x0A, 0x1A, 0x0A,
                0x00, 0x00, 0x00, 0x0D, 0x49, 0x48, 0x44, 0x52});
        cannedBodies.put("/api/v2/returns/get_return_list", GET_RETURN_LIST_OK);
        cannedBodies.put("/api/v2/returns/get_return_detail", GET_RETURN_DETAIL_OK);
        cannedBodies.put("/api/v2/returns/confirm", RETURN_SN_OK);
        cannedBodies.put("/api/v2/returns/dispute", DISPUTE_OK);
        cannedBodies.put("/api/v2/returns/get_available_solutions", GET_AVAILABLE_SOLUTIONS_OK);
        cannedBodies.put("/api/v2/returns/offer", RETURN_SN_OK);
        cannedBodies.put("/api/v2/returns/accept_offer", RETURN_SN_OK);
        cannedBodies.put("/api/v2/returns/convert_image", CONVERT_IMAGE_OK);
        cannedBodies.put("/api/v2/returns/upload_proof", VOID_OK);
        cannedBodies.put("/api/v2/returns/query_proof", QUERY_PROOF_OK);
        cannedBodies.put("/api/v2/returns/get_return_dispute_reason", GET_RETURN_DISPUTE_REASON_OK);
        cannedBodies.put("/api/v2/returns/cancel_dispute", CANCEL_DISPUTE_OK);
        cannedBodies.put("/api/v2/returns/get_shipping_carrier", GET_SHIPPING_CARRIER_OK);
        cannedBodies.put("/api/v2/returns/upload_shipping_proof", UPLOAD_SHIPPING_PROOF_OK);
        cannedBodies.put("/api/v2/returns/get_reverse_tracking_info",
                GET_REVERSE_TRACKING_INFO_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
        if (pngFile != null) {
            Files.deleteIfExists(pngFile);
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

    private ShopeeReturnsApi api() {
        return new ShopeeReturnsApi(newClient());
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
    void getReturnListEndToEnd() {
        GetReturnListRequest req = GetReturnListRequest.builder()
                .pageNo(1L)
                .pageSize(10L)
                .createTimeFrom(1655392442L)
                .createTimeTo(1655392542L)
                .updateTimeFrom(1655392442L)
                .updateTimeTo(1655392542L)
                .status("REQUESTED")
                .negotiationStatus("TERMINATED")
                .sellerProofStatus("PENDING")
                .sellerCompensationStatus("NOT_REQUIRED")
                .build();
        ShopeeApiResponse<GetReturnListResult> resp =
                api().getReturnList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetReturnListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(1, data.getReturnList().size());
        GetReturnListResult.ReturnEntry r = data.getReturnList().get(0);
        assertEquals("200203171852695", r.getReturnSn());
        assertEquals("PHYSICAL_DMG", r.getReason());
        assertEquals(Double.valueOf(1409.0), r.getRefundAmount());
        assertEquals("SGD", r.getCurrency());
        assertEquals(Long.valueOf(1580721513L), r.getCreateTime());
        assertEquals("CANCELLED", r.getStatus());
        assertEquals("RNSHS00177569", r.getTrackingNumber());
        assertEquals(Arrays.asList("UNKNOWN"), r.getDisputeReason());
        assertEquals(Boolean.TRUE, r.getNeedsLogistics());
        assertEquals("abcdefg", r.getUser().getUsername());
        assertEquals(1, r.getItem().size());
        assertEquals(Long.valueOf(2147533133L), r.getItem().get(0).getItemId());
        assertEquals("USB", r.getItem().get(0).getItemSku());
        assertEquals("RED", r.getItem().get(0).getVariationSku());
        assertEquals("200203C6W0AR27", r.getOrderSn());
        assertEquals("PENDING_RESPOND", r.getNegotiationStatus());
        assertEquals("RRAOC", r.getReturnRefundType());
        assertEquals(Integer.valueOf(0), r.getReturnSolution());
        assertEquals(Boolean.FALSE, r.getIsSellerArrange());
        assertEquals("seller_validation", r.getValidationType());
        assertEquals(Integer.valueOf(3), r.getIsArrivedAtWarehouse());
        assertEquals(1, r.getFollowUpActionList().size());
        assertEquals(Long.valueOf(2700126223L),
                r.getFollowUpActionList().get(0).getItemId());
        assertEquals("PENDING_REQUEST", r.getSellerCompensationStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/returns/get_return_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
        assertEquals("1655392442", q.get("create_time_from"));
        assertEquals("1655392542", q.get("create_time_to"));
        assertEquals("REQUESTED", q.get("status"));
        assertEquals("TERMINATED", q.get("negotiation_status"));
        assertEquals("PENDING", q.get("seller_proof_status"));
        assertEquals("NOT_REQUIRED", q.get("seller_compensation_status"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getReturnDetailEndToEnd() {
        GetReturnDetailRequest req =
                GetReturnDetailRequest.builder().returnSn("2206150VT13E3MQ").build();
        ShopeeApiResponse<GetReturnDetailResult> resp =
                api().getReturnDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetReturnDetailResult data = resp.requireData();
        assertEquals("2206140TA5PM808", data.getReturnSn());
        assertEquals("NOT_RECEIPT", data.getReason());
        assertEquals(Double.valueOf(13.97), data.getRefundAmount());
        assertEquals("ACCEPTED", data.getStatus());
        assertEquals(Boolean.FALSE, data.getNeedsLogistics());
        assertEquals("gwlsg01", data.getUser().getUsername());
        assertEquals(1, data.getItem().size());
        assertEquals(Double.valueOf(12.34), data.getItem().get(0).getRefundAmount());
        assertEquals("[Self collection point] Orange macaron",
                data.getItem().get(0).getName());
        assertEquals(1, data.getActivity().size());
        assertEquals("BUNDLE", data.getActivity().get(0).getActivityType());
        assertEquals(Long.valueOf(12345678L),
                data.getActivity().get(0).getItems().get(0).getItemId());
        assertEquals("PENDING", data.getSellerProof().getSellerProofStatus());
        assertEquals(Long.valueOf(1655438336L),
                data.getSellerProof().getSellerEvidenceDeadline());
        assertEquals(Double.valueOf(100.0),
                data.getSellerCompensation().getCompensationAmount());
        assertEquals("RETURN_REFUND", data.getNegotiation().getLatestSolution());
        assertEquals(Double.valueOf(12.34), data.getNegotiation().getLatestOfferAmount());
        assertEquals("LOGISTICS_REQUEST_CREATED", data.getLogisticsStatus());
        // doc sample key is reverse_logistic_status (singular)
        assertEquals("LOGISTICS_REQUEST_CREATED", data.getReverseLogisticStatus());
        assertEquals("BLOCK 106, HENDERSON CRESCENT",
                data.getReturnPickupAddress().getAddress());
        assertEquals("SG", data.getReturnPickupAddress().getRegion());
        assertEquals("0928000886", data.getVirtualContactNumber());
        assertEquals("66668888", data.getPackageQueryNumber());
        assertEquals("SGC", data.getReturnAddress().getWhsId());
        assertEquals(Boolean.TRUE, data.getIsSellerArrange());
        assertEquals(Boolean.TRUE, data.getIsShippingProofMandatory());
        assertEquals(Boolean.FALSE, data.getHasUploadedShippingProof());
        assertEquals("test_reverse_logistic_channel_name",
                data.getReverseLogisticChannelName());
        assertEquals(1, data.getFollowUpActionList().size());
        assertEquals(1, data.getBuyerVideos().size());
        assertEquals("https://play-ws.vod.shopee.com/api/v4/11110158/mms/sg-11110158-6jrnk-lf6a3juz7hw96f.ori.mp4",
                data.getBuyerVideos().get(0).getVideoUrl());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2206150VT13E3MQ", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void confirmEndToEnd() {
        ConfirmRequest req = ConfirmRequest.builder().returnSn("200203171852695").build();
        ShopeeApiResponse<ReturnSnResult> resp = api().confirm(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("211101140608253", resp.requireData().getReturnSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/confirm", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"200203171852695\""), c.body);
    }

    @Test
    void disputeEndToEnd() {
        DisputeRequest.DisputeImageModuleEntry module =
                new DisputeRequest.DisputeImageModuleEntry(1,
                        "Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill).",
                        Arrays.asList(
                                "https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_e9c9e5473d3345d08671a8cc3bc1a6de.jpg",
                                "https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1733e9f051994b56ae748d4ebd40d0ee.jpg"));
        DisputeRequest req = DisputeRequest.builder()
                .returnSn("24112301K66SQXM")
                .email("test@example.com")
                .disputeReasonId(50)
                .imageList(Arrays.asList(module))
                .disputeTextReason("Received return item(s), buyer's claim incorrect")
                .build();
        ShopeeApiResponse<DisputeResult> resp = api().dispute(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        DisputeResult data = resp.requireData();
        assertEquals("200203171852695", data.getReturnSn());
        assertEquals("dispute return success", data.getMsg());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/dispute", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"24112301K66SQXM\""), c.body);
        assertTrue(c.body.contains("\"email\":\"test@example.com\""), c.body);
        assertTrue(c.body.contains("\"dispute_reason_id\":50"), c.body);
        assertTrue(c.body.contains("\"module_index\":1"), c.body);
        assertTrue(c.body.contains("\"dispute_text_reason\""), c.body);
    }

    @Test
    void getAvailableSolutionsEndToEnd() {
        GetAvailableSolutionsRequest req =
                GetAvailableSolutionsRequest.builder().returnSn("220106202649696").build();
        ShopeeApiResponse<GetAvailableSolutionsResult> resp =
                api().getAvailableSolutions(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAvailableSolutionsResult data = resp.requireData();
        assertEquals("220106202649696", data.getReturnSn());
        assertEquals(Boolean.TRUE, data.getOfferReturnRefund().getEligibility());
        assertEquals(Double.valueOf(15.0), data.getOfferReturnRefund().getMaxRefundAmount());
        assertEquals(Double.valueOf(5.0), data.getOfferReturnRefund().getMinRefundAmount());
        assertEquals(Double.valueOf(10.0), data.getOfferRefund().getMaxRefundAmount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("220106202649696", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void offerEndToEnd() {
        OfferRequest req = OfferRequest.builder()
                .returnSn("211101140608253")
                .proposedSolution("RETURN_REFUND")
                .proposedAdjustedRefundAmount(100.0)
                .build();
        ShopeeApiResponse<ReturnSnResult> resp = api().offer(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("211101140608253", resp.requireData().getReturnSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/offer", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"proposed_solution\":\"RETURN_REFUND\""), c.body);
        assertTrue(c.body.contains("\"proposed_adjusted_refund_amount\":100.0"), c.body);
    }

    @Test
    void acceptOfferEndToEnd() {
        AcceptOfferRequest req =
                AcceptOfferRequest.builder().returnSn("211101140608253").build();
        ShopeeApiResponse<ReturnSnResult> resp =
                api().acceptOffer(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("211101140608253", resp.requireData().getReturnSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/accept_offer", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"211101140608253\""), c.body);
    }

    @Test
    void convertImageEndToEnd() {
        ConvertImageRequest req = ConvertImageRequest.builder()
                .returnSn("220707155172370")
                .filePath(pngFile.toString())
                .build();
        ShopeeApiResponse<ConvertImageResult> resp =
                api().convertImage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ConvertImageResult data = resp.requireData();
        assertEquals("https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png",
                data.getUrl());
        assertNotNull(data.getThumbnail());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/convert_image", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.startsWith("multipart/form-data"), String.valueOf(c.contentType));
        assertTrue(c.body.contains("name=\"return_sn\""), c.body);
        assertTrue(c.body.contains("220707155172370"), c.body);
        assertTrue(c.body.contains("name=\"file\""), c.body);
    }

    @Test
    void uploadProofEndToEnd() {
        UploadProofRequest.PhotoEntry photo =
                new UploadProofRequest.PhotoEntry(
                        "https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png",
                        "https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png");
        UploadProofRequest req = UploadProofRequest.builder()
                .returnSn("211019111701669")
                .photo(Arrays.asList(photo))
                .description("test")
                .build();
        ShopeeApiResponse<Void> resp = api().uploadProof(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.requireData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/upload_proof", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"211019111701669\""), c.body);
        assertTrue(c.body.contains("\"description\":\"test\""), c.body);
        assertTrue(c.body.contains("\"thumbnail\":\""), c.body);
    }

    @Test
    void queryProofEndToEnd() {
        QueryProofRequest req = QueryProofRequest.builder().returnSn("123456").build();
        ShopeeApiResponse<QueryProofResult> resp =
                api().queryProof(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        QueryProofResult data = resp.requireData();
        assertEquals(1, data.getImage().size());
        assertEquals("", data.getImage().get(0).getUrl());
        assertEquals(1, data.getVideo().size());
        assertEquals("", data.getDescription());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("123456", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getReturnDisputeReasonEndToEnd() {
        GetReturnDisputeReasonRequest req =
                GetReturnDisputeReasonRequest.builder().returnSn("24112301K66SQXM").build();
        ShopeeApiResponse<GetReturnDisputeReasonResult> resp =
                api().getReturnDisputeReason(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetReturnDisputeReasonResult data = resp.requireData();
        assertEquals(4, data.getDisputeReasonList().size());
        GetReturnDisputeReasonResult.DisputeReasonEntry first =
                data.getDisputeReasonList().get(0);
        assertEquals(Integer.valueOf(50), first.getDisputeReason());
        assertNotNull(first.getDisputeRequirement());
        assertEquals(4, first.getEvidenceModuleList().size());
        assertEquals(Integer.valueOf(1),
                first.getEvidenceModuleList().get(0).getModuleIndex());
        assertEquals(Boolean.TRUE, first.getEvidenceModuleList().get(0).getIsRequired());
        assertEquals(3, first.getSampleEvidence().size());
        assertEquals(Integer.valueOf(1), first.getSampleEvidence().get(0).getType());
        assertTrue(first.getSampleEvidence().get(0).getUrl().endsWith(".jpg"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("24112301K66SQXM", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void cancelDisputeEndToEnd() {
        CancelDisputeRequest req = CancelDisputeRequest.builder()
                .returnSn("2412100F5217W3H")
                .email("test@example.com")
                .build();
        ShopeeApiResponse<CancelDisputeResult> resp =
                api().cancelDispute(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CancelDisputeResult data = resp.requireData();
        assertEquals("2412100F5217W3H", data.getReturnSn());
        assertEquals("SUCCESS", data.getMessage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/cancel_dispute", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"2412100F5217W3H\""), c.body);
        assertTrue(c.body.contains("\"email\":\"test@example.com\""), c.body);
    }

    @Test
    void getShippingCarrierEndToEnd() {
        GetShippingCarrierRequest req =
                GetShippingCarrierRequest.builder().returnSn("2206150VT13E3MQ").build();
        ShopeeApiResponse<GetShippingCarrierResult> resp =
                api().getShippingCarrier(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingCarrierResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getIsShippingProofMandatory());
        assertEquals(Boolean.FALSE, data.getHasUploadedSellerArrangeProof());
        assertEquals(1, data.getShippingProofTemplate().size());
        assertEquals(Boolean.TRUE,
                data.getShippingProofTemplate().get(0).getIsTrackingNumberRequired());
        assertEquals(Boolean.TRUE,
                data.getShippingProofTemplate().get(0).getIsShippingImageFileMandatory());
        assertEquals(1, data.getReverseLogisticsCarrierList().size());
        assertEquals(Long.valueOf(0L),
                data.getReverseLogisticsCarrierList().get(0).getReverseLogisticsCarrierId());
        assertEquals("test_reverse_logistics_carrier_name",
                data.getReverseLogisticsCarrierList().get(0).getReverseLogisticsCarrierName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2206150VT13E3MQ", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void uploadShippingProofEndToEnd() {
        UploadShippingProofRequest req = UploadShippingProofRequest.builder()
                .returnSn("200203171852695")
                .reverseLogisticsCarrierId(4000L)
                .reverseLogisticsCarrierName("J&T Express")
                .trackingNumber("JNT123456789")
                .imageIdList(Arrays.asList(
                        new UploadShippingProofRequest.ImageIdEntry("img-001"),
                        new UploadShippingProofRequest.ImageIdEntry("img-002")))
                .remarks("")
                .build();
        ShopeeApiResponse<Void> resp =
                api().uploadShippingProof(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.requireData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/returns/upload_shipping_proof", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"return_sn\":\"200203171852695\""), c.body);
        assertTrue(c.body.contains("\"reverse_logistics_carrier_id\":4000"), c.body);
        assertTrue(c.body.contains("\"reverse_logistics_carrier_name\":\"J&T Express\""), c.body);
        assertTrue(c.body.contains("\"tracking_number\":\"JNT123456789\""), c.body);
        assertTrue(c.body.contains("\"image_id\":\"img-001\""), c.body);
        assertTrue(c.body.contains("\"image_id\":\"img-002\""), c.body);
    }

    @Test
    void getReverseTrackingInfoEndToEnd() {
        GetReverseTrackingInfoRequest req =
                GetReverseTrackingInfoRequest.builder().returnSn("2206150VT13E3MQ").build();
        ShopeeApiResponse<GetReverseTrackingInfoResult> resp =
                api().getReverseTrackingInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetReverseTrackingInfoResult data = resp.requireData();
        assertEquals("2206150VT13E3MQ", data.getReturnSn());
        assertEquals(Integer.valueOf(0), data.getReturnRefundRequestType());
        assertEquals("seller_validation", data.getValidationType());
        assertEquals("LOGISTICS_REQUEST_CREATED", data.getReverseLogisticsStatus());
        assertEquals(Long.valueOf(1740728119L), data.getReverseLogisticsUpdateTime());
        // doc sample returns these timestamps as strings
        assertEquals("1740728121", data.getEstimatedDeliveryDateMax());
        assertEquals("1740626000", data.getEstimatedDeliveryDateMin());
        assertEquals("MY257829361436J", data.getTrackingNumber());
        assertEquals(1, data.getTrackingInfo().size());
        assertEquals("Parcel has been picked up by our logistics partner",
                data.getTrackingInfo().get(0).getTrackingDescription());
        assertEquals(1, data.getTrackingInfo().get(0).getEpopImageList().size());
        assertNull(data.getPostReturnLogisticsStatus());
        assertNull(data.getRtsTrackingNumber());
        assertNull(data.getCollectionPinCode());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2206150VT13E3MQ", q.get("return_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void getReturnListRejectsMissingFilter() {
        assertThrows(IllegalArgumentException.class, () ->
                GetReturnListRequest.builder()
                        .pageNo(1L)
                        .pageSize(10L)
                        .createTimeFrom(1655392442L)
                        .createTimeTo(1655392542L)
                        .updateTimeFrom(1655392442L)
                        .updateTimeTo(1655392542L)
                        .build());
    }

    @Test
    void disputeRejectsMissingImageList() {
        assertThrows(IllegalArgumentException.class, () ->
                DisputeRequest.builder()
                        .returnSn("24112301K66SQXM")
                        .email("test@example.com")
                        .disputeReasonId(50)
                        .disputeTextReason("reason")
                        .build());
    }

    @Test
    void offerRejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () ->
                OfferRequest.builder()
                        .returnSn("211101140608253")
                        .proposedSolution("REFUND")
                        .proposedAdjustedRefundAmount(-1.0)
                        .build());
    }

    @Test
    void convertImageRejectsUnsupportedExtension() {
        assertThrows(IllegalArgumentException.class, () ->
                ConvertImageRequest.builder()
                        .returnSn("220707155172370")
                        .filePath("D:\\nonexistent\\proof.bmp")
                        .build());
    }

    @Test
    void convertImageRejectsOversizedFile() {
        byte[] oversized = new byte[(int) (ConvertImageRequest.MAX_FILE_SIZE + 1)];
        ShopeeApiException ex = assertThrows(ShopeeApiException.class, () ->
                ConvertImageRequest.builder()
                        .returnSn("220707155172370")
                        .fileName("proof.png")
                        .fileBytes(oversized)
                        .build());
        assertEquals("file_too_large", ex.getErrorCode());
    }

    @Test
    void uploadShippingProofRejectsMoreThanThreeImages() {
        assertThrows(IllegalArgumentException.class, () ->
                UploadShippingProofRequest.builder()
                        .returnSn("200203171852695")
                        .reverseLogisticsCarrierId(4000L)
                        .reverseLogisticsCarrierName("J&T Express")
                        .trackingNumber("JNT123456789")
                        .imageIdList(Arrays.asList(
                                new UploadShippingProofRequest.ImageIdEntry("img-001"),
                                new UploadShippingProofRequest.ImageIdEntry("img-002"),
                                new UploadShippingProofRequest.ImageIdEntry("img-003"),
                                new UploadShippingProofRequest.ImageIdEntry("img-004")))
                        .remarks("")
                        .build());
    }

    @Test
    void uploadProofRejectsMissingDescription() {
        assertThrows(IllegalArgumentException.class, () ->
                UploadProofRequest.builder()
                        .returnSn("211019111701669")
                        .photo(Arrays.asList(
                                new UploadProofRequest.PhotoEntry("url", "thumb")))
                        .build());
    }
}