package io.github.liroxlabs.shopee.api.logistics;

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
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.logistics.model.request.BatchShipOrderRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.BatchUpdateTpfWarehouseTrackingStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.BookingEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.CheckPolygonUpdateStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.CreateBookingShippingDocumentRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.CreateShippingDocumentJobRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.CreateShippingDocumentRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DeleteAddressRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DeleteSpecialOperatingHourRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadBookingShippingDocumentRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadShippingDocumentJobFilelinkRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadShippingDocumentJobRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadShippingDocumentRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadToLabelFilelinkRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.DownloadToLabelRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingShippingDocumentDataInfoRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingShippingDocumentParameterRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingShippingDocumentResultRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingShippingParameterRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingTrackingInfoRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetBookingTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetMassShippingParameterRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetMassTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetShippingDocumentDataInfoRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetShippingDocumentJobStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetShippingDocumentParameterRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetShippingDocumentResultRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetShippingParameterRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetTrackingInfoRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.GetTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.MassShipOrderRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.PackageNumberEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.PickupShippingInfo;
import io.github.liroxlabs.shopee.api.logistics.model.request.RecipientAddressInfoEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.ShipBookingRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.ShipOrderRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.ShippingDocumentOrderEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetAddressConfigRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetMartPackagingInfoRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetOrderCountLimitOutsideInstantOperatingTimeRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetPauseStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UnpackagedSkuRequestEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateAddressRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateChannelRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateOperatingHoursRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateSelfCollectionOrderLogisticsRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateShippingOrderRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UpdateTrackingStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.UploadServiceablePolygonRequest;
import io.github.liroxlabs.shopee.api.logistics.model.response.BatchShipOrderResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.BatchUpdateTpfWarehouseTrackingStatusResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.BookingTrackingNumberResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.CheckPolygonUpdateStatusResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.CreateBookingShippingDocumentResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.CreateShippingDocumentJobResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.CreateShippingDocumentResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.FileLinkResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetAddressListResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetBookingShippingDocumentDataInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetBookingShippingDocumentParameterResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetBookingShippingDocumentResultResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetBookingShippingParameterResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetBookingTrackingInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetChannelListResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetMassShippingParameterResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetMassTrackingNumberResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetOperatingHourRestrictionsResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetOperatingHoursResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetOrderCountLimitOutsideInstantOperatingTimeResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetShippingDocumentDataInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetShippingDocumentJobStatusResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetShippingDocumentParameterResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetShippingDocumentResultResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetShippingParameterResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetTrackingInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.GetTrackingNumberResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.MassShipOrderResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.MartPackagingInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.PauseStatusResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.SetOrderCountLimitOutsideInstantOperatingTimeResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.UpdateChannelResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.UpdateOperatingHoursResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.UpdateTrackingStatusResult;
import io.github.liroxlabs.shopee.api.logistics.model.response.UploadServiceablePolygonResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.liroxlabs.shopee.api.logistics.model.common.DayOperatingHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingDimensionEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingFeeEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpecialDayHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpecialOperatingHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.WeeklyOperatingHoursEntry;

/**
 * End-to-end tests of the logistics module against a local
 * {@link HttpServer}: verifies the exact wire shape (GET query params,
 * JSON / multipart / binary bodies) and the response envelope variants
 * (standard {@code response} wrapper, flat top-level payload, raw
 * binary downloads). All fixtures come from the official doc samples
 * (placeholders {@code "-"} normalized to {@code ""}).
 */
class ShopeeLogisticsApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples, normalized)
    // ------------------------------------------------------------------

    private static final String GET_SHIPPING_PARAM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"info_needed\":{\"dropoff\":[],"
                    + "\"pickup\":[\"address_id\",\"pickup_time_id\"]},\"dropoff\":null,"
                    + "\"pickup\":{\"address_list\":[{\"address_id\":123,\"region\":\"SG\","
                    + "\"state\":\"\",\"city\":\"\",\"district\":\"\",\"town\":\"\",\"address\":\"\","
                    + "\"zipcode\":\"40009\",\"address_flag\":[\"default_address\",\"pickup_address\","
                    + "\"return_address\"],\"time_slot_list\":null},"
                    + "{\"address_id\":234,\"region\":\"SG\",\"state\":\"\",\"city\":\"\","
                    + "\"district\":\"\",\"town\":\"\",\"address\":\"hhh, #34\",\"zipcode\":\"xxx\","
                    + "\"address_flag\":[],\"time_slot_list\":null}]}},"
                    + "\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\"}";

    private static final String GET_MASS_SHIPPING_PARAM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32bcee492460a0c6f610ab401:01000259bd426768:000000195ef6df10\","
                    + "\"response\":{\"info_needed\":{\"dropoff\":[],"
                    + "\"pickup\":[\"address_id\",\"pickup_time_id\"]},"
                    + "\"dropoff\":{\"branch_list\":null},"
                    + "\"pickup\":{\"address_list\":[{\"address\":\"112 Nguyen Du\","
                    + "\"address_flag\":[],\"address_id\":200000001,\"city\":\"Quan 1\","
                    + "\"district\":\"Phuong Ben Thanh\",\"region\":\"VN\","
                    + "\"state\":\"TP. Ho Chi Minh\",\"time_slot_list\":"
                    + "[{\"date\":1737018000,\"pickup_time_id\":\"1737018000\"},"
                    + "{\"date\":1737104400,\"pickup_time_id\":\"1737104400\"}]}]},"
                    + "\"success_list\":[{\"package_number\":\"OFG192433821205164\"}],"
                    + "\"fail_list\":[{\"package_number\":\"OFG192433773204150\","
                    + "\"fail_reason\":\"Package is not under the specified fulfilment channel\"}]}}";

    private static final String VOID_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\"}";

    private static final String MASS_SHIP_ORDER_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32deed04cc72ddcb0da0c5301:010002a07d0bfcf4:0000007fae5e5a35\","
                    + "\"response\":{\"fail_list\":[{\"fail_reason\":"
                    + "\"Package is not under the specified fulfilment channel\","
                    + "\"package_number\":\"OFG192433773204150\"}],"
                    + "\"success_list\":[{\"package_number\":\"OFG192433821205164\"}]}}";

    private static final String GET_TRACKING_NUMBER_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"tracking_number\":\"MY200448706479IT\","
                    + "\"first_mile_tracking_number\":\"CNF877146678717210312\"},"
                    + "\"request_id\":\"9d07076ffda5407bb7c559f0b82ed91e\"}";

    private static final String GET_MASS_TRACKING_NUMBER_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f32c4a856160b267936ce7f001:0100029794634be6:00000008c9316e17\","
                    + "\"response\":{\"fail_list\":[],\"success_list\":"
                    + "[{\"first_mile_tracking_number\":\"\",\"hint\":\"\","
                    + "\"package_number\":\"OFG121578896133442\",\"pickup_code\":\"\","
                    + "\"tracking_number\":\"811000835390\"}]}}";

    private static final String GET_SHIPPING_DOC_PARAM_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"order_sn\":\"201214JASXYXY6\","
                    + "\"package_number\":\"OFG38027870177402\","
                    + "\"suggest_shipping_document_type\":\"NORMAL_AIR_WAYBILL\","
                    + "\"selectable_shipping_document_type\":[\"NORMAL_AIR_WAYBILL\","
                    + "\"THERMAL_AIR_WAYBILL\"],\"fail_error\":\"\",\"fail_message\":\"\"}]}},"
                    + "\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\"}";

    private static final String CREATE_SHIPPING_DOC_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"order_sn\":\"201214JASXYXY6\","
                    + "\"package_number\":\"OFG38027870177402\",\"fail_error\":\"\","
                    + "\"fail_message\":\"\"}]}},"
                    + "\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\"}";

    private static final String GET_SHIPPING_DOC_RESULT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"order_sn\":\"201214JASXYXY6\","
                    + "\"package_number\":\"OFG38027870177402\",\"status\":\"READY\","
                    + "\"fail_error\":\"\",\"fail_message\":\"\"}]}},"
                    + "\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\"}";

    private static final String GET_SHIPPING_DOC_DATA_INFO_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"recipient_address_info\":{\"key\":\"name\","
                    + "\"image\":\"data:image/png;base64,QUJD\"},"
                    + "\"shipping_document_info\":{\"cod\":false,\"cod_amount\":\"0\","
                    + "\"order_weight\":500,\"logistics_channel_id\":4000,"
                    + "\"shipping_carrier\":\"Standard Delivery\",\"service_code\":\"\","
                    + "\"first_mile_name\":\"\",\"last_mile_name\":\"\",\"goods_to_declare\":false,"
                    + "\"lane_code\":\"\",\"warehouse_address\":\"\",\"warehouse_id\":\"\","
                    + "\"tracking_number\":\"MY200448706479IT\"}},"
                    + "\"request_id\":\"862fc4d77de74edf9bf045c7650f1988\"}";

    private static final String GET_TRACKING_INFO_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"order_sn\":\"201214JASXYXY6\","
                    + "\"package_number\":\"OFG38027870177402\",\"logistics_status\":\"PICKED_UP\","
                    + "\"tracking_info\":[{\"update_time\":1587375600,"
                    + "\"description\":\"Your parcel is ready to ship from the seller\","
                    + "\"logistics_status\":\"PICKED_UP\"}]}},"
                    + "\"request_id\":\"862fc4d77de74edf9bf045c7650f1988\"}";

    private static final String TO_LABEL_FILELINK_OK =
            "{\"file_link\":\"https://cf.shopee.com/waybill/to_label_1.pdf\"}";

    private static final String CREATE_SHIPPING_DOC_JOB_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"job_id\":\"job-0001\","
                    + "\"success_id_list\":[\"OFG192433821205164\"],"
                    + "\"fail_list\":[{\"id\":\"OFG192433773204150\","
                    + "\"fail_error\":\"logistics.package_not_exist\","
                    + "\"fail_message\":\"The package is not exist.\"}]}},"
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\"}";

    private static final String GET_SHIPPING_DOC_JOB_STATUS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"job_id\":\"job-0001\",\"job_name\":\"waybill_job.pdf\","
                    + "\"job_status\":\"READY\"},"
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\"}";

    private static final String JOB_FILELINK_OK =
            "{\"file_link\":\"https://cf.shopee.com/waybill/job_0001.pdf\"}";

    private static final String GET_ADDRESS_LIST_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"show_pickup_address\":false,\"address_list\":"
                    + "[{\"address_id\":1173,\"region\":\"TH\",\"state\":\"Kalasin\","
                    + "\"city\":\"Huai Phung\",\"address\":\"unit 1, building 2\",\"zipcode\":\"46240\","
                    + "\"district\":\"\",\"town\":\"\",\"address_type\":[]},"
                    + "{\"address_id\":1191,\"region\":\"TH\",\"state\":\"Chonburi\","
                    + "\"city\":\"Koh Samui\",\"address\":\"unit 123\",\"zipcode\":\"20120\","
                    + "\"district\":\"\",\"town\":\"\",\"address_type\":[\"PICK_UP_ADDRESS\","
                    + "\"RETURN_ADDRESS\"]}]},"
                    + "\"request_id\":\"675015f4f59943a39f2f69c22da431f8\"}";

    private static final String GET_CHANNEL_LIST_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"logistics_channel_list\":"
                    + "[{\"logistics_channel_id\":4000,\"logistics_channel_name\":\"Standard Local\","
                    + "\"cod_enabled\":true,\"enabled\":true,\"fee_type\":\"SIZE_INPUT\","
                    + "\"force_enable\":false,\"mask_channel_id\":0,\"support_cross_border\":false,"
                    + "\"block_seller_cover_shipping_fee\":false,"
                    + "\"seller_logistic_has_configuration\":null,"
                    + "\"logistics_capability\":{\"seller_logistics\":false},"
                    + "\"logistics_description\":\"\",\"size_list\":[],"
                    + "\"weight_limit\":{\"item_max_weight\":30,\"item_min_weight\":0},"
                    + "\"volume_limit\":{\"item_max_volume\":0,\"item_min_volume\":0},"
                    + "\"item_max_dimension\":{\"height\":150,\"width\":150,\"length\":150,"
                    + "\"unit\":\"cm\",\"dimension_sum\":450},"
                    + "\"service_type_identifier\":\"regular\",\"support_pause\":true},"
                    + "{\"logistics_channel_id\":40029,\"logistics_channel_name\":\"Shopee Self Pick-up\","
                    + "\"cod_enabled\":true,\"enabled\":true,\"fee_type\":\"SIZE_INPUT\","
                    + "\"force_enable\":false,\"mask_channel_id\":0,\"support_cross_border\":false,"
                    + "\"block_seller_cover_shipping_fee\":false,"
                    + "\"seller_logistic_has_configuration\":null,"
                    + "\"logistics_capability\":{\"seller_logistics\":false},"
                    + "\"logistics_description\":\"\",\"size_list\":[],"
                    + "\"weight_limit\":{\"item_max_weight\":80,\"item_min_weight\":0},"
                    + "\"volume_limit\":{\"item_max_volume\":0,\"item_min_volume\":0},"
                    + "\"item_max_dimension\":{\"height\":100,\"width\":100,\"length\":100,"
                    + "\"unit\":\"cm\",\"dimension_sum\":300},"
                    + "\"service_type_identifier\":\"self_pickup\",\"support_pause\":false}]}},"
                    + "\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\"}";

    private static final String UPDATE_CHANNEL_OK =
            "{\"request_id\":\"df17f35abb4244938b22a675211dc99c\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"shop_id\":123123,\"enabled\":true,\"cod_enabled\":false,"
                    + "\"logistics_channel_id\":14623,\"is_multi_warehouse\":true,"
                    + "\"update_channels\":[{\"channel_id\":1000,\"channel_display_name\":\"\","
                    + "\"unsupport_warehouse\":[{\"warehouse_id\":1,\"warehouse_name\":\"abc\"}]}],"
                    + "\"auto_call_driver_setting\":{\"auto_call_driver_enabled\":true,"
                    + "\"preparation_time\":10}}}";

    private static final String PAUSE_STATUS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"c955f5939580785debf7aaec62ec8d07\","
                    + "\"response\":{\"is_paused\":true,\"pause_end_time\":1773401096,"
                    + "\"remaining_pause_quota\":0}}";

    private static final String GET_OPERATING_HOURS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"regular_operating_hour\":{\"monday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"tuesday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"wednesday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"thursday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"friday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"saturday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"sunday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"public_holiday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"}},"
                    + "\"instant_operating_hour\":{\"monday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"tuesday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"wednesday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"thursday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"friday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"saturday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"sunday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"},\"public_holiday\":{\"start_time\":\"09:00\","
                    + "\"end_time\":\"18:30\"}},"
                    + "\"special_operating_hour\":{\"name\":\"3.3 Campaign\",\"start_date\":\"2025-03-03\","
                    + "\"end_date\":\"2025-03-05\",\"operating_hours\":"
                    + "[{\"date\":\"2025-03-03\",\"start_time\":\"00:00\",\"end_time\":\"23:30\","
                    + "\"enable\":true}]},"
                    + "\"instant_order_cutoff_time_buffer_list\":"
                    + "[{\"id\":\"instant_prio\",\"display_name\":\"Instant Prio\",\"buffer\":60},"
                    + "{\"id\":\"instant\",\"display_name\":\"Instant\",\"buffer\":180}]},"
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\"}";

    private static final String GET_OPERATING_HOUR_RESTRICTIONS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"regular_operating_hour_restrictions\":{"
                    + "\"minimum_working_days_in_week\":5,\"working_day_config\":{"
                    + "\"monday\":{\"mandatory\":true,\"minimum_operating_hour\":6,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"tuesday\":{\"mandatory\":true,\"minimum_operating_hour\":6,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"wednesday\":{\"mandatory\":true,\"minimum_operating_hour\":6,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"thursday\":{\"mandatory\":true,\"minimum_operating_hour\":6,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"friday\":{\"mandatory\":true,\"minimum_operating_hour\":6,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"saturday\":{\"mandatory\":false,\"minimum_operating_hour\":0,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"sunday\":{\"mandatory\":false,\"minimum_operating_hour\":0,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false},"
                    + "\"public_holiday\":{\"mandatory\":false,\"minimum_operating_hour\":0,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false}}},"
                    + "\"special_operating_hour_restrictions\":{\"special_day\":{"
                    + "\"mandatory\":false,\"minimum_operating_hour\":0,"
                    + "\"minimum_start_time\":\"07:00\",\"maximum_start_time\":\"10:00\","
                    + "\"minimum_end_time\":\"16:00\",\"maximum_end_time\":\"21:00\","
                    + "\"operating_24_hour_toggle\":false}}},"
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\"}";

    private static final String UPDATE_OPERATING_HOURS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\","
                    + "\"response\":{\"result_list\":{\"regular_operating_hour\":{\"status\":\"\","
                    + "\"fail_message\":\"\"},\"special_operating_hour\":{\"status\":\"\","
                    + "\"fail_message\":\"\"},\"instant_operating_hour\":{\"status\":\"\","
                    + "\"fail_message\":\"\"},\"shop_collection_operating_hour\":{\"status\":\"\","
                    + "\"fail_message\":\"\"}}}}";

    private static final String GET_ORDER_COUNT_LIMIT_OK =
            "{\"request_id\":\"df17f35abb4244938b22a675211dc99c\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"is_order_limit_enabled\":true,\"order_count_limit\":100}}";

    private static final String SET_ORDER_COUNT_LIMIT_OK =
            "{\"request_id\":\"df17f35abb4244938b22a675211dc99c\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"update_result\":\"succeed\",\"is_order_limit_enabled\":true,"
                    + "\"order_count_limit\":100}}";

    private static final String BATCH_UPDATE_TPF_OK =
            "{\"request_id\":\"e3e3e7f32b90e1a2b73dc8ca69586501\",\"error\":\"\","
                    + "\"message\":\"success\","
                    + "\"response\":{\"success_list\":[{\"order_sn\":\"2003160SXK2A3T\","
                    + "\"package_number\":\"OFG38027870177402\"}],"
                    + "\"fail_list\":[{\"order_sn\":\"201214JASXYXY6\","
                    + "\"package_number\":\"OFG134731496217591\","
                    + "\"fail_error\":\"common.error_server\","
                    + "\"fail_message\":\"Something wrong. Please try later.\"}]}}";

    private static final String BATCH_SHIP_ORDER_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"3dad66f43b8447d282ae6da36626c6b7\","
                    + "\"response\":{\"result_list\":[{\"order_sn\":\"201212DCXHJUIKJ\"},"
                    + "{\"order_sn\":\"201212CXHQWEIKD\"}]}}";

    private static final String UPDATE_TRACKING_STATUS_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e9b086380a7dcdc408cb5ebe2cf38041\","
                    + "\"response\":{\"update_result\":\"succeed\"}}";

    private static final String GET_BOOKING_SHIPPING_PARAM_OK =
            "{\"request_id\":\"2880a5a28510424eaa3288fd941fae2c\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"info_needed\":{\"dropoff\":[],"
                    + "\"pickup\":[\"address_id\",\"pickup_time_id\"]},"
                    + "\"pickup\":{\"address_list\":[{\"region\":\"SG\",\"state\":\"Sarawak\","
                    + "\"city\":\"\",\"district\":\"\",\"town\":\"haha\",\"address\":\"\","
                    + "\"zipcode\":\"50003\",\"address_flag\":[\"pickup_address\"],"
                    + "\"time_slot_list\":[{\"date\":1718341672250,\"time_text\":\"\","
                    + "\"pickup_time_id\":\"slot-1\",\"error\":\"\",\"msg\":\"\"}]}]}}}";

    private static final String GET_BOOKING_TRACKING_NUMBER_OK =
            "{\"request_id\":\"a8e1b94f51d64540bf5762abe7783073\",\"error\":\"\",\"message\":\"\","
                    + "\"tracking_number\":\"MY200448706479IT\"}";

    private static final String GET_BOOKING_DOC_PARAM_OK =
            "{\"request_id\":\"a8e1b94f51d64540bf5762abe7783073\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"booking_sn\":\"201201E81SYYKE\","
                    + "\"suggest_shipping_document_type\":\"THERMAL_AIR_WAYBILL\","
                    + "\"selectable_shipping_document_type\":[\"THERMAL_AIR_WAYBILL\"],"
                    + "\"fail_error\":\"\",\"fail_message\":\"\"}]}}";

    private static final String CREATE_BOOKING_DOC_OK =
            "{\"request_id\":\"a8e1b94f51d64540bf5762abe7783073\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"booking_sn\":\"201201E81SYYKE\","
                    + "\"fail_error\":\"\",\"fail_message\":\"\"}]}}";

    private static final String GET_BOOKING_DOC_RESULT_OK =
            "{\"request_id\":\"a8e1b94f51d64540bf5762abe7783073\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"result_list\":[{\"booking_sn\":\"201201E81SYYKE\","
                    + "\"status\":\"READY\",\"fail_error\":\"\",\"fail_message\":\"\"}]}}";

    private static final String GET_BOOKING_DOC_DATA_INFO_OK =
            "{\"request_id\":\"862fc4d77de74edf9bf045c7650f1988\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"recipient_address_info\":{\"key\":\"name\","
                    + "\"image\":\"data:image/png;base64,QUJD\"},"
                    + "\"shipping_document_info\":{\"booking_weight\":500,"
                    + "\"logistics_channel_id\":28016,\"shipping_carrier\":\"Standard Delivery\","
                    + "\"recipient_sort_code\":{\"first_recipient_sort_code\":\"B-151-ATP-ATP-010\","
                    + "\"second_recipient_sort_code\":\"\",\"third_recipient_sort_code\":\"SAN ROQUE 009\"},"
                    + "\"sender_sort_code\":{\"first_sender_sort_code\":\"\","
                    + "\"second_sender_sort_code\":\"\",\"third_sender_sort_code\":\"\"},"
                    + "\"return_sort_code\":{\"return_first_sort_code\":\"RTS-FM-MAN\"},"
                    + "\"tracking_number\":\"MY200448706479IT\",\"pickup_hub\":\"\","
                    + "\"delivery_hub\":\"\",\"deliver_area\":\"SAN ROQUE 009\","
                    + "\"ec_booking_no\":\"\",\"create_date_ymd_sl\":\"2022-12-05\","
                    + "\"manufacturers_name\":\"\",\"manufacturers_website\":\"\","
                    + "\"is_lm_dg_bool\":0,\"spx_sub_district\":\"\","
                    + "\"spx_receive_station\":{\"spx_first_receive_station\":\"\"},"
                    + "\"zone\":\"\",\"zone_code\":\"\",\"destination_base_code\":\"\","
                    + "\"dg_specific_type\":0}}}";

    private static final String GET_BOOKING_TRACKING_INFO_OK =
            "{\"request_id\":\"862fc4d77de74edf9bf045c7650f1988\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"booking_sn\":\"201214JASXYXY6\","
                    + "\"logistics_status\":\"LOGISTICS_REQUEST_CREATED\","
                    + "\"tracking_info\":[{\"update_time\":1587375600,"
                    + "\"description\":\"Your parcel is ready to ship from the seller\","
                    + "\"logistics_status\":\"PICKED_UP\"}]}}";

    private static final String MART_PACKAGING_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f334afb1ec6b29b57e1285f801\","
                    + "\"response\":{\"enable\":true,"
                    + "\"dimension\":{\"length\":15,\"width\":15,\"height\":15},"
                    + "\"packaging_fee\":{\"value\":100.00}}}";

    private static final String UPLOAD_POLYGON_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"a316752d608baf000b2c73e2e5eed5c8\","
                    + "\"response\":{\"task_id\":\"test_task_id\"}}";

    private static final String CHECK_POLYGON_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"a316752d608baf000b2c73e2e5eed5c8\","
                    + "\"response\":{\"status\":1,\"message\":\"task in progress\"}}";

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

    private static final byte[] WAYBILL_BYTES =
            "%PDF-1.4 fake waybill binary".getBytes(StandardCharsets.US_ASCII);

    private HttpServer server;
    private String host;
    private Path kmlFile;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();
    private final Map<String, byte[]> binaryBodies = new HashMap<String, byte[]>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        kmlFile = Files.createTempFile("polygon", ".kml");
        Files.write(kmlFile,
                "<?xml version=\"1.0\"?><kml><Document><Placemark/></Document></kml>"
                        .getBytes(StandardCharsets.UTF_8));
        cannedBodies.put("/api/v2/logistics/get_shipping_parameter", GET_SHIPPING_PARAM_OK);
        cannedBodies.put("/api/v2/logistics/get_mass_shipping_parameter", GET_MASS_SHIPPING_PARAM_OK);
        cannedBodies.put("/api/v2/logistics/ship_order", VOID_OK);
        cannedBodies.put("/api/v2/logistics/mass_ship_order", MASS_SHIP_ORDER_OK);
        cannedBodies.put("/api/v2/logistics/update_shipping_order", VOID_OK);
        cannedBodies.put("/api/v2/logistics/get_tracking_number", GET_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/logistics/get_mass_tracking_number", GET_MASS_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/logistics/get_shipping_document_parameter", GET_SHIPPING_DOC_PARAM_OK);
        cannedBodies.put("/api/v2/logistics/create_shipping_document", CREATE_SHIPPING_DOC_OK);
        cannedBodies.put("/api/v2/logistics/get_shipping_document_result", GET_SHIPPING_DOC_RESULT_OK);
        binaryBodies.put("/api/v2/logistics/download_shipping_document", WAYBILL_BYTES);
        cannedBodies.put("/api/v2/logistics/get_shipping_document_data_info",
                GET_SHIPPING_DOC_DATA_INFO_OK);
        cannedBodies.put("/api/v2/logistics/get_tracking_info", GET_TRACKING_INFO_OK);
        binaryBodies.put("/api/v2/logistics/download_to_label", WAYBILL_BYTES);
        cannedBodies.put("/api/v2/logistics/download_to_label_filelink", TO_LABEL_FILELINK_OK);
        cannedBodies.put("/api/v2/logistics/create_shipping_document_job", CREATE_SHIPPING_DOC_JOB_OK);
        cannedBodies.put("/api/v2/logistics/get_shipping_document_job_status",
                GET_SHIPPING_DOC_JOB_STATUS_OK);
        binaryBodies.put("/api/v2/logistics/download_shipping_document_job", WAYBILL_BYTES);
        cannedBodies.put("/api/v2/logistics/download_shipping_document_job_filelink", JOB_FILELINK_OK);
        cannedBodies.put("/api/v2/logistics/get_address_list", GET_ADDRESS_LIST_OK);
        cannedBodies.put("/api/v2/logistics/set_address_config", VOID_OK);
        cannedBodies.put("/api/v2/logistics/update_address", VOID_OK);
        cannedBodies.put("/api/v2/logistics/delete_address", VOID_OK);
        cannedBodies.put("/api/v2/logistics/get_channel_list", GET_CHANNEL_LIST_OK);
        cannedBodies.put("/api/v2/logistics/update_channel", UPDATE_CHANNEL_OK);
        cannedBodies.put("/api/v2/logistics/get_pause_status", PAUSE_STATUS_OK);
        cannedBodies.put("/api/v2/logistics/set_pause_status", PAUSE_STATUS_OK);
        cannedBodies.put("/api/v2/logistics/get_operating_hours", GET_OPERATING_HOURS_OK);
        cannedBodies.put("/api/v2/logistics/get_operating_hour_restrictions",
                GET_OPERATING_HOUR_RESTRICTIONS_OK);
        cannedBodies.put("/api/v2/logistics/update_operating_hours", UPDATE_OPERATING_HOURS_OK);
        cannedBodies.put("/api/v2/logistics/delete_special_operating_hour", VOID_OK);
        cannedBodies.put("/api/v2/logistics/get_order_count_limit_outside_instant_operating_time",
                GET_ORDER_COUNT_LIMIT_OK);
        cannedBodies.put("/api/v2/logistics/set_order_count_limit_outside_instant_operating_time",
                SET_ORDER_COUNT_LIMIT_OK);
        cannedBodies.put("/api/v2/logistics/batch_update_tpf_warehouse_tracking_status",
                BATCH_UPDATE_TPF_OK);
        cannedBodies.put("/api/v2/logistics/batch_ship_order", BATCH_SHIP_ORDER_OK);
        cannedBodies.put("/api/v2/logistics/update_tracking_status", UPDATE_TRACKING_STATUS_OK);
        cannedBodies.put("/api/v2/logistics/get_booking_shipping_parameter",
                GET_BOOKING_SHIPPING_PARAM_OK);
        cannedBodies.put("/api/v2/logistics/ship_booking", VOID_OK);
        cannedBodies.put("/api/v2/logistics/get_booking_tracking_number",
                GET_BOOKING_TRACKING_NUMBER_OK);
        cannedBodies.put("/api/v2/logistics/get_booking_shipping_document_parameter",
                GET_BOOKING_DOC_PARAM_OK);
        cannedBodies.put("/api/v2/logistics/create_booking_shipping_document", CREATE_BOOKING_DOC_OK);
        cannedBodies.put("/api/v2/logistics/get_booking_shipping_document_result",
                GET_BOOKING_DOC_RESULT_OK);
        binaryBodies.put("/api/v2/logistics/download_booking_shipping_document", WAYBILL_BYTES);
        cannedBodies.put("/api/v2/logistics/get_booking_shipping_document_data_info",
                GET_BOOKING_DOC_DATA_INFO_OK);
        cannedBodies.put("/api/v2/logistics/get_booking_tracking_info", GET_BOOKING_TRACKING_INFO_OK);
        cannedBodies.put("/api/v2/logistics/get_mart_packaging_info", MART_PACKAGING_OK);
        cannedBodies.put("/api/v2/logistics/set_mart_packaging_info", MART_PACKAGING_OK);
        cannedBodies.put("/api/v2/logistics/upload_serviceable_polygon", UPLOAD_POLYGON_OK);
        cannedBodies.put("/api/v2/logistics/check_polygon_update_status", CHECK_POLYGON_OK);
        cannedBodies.put("/api/v2/logistics/update_self_collection_order_logistics", VOID_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
        if (kmlFile != null) {
            Files.deleteIfExists(kmlFile);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] bin = binaryBodies.get(c.path);
        if (bin != null) {
            ex.getResponseHeaders().add("Content-Type", "application/octet-stream");
            ex.sendResponseHeaders(200, bin.length);
            OutputStream os = ex.getResponseBody();
            os.write(bin);
            os.close();
            return;
        }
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

    private ShopeeLogisticsApi api() {
        return new ShopeeLogisticsApi(newClient());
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
    // batch 1: core shipping chain
    // ------------------------------------------------------------------

    @Test
    void getShippingParameterEndToEnd() {
        GetShippingParameterRequest req = GetShippingParameterRequest.builder()
                .orderSn("201214JASXYXY6")
                .packageNumber("OFG134731496217591")
                .build();
        ShopeeApiResponse<GetShippingParameterResult> resp =
                api().getShippingParameter(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingParameterResult data = resp.requireData();
        assertEquals(Arrays.asList("address_id", "pickup_time_id"),
                data.getInfoNeeded().getPickup());
        assertNull(data.getDropoff());
        assertEquals(2, data.getPickup().getAddressList().size());
        assertEquals(Long.valueOf(123L),
                data.getPickup().getAddressList().get(0).getAddressId());
        assertEquals(Arrays.asList("default_address", "pickup_address", "return_address"),
                data.getPickup().getAddressList().get(0).getAddressFlag());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_shipping_parameter", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("order_sn"));
        assertEquals("OFG134731496217591", q.get("package_number"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getMassShippingParameterEndToEnd() {
        GetMassShippingParameterRequest req = GetMassShippingParameterRequest.builder()
                .logisticsChannelId(4000L)
                .productLocationId("11")
                .packageList("OFG192433821205164", "OFG192433773204150")
                .build();
        ShopeeApiResponse<GetMassShippingParameterResult> resp =
                api().getMassShippingParameter(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMassShippingParameterResult data = resp.requireData();
        assertEquals(Arrays.asList("address_id", "pickup_time_id"),
                data.getInfoNeeded().getPickup());
        assertEquals(2, data.getPickup().getAddressList().get(0).getTimeSlotList().size());
        assertEquals(Long.valueOf(1737018000L),
                data.getPickup().getAddressList().get(0).getTimeSlotList().get(0).getDate());
        assertEquals(1, data.getSuccessList().size());
        assertEquals("OFG192433821205164", data.getSuccessList().get(0).getPackageNumber());
        assertEquals("Package is not under the specified fulfilment channel",
                data.getFailList().get(0).getFailReason());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"logistics_channel_id\":4000"), c.body);
        assertTrue(c.body.contains("\"product_location_id\":\"11\""), c.body);
        assertTrue(c.body.contains("\"package_number\":\"OFG192433821205164\""), c.body);
        assertTrue(c.body.contains("\"package_number\":\"OFG192433773204150\""), c.body);
    }

    @Test
    void shipOrderEndToEnd() {
        ShipOrderRequest req = ShipOrderRequest.builder()
                .orderSn("201214JASXYXY6")
                .packageNumber("OFG134731496217591")
                .build();
        ShopeeApiResponse<Void> resp = api().shipOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.requireData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/ship_order", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"201214JASXYXY6\""), c.body);
        assertTrue(c.body.contains("\"package_number\":\"OFG134731496217591\""), c.body);
    }

    @Test
    void massShipOrderEndToEnd() {
        MassShipOrderRequest req = MassShipOrderRequest.builder()
                .logisticsChannelId(4000L)
                .productLocationId("11")
                .packageList("OFG192433821205164", "OFG192433773204150")
                .build();
        ShopeeApiResponse<MassShipOrderResult> resp =
                api().massShipOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        MassShipOrderResult data = resp.requireData();
        assertEquals("OFG192433821205164", data.getSuccessList().get(0).getPackageNumber());
        assertEquals("Package is not under the specified fulfilment channel",
                data.getFailList().get(0).getFailReason());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/mass_ship_order", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"logistics_channel_id\":4000"), c.body);
    }

    @Test
    void updateShippingOrderEndToEnd() {
        PickupShippingInfo pickup = new PickupShippingInfo();
        pickup.setAddressId(123L);
        pickup.setPickupTimeId("1737018000");
        UpdateShippingOrderRequest req = UpdateShippingOrderRequest.builder()
                .orderSn("201214JASXYXY6")
                .packageNumber("OFG134731496217591")
                .pickup(pickup)
                .build();
        ShopeeApiResponse<Void> resp = api().updateShippingOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_shipping_order", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"201214JASXYXY6\""), c.body);
        assertTrue(c.body.contains("\"address_id\":123"), c.body);
        assertTrue(c.body.contains("\"pickup_time_id\":\"1737018000\""), c.body);
    }

    @Test
    void getTrackingNumberEndToEnd() {
        GetTrackingNumberRequest req = GetTrackingNumberRequest.builder()
                .orderSn("201214JASXYXY6")
                .packageNumber("OFG134731496217591")
                .responseOptionalFields("first_mile_tracking_number")
                .build();
        ShopeeApiResponse<GetTrackingNumberResult> resp =
                api().getTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetTrackingNumberResult data = resp.requireData();
        assertEquals("MY200448706479IT", data.getTrackingNumber());
        assertEquals("CNF877146678717210312", data.getFirstMileTrackingNumber());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("order_sn"));
        assertEquals("OFG134731496217591", q.get("package_number"));
        assertEquals("first_mile_tracking_number", q.get("response_optional_fields"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getMassTrackingNumberEndToEnd() {
        GetMassTrackingNumberRequest req = GetMassTrackingNumberRequest.builder()
                .packageList(PackageNumberEntry.of("OFG121578896133442"))
                .responseOptionalFields("first_mile_tracking_number")
                .build();
        ShopeeApiResponse<GetMassTrackingNumberResult> resp =
                api().getMassTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMassTrackingNumberResult data = resp.requireData();
        assertTrue(data.getFailList().isEmpty());
        assertEquals("OFG121578896133442", data.getSuccessList().get(0).getPackageNumber());
        assertEquals("811000835390", data.getSuccessList().get(0).getTrackingNumber());
        assertEquals("", data.getSuccessList().get(0).getPickupCode());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_mass_tracking_number", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"response_optional_fields\":\"first_mile_tracking_number\""),
                c.body);
    }

    // ------------------------------------------------------------------
    // batch 2: shipping document flow
    // ------------------------------------------------------------------

    @Test
    void getShippingDocumentParameterEndToEnd() {
        ShippingDocumentOrderEntry entry = new ShippingDocumentOrderEntry();
        entry.setOrderSn("201214JASXYXY6");
        entry.setPackageNumber("OFG38027870177402");
        GetShippingDocumentParameterRequest req = GetShippingDocumentParameterRequest.builder()
                .orderList(Arrays.asList(entry))
                .build();
        ShopeeApiResponse<GetShippingDocumentParameterResult> resp =
                api().getShippingDocumentParameter(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingDocumentParameterResult data = resp.requireData();
        GetShippingDocumentParameterResult.ShippingDocumentParameterEntry r =
                data.getResultList().get(0);
        assertEquals("201214JASXYXY6", r.getOrderSn());
        assertEquals("NORMAL_AIR_WAYBILL", r.getSuggestShippingDocumentType());
        assertEquals(2, r.getSelectableShippingDocumentType().size());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_shipping_document_parameter", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"201214JASXYXY6\""), c.body);
        assertTrue(c.body.contains("\"package_number\":\"OFG38027870177402\""), c.body);
    }

    @Test
    void createShippingDocumentEndToEnd() {
        ShippingDocumentOrderEntry entry = new ShippingDocumentOrderEntry();
        entry.setOrderSn("201214JASXYXY6");
        entry.setPackageNumber("OFG38027870177402");
        entry.setTrackingNumber("MY200448706479IT");
        entry.setShippingDocumentType("NORMAL_AIR_WAYBILL");
        CreateShippingDocumentRequest req = CreateShippingDocumentRequest.builder()
                .orderList(Arrays.asList(entry))
                .build();
        ShopeeApiResponse<CreateShippingDocumentResult> resp =
                api().createShippingDocument(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(1, resp.requireData().getResultList().size());
        assertEquals("201214JASXYXY6",
                resp.requireData().getResultList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/create_shipping_document", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"tracking_number\":\"MY200448706479IT\""), c.body);
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
    }

    @Test
    void getShippingDocumentResultEndToEnd() {
        ShippingDocumentOrderEntry entry = new ShippingDocumentOrderEntry();
        entry.setOrderSn("201214JASXYXY6");
        entry.setPackageNumber("OFG38027870177402");
        entry.setShippingDocumentType("NORMAL_AIR_WAYBILL");
        GetShippingDocumentResultRequest req = GetShippingDocumentResultRequest.builder()
                .orderList(Arrays.asList(entry))
                .build();
        ShopeeApiResponse<GetShippingDocumentResultResult> resp =
                api().getShippingDocumentResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingDocumentResultResult data = resp.requireData();
        assertEquals("READY", data.getResultList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_shipping_document_result", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
    }

    @Test
    void downloadShippingDocumentEndToEnd() {
        ShippingDocumentOrderEntry entry = new ShippingDocumentOrderEntry();
        entry.setOrderSn("201214JASXYXY6");
        entry.setPackageNumber("OFG38027870177402");
        DownloadShippingDocumentRequest req = DownloadShippingDocumentRequest.builder()
                .shippingDocumentType("NORMAL_AIR_WAYBILL")
                .orderList(Arrays.asList(entry))
                .build();
        byte[] bytes = api().downloadShippingDocument(req, SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(WAYBILL_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_shipping_document", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
        assertTrue(c.body.contains("\"order_sn\":\"201214JASXYXY6\""), c.body);
    }

    @Test
    void getShippingDocumentDataInfoEndToEnd() {
        RecipientAddressInfoEntry.AddressStyleEntry style =
                new RecipientAddressInfoEntry.AddressStyleEntry();
        style.setTextStyle(Arrays.asList("bold", "italic"));
        style.setFontSize(12);
        style.setTextColor("#39c5bb");
        style.setImageWidth(3.0);
        style.setHAlign("center");
        RecipientAddressInfoEntry address = new RecipientAddressInfoEntry();
        address.setKey("name");
        address.setStyle(style);
        GetShippingDocumentDataInfoRequest req = GetShippingDocumentDataInfoRequest.builder()
                .orderSn("201201E81SYYKE")
                .packageNumber("OFG134731496217591")
                .recipientAddressInfo(Arrays.asList(address))
                .build();
        ShopeeApiResponse<GetShippingDocumentDataInfoResult> resp =
                api().getShippingDocumentDataInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingDocumentDataInfoResult data = resp.requireData();
        assertEquals("name", data.getRecipientAddressInfo().getKey());
        assertEquals("data:image/png;base64,QUJD", data.getRecipientAddressInfo().getImage());
        GetShippingDocumentDataInfoResult.ShippingDocumentInfoEntry info =
                data.getShippingDocumentInfo();
        assertEquals(Integer.valueOf(4000), info.getLogisticsChannelId());
        assertEquals(Integer.valueOf(500), info.getOrderWeight());
        assertEquals("MY200448706479IT", info.getTrackingNumber());
        assertEquals(Boolean.FALSE, info.getCod());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_shipping_document_data_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"201201E81SYYKE\""), c.body);
        assertTrue(c.body.contains("\"key\":\"name\""), c.body);
        assertTrue(c.body.contains("\"font_size\":12"), c.body);
        assertTrue(c.body.contains("\"h_align\":\"center\""), c.body);
    }

    @Test
    void getTrackingInfoEndToEnd() {
        GetTrackingInfoRequest req = GetTrackingInfoRequest.builder()
                .orderSn("201214JASXYXY6")
                .packageNumber("OFG38027870177402")
                .build();
        ShopeeApiResponse<GetTrackingInfoResult> resp =
                api().getTrackingInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetTrackingInfoResult data = resp.requireData();
        assertEquals("201214JASXYXY6", data.getOrderSn());
        assertEquals("PICKED_UP", data.getLogisticsStatus());
        assertEquals(1, data.getTrackingInfo().size());
        assertEquals(Long.valueOf(1587375600L),
                data.getTrackingInfo().get(0).getUpdateTime());
        assertEquals("Your parcel is ready to ship from the seller",
                data.getTrackingInfo().get(0).getDescription());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("order_sn"));
        assertEquals("OFG38027870177402", q.get("package_number"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void downloadToLabelEndToEnd() {
        DownloadToLabelRequest req = DownloadToLabelRequest.builder()
                .sortingGroup(1)
                .quantity(2)
                .build();
        byte[] bytes = api().downloadToLabel(req, SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(WAYBILL_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_to_label", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"sorting_group\":1"), c.body);
        assertTrue(c.body.contains("\"quantity\":2"), c.body);
    }

    @Test
    void downloadToLabelFilelinkEndToEnd() {
        DownloadToLabelFilelinkRequest req = DownloadToLabelFilelinkRequest.builder()
                .sortingGroup(2)
                .build();
        ShopeeApiResponse<FileLinkResult> resp =
                api().downloadToLabelFilelink(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("https://cf.shopee.com/waybill/to_label_1.pdf",
                resp.requireData().getFileLink());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_to_label_filelink", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"sorting_group\":2"), c.body);
        assertTrue(c.body.contains("\"quantity\":1"), c.body);
    }

    @Test
    void createShippingDocumentJobEndToEnd() {
        CreateShippingDocumentJobRequest req = CreateShippingDocumentJobRequest.builder()
                .shippingDocumentType("NORMAL_AIR_WAYBILL")
                .unpackagedSkuRequests(Arrays.asList(
                        new UnpackagedSkuRequestEntry("sku-001", 2),
                        new UnpackagedSkuRequestEntry("sku-002", 1)))
                .build();
        ShopeeApiResponse<CreateShippingDocumentJobResult> resp =
                api().createShippingDocumentJob(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CreateShippingDocumentJobResult data = resp.requireData();
        assertEquals("job-0001", data.getJobId());
        assertEquals(Arrays.asList("OFG192433821205164"), data.getSuccessIdList());
        assertEquals("OFG192433773204150", data.getFailList().get(0).getId());
        assertEquals("logistics.package_not_exist", data.getFailList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/create_shipping_document_job", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
        assertTrue(c.body.contains("\"unpackaged_sku_id\":\"sku-001\""), c.body);
        assertTrue(c.body.contains("\"quantity\":2"), c.body);
        assertFalse(c.body.contains("package_list"), c.body);
    }

    @Test
    void getShippingDocumentJobStatusEndToEnd() {
        GetShippingDocumentJobStatusRequest req =
                GetShippingDocumentJobStatusRequest.builder().jobId("job-0001").build();
        ShopeeApiResponse<GetShippingDocumentJobStatusResult> resp =
                api().getShippingDocumentJobStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShippingDocumentJobStatusResult data = resp.requireData();
        assertEquals("job-0001", data.getJobId());
        assertEquals("waybill_job.pdf", data.getJobName());
        assertEquals("READY", data.getJobStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_shipping_document_job_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"job_id\":\"job-0001\""), c.body);
    }

    @Test
    void downloadShippingDocumentJobEndToEnd() {
        DownloadShippingDocumentJobRequest req =
                DownloadShippingDocumentJobRequest.builder().jobId("job-0001").build();
        byte[] bytes = api().downloadShippingDocumentJob(req, SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(WAYBILL_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_shipping_document_job", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"job_id\":\"job-0001\""), c.body);
    }

    @Test
    void downloadShippingDocumentJobFilelinkEndToEnd() {
        DownloadShippingDocumentJobFilelinkRequest req =
                DownloadShippingDocumentJobFilelinkRequest.builder().jobId("job-0001").build();
        ShopeeApiResponse<FileLinkResult> resp =
                api().downloadShippingDocumentJobFilelink(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("https://cf.shopee.com/waybill/job_0001.pdf",
                resp.requireData().getFileLink());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_shipping_document_job_filelink", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"job_id\":\"job-0001\""), c.body);
    }

    // ------------------------------------------------------------------
    // batch 3a: address book
    // ------------------------------------------------------------------

    @Test
    void getAddressListEndToEnd() {
        ShopeeApiResponse<GetAddressListResult> resp = api().getAddressList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAddressListResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getShowPickupAddress());
        assertEquals(2, data.getAddressList().size());
        assertEquals(Long.valueOf(1173L), data.getAddressList().get(0).getAddressId());
        assertEquals("46240", data.getAddressList().get(0).getZipcode());
        assertEquals(Arrays.asList("PICK_UP_ADDRESS", "RETURN_ADDRESS"),
                data.getAddressList().get(1).getAddressType());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_address_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setAddressConfigEndToEnd() {
        SetAddressConfigRequest.AddressTypeConfig config =
                new SetAddressConfigRequest.AddressTypeConfig();
        config.setAddressId(1191L);
        config.setAddressType(Arrays.asList("PICKUP_ADDRESS", "RETURN_ADDRESS"));
        SetAddressConfigRequest req = SetAddressConfigRequest.builder()
                .showPickupAddress(Boolean.TRUE)
                .addressTypeConfig(config)
                .build();
        ShopeeApiResponse<Void> resp = api().setAddressConfig(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/set_address_config", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"show_pickup_address\":true"), c.body);
        assertTrue(c.body.contains("\"address_id\":1191"), c.body);
        assertTrue(c.body.contains("\"PICKUP_ADDRESS\""), c.body);
    }

    @Test
    void updateAddressEndToEnd() {
        UpdateAddressRequest req = UpdateAddressRequest.builder()
                .addressId(123456L)
                .region("Brazil")
                .state("SP")
                .city("Sao Paulo")
                .district("Pinheiros")
                .town("Rua dos Pinheiros")
                .address("123 Rua dos Pinheiros Apt 45")
                .zipcode("05422-001")
                .name("Carlos Silva")
                .phone("+55-11-91234-5678")
                .geoInfo("-")
                .build();
        ShopeeApiResponse<Void> resp = api().updateAddress(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_address", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"address_id\":123456"), c.body);
        assertTrue(c.body.contains("\"region\":\"Brazil\""), c.body);
        assertTrue(c.body.contains("\"name\":\"Carlos Silva\""), c.body);
        assertTrue(c.body.contains("\"geo_info\":\"-\""), c.body);
    }

    @Test
    void deleteAddressEndToEnd() {
        DeleteAddressRequest req = DeleteAddressRequest.builder().addressId(14278L).build();
        ShopeeApiResponse<Void> resp = api().deleteAddress(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/delete_address", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"address_id\":14278"), c.body);
    }

    // ------------------------------------------------------------------
    // batch 3b: channels + instant delivery
    // ------------------------------------------------------------------

    @Test
    void getChannelListEndToEnd() {
        ShopeeApiResponse<GetChannelListResult> resp = api().getChannelList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetChannelListResult data = resp.requireData();
        assertEquals(2, data.getLogisticsChannelList().size());
        GetChannelListResult.LogisticsChannelEntry ch = data.getLogisticsChannelList().get(0);
        assertEquals(Long.valueOf(4000L), ch.getLogisticsChannelId());
        assertEquals("Standard Local", ch.getLogisticsChannelName());
        assertEquals("SIZE_INPUT", ch.getFeeType());
        assertEquals(Boolean.TRUE, ch.getEnabled());
        assertEquals(Double.valueOf(30.0), ch.getWeightLimit().getItemMaxWeight());
        assertEquals(Boolean.FALSE, ch.getLogisticsCapability().getSellerLogistics());
        assertEquals("regular", ch.getServiceTypeIdentifier());
        assertEquals(Boolean.TRUE, ch.getSupportPause());
        assertNull(data.getLogisticsChannelList().get(1).getSellerLogisticHasConfiguration());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_channel_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void updateChannelEndToEnd() {
        UpdateChannelRequest.AutoCallDriverSettingEntry setting =
                new UpdateChannelRequest.AutoCallDriverSettingEntry();
        setting.setAutoCallDriverEnabled(Boolean.TRUE);
        setting.setPreparationTime(10);
        UpdateChannelRequest req = UpdateChannelRequest.builder()
                .logisticsChannelId(14623L)
                .enabled(Boolean.TRUE)
                .codEnabled(Boolean.FALSE)
                .autoCallDriverSetting(setting)
                .build();
        ShopeeApiResponse<UpdateChannelResult> resp =
                api().updateChannel(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateChannelResult data = resp.requireData();
        assertEquals(Long.valueOf(14623L), data.getLogisticsChannelId());
        assertEquals(Boolean.TRUE, data.getEnabled());
        assertEquals(Boolean.FALSE, data.getCodEnabled());
        assertEquals(Boolean.TRUE, data.getIsMultiWarehouse());
        assertEquals(1, data.getUpdateChannels().size());
        assertEquals(Long.valueOf(1000L),
                data.getUpdateChannels().get(0).getChannelId());
        assertEquals("abc", data.getUpdateChannels().get(0)
                .getUnsupportWarehouse().get(0).getWarehouseName());
        assertEquals(Integer.valueOf(10),
                data.getAutoCallDriverSetting().getPreparationTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_channel", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"logistics_channel_id\":14623"), c.body);
        assertTrue(c.body.contains("\"enabled\":true"), c.body);
        assertTrue(c.body.contains("\"cod_enabled\":false"), c.body);
        assertTrue(c.body.contains("\"auto_call_driver_enabled\":true"), c.body);
        assertTrue(c.body.contains("\"preparation_time\":10"), c.body);
    }

    @Test
    void getPauseStatusEndToEnd() {
        ShopeeApiResponse<PauseStatusResult> resp = api().getPauseStatus(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        PauseStatusResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getIsPaused());
        assertEquals(Long.valueOf(1773401096L), data.getPauseEndTime());
        assertEquals(Long.valueOf(0L), data.getRemainingPauseQuota());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_pause_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setPauseStatusEndToEnd() {
        SetPauseStatusRequest req = SetPauseStatusRequest.builder()
                .isPaused(Boolean.TRUE).build();
        ShopeeApiResponse<PauseStatusResult> resp =
                api().setPauseStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Boolean.TRUE, resp.requireData().getIsPaused());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/set_pause_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"is_paused\":true"), c.body);
    }

    @Test
    void getOperatingHoursEndToEnd() {
        ShopeeApiResponse<GetOperatingHoursResult> resp =
                api().getOperatingHours(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetOperatingHoursResult data = resp.requireData();
        assertEquals("09:00",
                data.getRegularOperatingHour().getMonday().getStartTime());
        assertEquals("18:30",
                data.getRegularOperatingHour().getPublicHoliday().getEndTime());
        assertEquals("3.3 Campaign", data.getSpecialOperatingHour().getName());
        assertEquals("2025-03-03", data.getSpecialOperatingHour().getStartDate());
        assertEquals("2025-03-05", data.getSpecialOperatingHour().getEndDate());
        assertEquals("00:00",
                data.getSpecialOperatingHour().getOperatingHours().get(0).getStartTime());
        assertEquals(Boolean.TRUE,
                data.getSpecialOperatingHour().getOperatingHours().get(0).getEnable());
        assertEquals(2, data.getInstantOrderCutoffTimeBufferList().size());
        assertEquals(Integer.valueOf(180),
                data.getInstantOrderCutoffTimeBufferList().get(1).getBuffer());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_operating_hours", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getOperatingHourRestrictionsEndToEnd() {
        ShopeeApiResponse<GetOperatingHourRestrictionsResult> resp =
                api().getOperatingHourRestrictions(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetOperatingHourRestrictionsResult data = resp.requireData();
        GetOperatingHourRestrictionsResult.WeeklyRestrictionsEntry reg =
                data.getRegularOperatingHourRestrictions();
        assertEquals(Long.valueOf(5L), reg.getMinimumWorkingDaysInWeek());
        assertTrue(reg.getWorkingDayConfig().getMonday().getMandatory());
        assertEquals(Long.valueOf(6L),
                reg.getWorkingDayConfig().getMonday().getMinimumOperatingHour());
        assertEquals("07:00",
                reg.getWorkingDayConfig().getMonday().getMinimumStartTime());
        assertFalse(reg.getWorkingDayConfig().getSaturday().getMandatory());
        GetOperatingHourRestrictionsResult.SpecialRestrictionsEntry special =
                data.getSpecialOperatingHourRestrictions();
        assertFalse(special.getSpecialDay().getMandatory());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_operating_hour_restrictions", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void updateOperatingHoursEndToEnd() {
        WeeklyOperatingHoursEntry regular =
                new WeeklyOperatingHoursEntry();
        regular.setMonday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setTuesday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setWednesday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setThursday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setFriday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setSaturday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setSunday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        regular.setPublicHoliday(new DayOperatingHoursEntry(
                "09:00", "18:30"));
        SpecialOperatingHoursEntry special =
                new SpecialOperatingHoursEntry();
        special.setName("3.3 Campaign");
        special.setStartDate("2025-03-03");
        special.setEndDate("2025-03-05");
        special.setOperatingHours(Arrays.asList(
                new SpecialDayHoursEntry(
                        "2025-03-03", "00:00", "23:30", true)));
        UpdateOperatingHoursRequest req = UpdateOperatingHoursRequest.builder()
                .regularOperatingHour(regular)
                .specialOperatingHour(special)
                .build();
        ShopeeApiResponse<UpdateOperatingHoursResult> resp =
                api().updateOperatingHours(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateOperatingHoursResult data = resp.requireData();
        assertEquals("", data.getResultList().getRegularOperatingHour().getStatus());
        assertEquals("", data.getResultList().getSpecialOperatingHour().getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_operating_hours", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"regular_operating_hour\""), c.body);
        assertTrue(c.body.contains("\"name\":\"3.3 Campaign\""), c.body);
        assertTrue(c.body.contains("\"start_date\":\"2025-03-03\""), c.body);
        assertTrue(c.body.contains("\"2025-03-03\",\"start_time\":\"00:00\""), c.body);
        assertFalse(c.body.contains("\"instant_operating_hour\""), c.body);
    }

    @Test
    void deleteSpecialOperatingHourEndToEnd() {
        DeleteSpecialOperatingHourRequest req =
                DeleteSpecialOperatingHourRequest.builder().name("3.3 Campaign").build();
        ShopeeApiResponse<Void> resp =
                api().deleteSpecialOperatingHour(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/delete_special_operating_hour", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"name\":\"3.3 Campaign\""), c.body);
    }

    @Test
    void getOrderCountLimitOutsideInstantOperatingTimeEndToEnd() {
        ShopeeApiResponse<GetOrderCountLimitOutsideInstantOperatingTimeResult> resp =
                api().getOrderCountLimitOutsideInstantOperatingTime(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetOrderCountLimitOutsideInstantOperatingTimeResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getIsOrderLimitEnabled());
        assertEquals(Long.valueOf(100L), data.getOrderCountLimit());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_order_count_limit_outside_instant_operating_time",
                c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setOrderCountLimitOutsideInstantOperatingTimeEndToEnd() {
        SetOrderCountLimitOutsideInstantOperatingTimeRequest req =
                SetOrderCountLimitOutsideInstantOperatingTimeRequest.builder()
                        .isOrderLimitEnabled(Boolean.TRUE)
                        .orderCountLimit(100L)
                        .build();
        ShopeeApiResponse<SetOrderCountLimitOutsideInstantOperatingTimeResult> resp =
                api().setOrderCountLimitOutsideInstantOperatingTime(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SetOrderCountLimitOutsideInstantOperatingTimeResult data = resp.requireData();
        assertEquals("succeed", data.getUpdateResult());
        assertEquals(Boolean.TRUE, data.getIsOrderLimitEnabled());
        assertEquals(Long.valueOf(100L), data.getOrderCountLimit());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/set_order_count_limit_outside_instant_operating_time",
                c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"is_order_limit_enabled\":true"), c.body);
        assertTrue(c.body.contains("\"order_count_limit\":100"), c.body);
    }

    // ------------------------------------------------------------------
    // batch 3c: batch tracking
    // ------------------------------------------------------------------

    @Test
    void batchUpdateTpfWarehouseTrackingStatusEndToEnd() {
        BatchUpdateTpfWarehouseTrackingStatusRequest.TpfPackageStatusEntry e1 =
                new BatchUpdateTpfWarehouseTrackingStatusRequest.TpfPackageStatusEntry();
        e1.setOrderSn("2003160SXK2A3T");
        e1.setPackageNumber("OFG38027870177402");
        e1.setUpdateTime(1610000000L);
        BatchUpdateTpfWarehouseTrackingStatusRequest.TpfPackageStatusEntry e2 =
                new BatchUpdateTpfWarehouseTrackingStatusRequest.TpfPackageStatusEntry();
        e2.setOrderSn("201214JASXYXY6");
        e2.setPackageNumber("OFG134731496217591");
        e2.setUpdateTime(1610000000L);
        BatchUpdateTpfWarehouseTrackingStatusRequest req =
                BatchUpdateTpfWarehouseTrackingStatusRequest.builder()
                        .tpfName("Shopee 3PF")
                        .tpfTrackingStatus("3pf_warehouse_outbound_done")
                        .packageList(Arrays.asList(e1, e2))
                        .build();
        ShopeeApiResponse<BatchUpdateTpfWarehouseTrackingStatusResult> resp =
                api().batchUpdateTpfWarehouseTrackingStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BatchUpdateTpfWarehouseTrackingStatusResult data = resp.requireData();
        assertEquals("2003160SXK2A3T", data.getSuccessList().get(0).getOrderSn());
        assertEquals("OFG134731496217591", data.getFailList().get(0).getPackageNumber());
        assertEquals("common.error_server", data.getFailList().get(0).getFailError());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/batch_update_tpf_warehouse_tracking_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"tpf_name\":\"Shopee 3PF\""), c.body);
        assertTrue(c.body.contains("\"tpf_tracking_status\":\"3pf_warehouse_outbound_done\""),
                c.body);
        assertTrue(c.body.contains("\"update_time\":1610000000"), c.body);
    }

    @Test
    void batchShipOrderEndToEnd() {
        BatchShipOrderRequest.BatchOrderEntry e = new BatchShipOrderRequest.BatchOrderEntry();
        e.setOrderSn("201212DCXHJUIKJ");
        e.setPackageNumber("");
        BatchShipOrderRequest req = BatchShipOrderRequest.builder()
                .orderList(Arrays.asList(e))
                .build();
        ShopeeApiResponse<BatchShipOrderResult> resp =
                api().batchShipOrder(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BatchShipOrderResult data = resp.requireData();
        assertEquals(2, data.getResultList().size());
        assertEquals("201212DCXHJUIKJ", data.getResultList().get(0).getOrderSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/batch_ship_order", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn\":\"201212DCXHJUIKJ\""), c.body);
    }

    @Test
    void updateTrackingStatusEndToEnd() {
        UpdateTrackingStatusRequest req = UpdateTrackingStatusRequest.builder()
                .orderSn("201212DCXHJUIKJ")
                .logisticsStatus("logistics_pickup_done")
                .trackingNumber("1234567890")
                .build();
        ShopeeApiResponse<UpdateTrackingStatusResult> resp =
                api().updateTrackingStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("succeed", resp.requireData().getUpdateResult());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_tracking_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"logistics_status\":\"logistics_pickup_done\""), c.body);
        assertTrue(c.body.contains("\"tracking_number\":\"1234567890\""), c.body);
        assertFalse(c.body.contains("tracking_url"), c.body);
    }

    // ------------------------------------------------------------------
    // batch 4: booking + mart + polygon + self collection
    // ------------------------------------------------------------------

    @Test
    void getBookingShippingParameterEndToEnd() {
        GetBookingShippingParameterRequest req = GetBookingShippingParameterRequest.builder()
                .bookingSn("201214JASXYXY6")
                .build();
        ShopeeApiResponse<GetBookingShippingParameterResult> resp =
                api().getBookingShippingParameter(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingShippingParameterResult data = resp.requireData();
        assertEquals(Arrays.asList("address_id", "pickup_time_id"),
                data.getInfoNeeded().getPickup());
        assertNull(data.getPickup().getAddressList().get(0).getAddressId());
        assertEquals("Sarawak", data.getPickup().getAddressList().get(0).getState());
        assertEquals("slot-1", data.getPickup().getAddressList().get(0)
                .getTimeSlotList().get(0).getPickupTimeId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("booking_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void shipBookingEndToEnd() {
        ShipBookingRequest req = ShipBookingRequest.builder()
                .bookingSn("201214JASXYXY6")
                .build();
        ShopeeApiResponse<Void> resp = api().shipBooking(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/ship_booking", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"booking_sn\":\"201214JASXYXY6\""), c.body);
    }

    @Test
    void getBookingTrackingNumberEndToEnd() {
        GetBookingTrackingNumberRequest req = GetBookingTrackingNumberRequest.builder()
                .bookingSn("201201E81SYYKE")
                .build();
        ShopeeApiResponse<BookingTrackingNumberResult> resp =
                api().getBookingTrackingNumber(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("MY200448706479IT", resp.requireData().getTrackingNumber());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_booking_tracking_number", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201201E81SYYKE", q.get("booking_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getBookingShippingDocumentParameterEndToEnd() {
        GetBookingShippingDocumentParameterRequest req =
                GetBookingShippingDocumentParameterRequest.builder()
                        .bookingList(Arrays.asList(new BookingEntry("201201E81SYYKE")))
                        .build();
        ShopeeApiResponse<GetBookingShippingDocumentParameterResult> resp =
                api().getBookingShippingDocumentParameter(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingShippingDocumentParameterResult data = resp.requireData();
        GetBookingShippingDocumentParameterResult.BookingDocumentParameterEntry r =
                data.getResultList().get(0);
        assertEquals("201201E81SYYKE", r.getBookingSn());
        assertEquals("THERMAL_AIR_WAYBILL", r.getSuggestShippingDocumentType());
        assertEquals(1, r.getSelectableShippingDocumentType().size());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_booking_shipping_document_parameter", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"booking_sn\":\"201201E81SYYKE\""), c.body);
        assertFalse(c.body.contains("tracking_number"), c.body);
    }

    @Test
    void createBookingShippingDocumentEndToEnd() {
        BookingEntry entry = new BookingEntry();
        entry.setBookingSn("201201E81SYYKE");
        entry.setTrackingNumber("SPXID02742637123B");
        entry.setShippingDocumentType("NORMAL_AIR_WAYBILL");
        CreateBookingShippingDocumentRequest req = CreateBookingShippingDocumentRequest.builder()
                .bookingList(Arrays.asList(entry))
                .build();
        ShopeeApiResponse<CreateBookingShippingDocumentResult> resp =
                api().createBookingShippingDocument(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("201201E81SYYKE",
                resp.requireData().getResultList().get(0).getBookingSn());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/create_booking_shipping_document", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"tracking_number\":\"SPXID02742637123B\""), c.body);
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
    }

    @Test
    void getBookingShippingDocumentResultEndToEnd() {
        BookingEntry entry = new BookingEntry();
        entry.setBookingSn("201201E81SYYKE");
        entry.setShippingDocumentType("NORMAL_AIR_WAYBILL");
        GetBookingShippingDocumentResultRequest req =
                GetBookingShippingDocumentResultRequest.builder()
                        .bookingList(Arrays.asList(entry))
                        .build();
        ShopeeApiResponse<GetBookingShippingDocumentResultResult> resp =
                api().getBookingShippingDocumentResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingShippingDocumentResultResult data = resp.requireData();
        assertEquals("READY", data.getResultList().get(0).getStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_booking_shipping_document_result", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
    }

    @Test
    void downloadBookingShippingDocumentEndToEnd() {
        DownloadBookingShippingDocumentRequest req =
                DownloadBookingShippingDocumentRequest.builder()
                        .shippingDocumentType("NORMAL_AIR_WAYBILL")
                        .bookingList(Arrays.asList(new BookingEntry("201201E81SYYKE")))
                        .build();
        byte[] bytes = api().downloadBookingShippingDocument(req, SHOP_ID, SHOP_TOKEN);

        assertArrayEquals(WAYBILL_BYTES, bytes);

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/download_booking_shipping_document", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shipping_document_type\":\"NORMAL_AIR_WAYBILL\""), c.body);
        assertTrue(c.body.contains("\"booking_sn\":\"201201E81SYYKE\""), c.body);
    }

    @Test
    void getBookingShippingDocumentDataInfoEndToEnd() {
        RecipientAddressInfoEntry.AddressStyleEntry style =
                new RecipientAddressInfoEntry.AddressStyleEntry();
        style.setTextStyle(Arrays.asList("bold", "italic"));
        style.setFontSize(12);
        style.setTextColor("#39c5bb");
        style.setImageWidth(3.0);
        style.setHAlign("center");
        RecipientAddressInfoEntry address = new RecipientAddressInfoEntry();
        address.setKey("name");
        address.setStyle(style);
        GetBookingShippingDocumentDataInfoRequest req =
                GetBookingShippingDocumentDataInfoRequest.builder()
                        .bookingSn("201201E81SYYKE")
                        .recipientAddressInfo(Arrays.asList(address))
                        .build();
        ShopeeApiResponse<GetBookingShippingDocumentDataInfoResult> resp =
                api().getBookingShippingDocumentDataInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingShippingDocumentDataInfoResult data = resp.requireData();
        assertEquals("name", data.getRecipientAddressInfo().getKey());
        GetBookingShippingDocumentDataInfoResult.BookingShippingDocumentInfoEntry info =
                data.getShippingDocumentInfo();
        assertEquals(Long.valueOf(500L), info.getBookingWeight());
        assertEquals(Long.valueOf(28016L), info.getLogisticsChannelId());
        assertEquals("Standard Delivery", info.getShippingCarrier());
        assertEquals("B-151-ATP-ATP-010",
                info.getRecipientSortCode().getFirstRecipientSortCode());
        assertEquals("SAN ROQUE 009",
                info.getRecipientSortCode().getThirdRecipientSortCode());
        assertEquals("RTS-FM-MAN", info.getReturnSortCode().getReturnFirstSortCode());
        assertEquals(Long.valueOf(0L), info.getIsLmDgBool());
        assertEquals(Integer.valueOf(0), info.getDgSpecificType());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/get_booking_shipping_document_data_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"booking_sn\":\"201201E81SYYKE\""), c.body);
        assertTrue(c.body.contains("\"key\":\"name\""), c.body);
        assertTrue(c.body.contains("\"image_width\":3.0"), c.body);
    }

    @Test
    void getBookingTrackingInfoEndToEnd() {
        GetBookingTrackingInfoRequest req = GetBookingTrackingInfoRequest.builder()
                .bookingSn("201214JASXYXY6")
                .build();
        ShopeeApiResponse<GetBookingTrackingInfoResult> resp =
                api().getBookingTrackingInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBookingTrackingInfoResult data = resp.requireData();
        assertEquals("201214JASXYXY6", data.getBookingSn());
        assertEquals("LOGISTICS_REQUEST_CREATED", data.getLogisticsStatus());
        assertEquals(1, data.getTrackingInfo().size());
        assertEquals(Long.valueOf(1587375600L),
                data.getTrackingInfo().get(0).getUpdateTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("201214JASXYXY6", q.get("booking_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getMartPackagingInfoEndToEnd() {
        ShopeeApiResponse<MartPackagingInfoResult> resp =
                api().getMartPackagingInfo(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        MartPackagingInfoResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getEnable());
        assertEquals(Integer.valueOf(15), data.getDimension().getLength());
        assertEquals(Integer.valueOf(15), data.getDimension().getWidth());
        assertEquals(Integer.valueOf(15), data.getDimension().getHeight());
        assertEquals(Double.valueOf(100.0), data.getPackagingFee().getValue());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/logistics/get_mart_packaging_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setMartPackagingInfoEndToEnd() {
        SetMartPackagingInfoRequest req = SetMartPackagingInfoRequest.builder()
                .enable(Boolean.TRUE)
                .dimension(new PackagingDimensionEntry(
                        15, 15, 15))
                .packagingFee(new PackagingFeeEntry(100.0))
                .build();
        ShopeeApiResponse<MartPackagingInfoResult> resp =
                api().setMartPackagingInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Boolean.TRUE, resp.requireData().getEnable());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/set_mart_packaging_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"enable\":true"), c.body);
        assertTrue(c.body.contains("\"length\":15"), c.body);
        assertTrue(c.body.contains("\"value\":100.0"), c.body);
    }

    @Test
    void uploadServiceablePolygonEndToEnd() {
        UploadServiceablePolygonRequest req = UploadServiceablePolygonRequest.builder()
                .filePath(kmlFile.toString())
                .build();
        ShopeeApiResponse<UploadServiceablePolygonResult> resp =
                api().uploadServiceablePolygon(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("test_task_id", resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/upload_serviceable_polygon", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.startsWith("multipart/form-data"), String.valueOf(c.contentType));
        assertTrue(c.body.contains("name=\"file\""), c.body);
        assertTrue(c.body.contains("filename=\""), c.body);
        assertTrue(c.body.contains("<kml>"), c.body);
    }

    @Test
    void checkPolygonUpdateStatusEndToEnd() {
        CheckPolygonUpdateStatusRequest req =
                CheckPolygonUpdateStatusRequest.builder().taskId("test_task_id").build();
        ShopeeApiResponse<CheckPolygonUpdateStatusResult> resp =
                api().checkPolygonUpdateStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CheckPolygonUpdateStatusResult data = resp.requireData();
        assertEquals(Integer.valueOf(1), data.getStatus());
        assertEquals("task in progress", data.getMessage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/check_polygon_update_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"task_id\":\"test_task_id\""), c.body);
    }

    @Test
    void updateSelfCollectionOrderLogisticsEndToEnd() {
        UpdateSelfCollectionOrderLogisticsRequest req =
                UpdateSelfCollectionOrderLogisticsRequest.builder()
                        .packageNumber("OFG211171863281841")
                        .selfCollectionLogisticsAction("order_collected")
                        .epocImageList(Arrays.asList("id-11134284-7r98o-mef6xcoiw1nt15"))
                        .pin("123456")
                        .build();
        ShopeeApiResponse<Void> resp =
                api().updateSelfCollectionOrderLogistics(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/logistics/update_self_collection_order_logistics", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"package_number\":\"OFG211171863281841\""), c.body);
        assertTrue(c.body.contains("\"self_collection_logistics_action\":\"order_collected\""),
                c.body);
        assertTrue(c.body.contains("\"epoc_image_list\":[\"id-11134284-7r98o-mef6xcoiw1nt15\"]"),
                c.body);
        assertTrue(c.body.contains("\"pin\":\"123456\""), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void createShippingDocumentJobRejectsMultipleListTypes() {
        assertThrows(IllegalArgumentException.class, () ->
                CreateShippingDocumentJobRequest.builder()
                        .shippingDocumentType("NORMAL_AIR_WAYBILL")
                        .packageList(Arrays.asList("OFG1"))
                        .bookingSn(Arrays.asList("201201E81SYYKE"))
                        .build());
    }

    @Test
    void createShippingDocumentJobRejectsNoListType() {
        assertThrows(IllegalArgumentException.class, () ->
                CreateShippingDocumentJobRequest.builder()
                        .shippingDocumentType("NORMAL_AIR_WAYBILL")
                        .build());
    }

    @Test
    void createShippingDocumentJobRejectsQuantityOver600() {
        assertThrows(IllegalArgumentException.class, () ->
                CreateShippingDocumentJobRequest.builder()
                        .shippingDocumentType("NORMAL_AIR_WAYBILL")
                        .unpackagedSkuRequests(Arrays.asList(
                                new UnpackagedSkuRequestEntry("sku-001", 601)))
                        .build());
    }

    @Test
    void setMartPackagingInfoRequiresDimensionWhenEnabled() {
        assertThrows(IllegalArgumentException.class, () ->
                SetMartPackagingInfoRequest.builder()
                        .enable(Boolean.TRUE)
                        .build());
    }

    @Test
    void updateSelfCollectionRequiresEpocImagesWhenCollected() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateSelfCollectionOrderLogisticsRequest.builder()
                        .packageNumber("OFG211171863281841")
                        .selfCollectionLogisticsAction("order_collected")
                        .build());
    }

    @Test
    void updateSelfCollectionRejectsUnknownAction() {
        assertThrows(IllegalArgumentException.class, () ->
                UpdateSelfCollectionOrderLogisticsRequest.builder()
                        .packageNumber("OFG211171863281841")
                        .selfCollectionLogisticsAction("invalid_action")
                        .build());
    }

    @Test
    void downloadToLabelRejectsBadSortingGroup() {
        assertThrows(IllegalArgumentException.class, () ->
                DownloadToLabelRequest.builder()
                        .sortingGroup(3)
                        .build());
    }

    @Test
    void recipientAddressInfoRejectsUnknownKey() {
        RecipientAddressInfoEntry entry = new RecipientAddressInfoEntry();
        entry.setKey("unknown_field");
        RecipientAddressInfoEntry.AddressStyleEntry style =
                new RecipientAddressInfoEntry.AddressStyleEntry();
        style.setFontSize(12);
        style.setImageWidth(3.0);
        entry.setStyle(style);
        assertThrows(IllegalArgumentException.class, entry::validate);
    }
}
