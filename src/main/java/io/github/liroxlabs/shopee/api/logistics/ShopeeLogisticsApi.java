package io.github.liroxlabs.shopee.api.logistics;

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
import io.github.liroxlabs.shopee.api.logistics.model.request.RecipientAddressInfoEntry;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetAddressConfigRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetOrderCountLimitOutsideInstantOperatingTimeRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetPauseStatusRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.ShipBookingRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.ShipOrderRequest;
import io.github.liroxlabs.shopee.api.logistics.model.request.SetMartPackagingInfoRequest;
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
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.logistics.*} (Logistics) endpoints of the
 * Shopee Open Platform.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long shopId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long shopId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String shopAlias)} - shop resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 50 endpoints:
 * <ul>
 *   <li>{@code v2.logistics.get_shipping_parameter}</li>
 *   <li>{@code v2.logistics.get_mass_shipping_parameter}</li>
 *   <li>{@code v2.logistics.ship_order}</li>
 *   <li>{@code v2.logistics.mass_ship_order}</li>
 *   <li>{@code v2.logistics.update_shipping_order}</li>
 *   <li>{@code v2.logistics.get_tracking_number}</li>
 *   <li>{@code v2.logistics.get_mass_tracking_number}</li>
 *   <li>{@code v2.logistics.get_shipping_document_parameter}</li>
 *   <li>{@code v2.logistics.create_shipping_document}</li>
 *   <li>{@code v2.logistics.get_shipping_document_result}</li>
 *   <li>{@code v2.logistics.download_shipping_document}</li>
 *   <li>{@code v2.logistics.get_shipping_document_data_info}</li>
 *   <li>{@code v2.logistics.get_tracking_info}</li>
 *   <li>{@code v2.logistics.download_to_label}</li>
 *   <li>{@code v2.logistics.download_to_label_filelink}</li>
 *   <li>{@code v2.logistics.create_shipping_document_job}</li>
 *   <li>{@code v2.logistics.get_shipping_document_job_status}</li>
 *   <li>{@code v2.logistics.download_shipping_document_job}</li>
 *   <li>{@code v2.logistics.download_shipping_document_job_filelink}</li>
 *   <li>{@code v2.logistics.get_address_list}</li>
 *   <li>{@code v2.logistics.set_address_config}</li>
 *   <li>{@code v2.logistics.update_address}</li>
 *   <li>{@code v2.logistics.delete_address}</li>
 *   <li>{@code v2.logistics.get_channel_list}</li>
 *   <li>{@code v2.logistics.update_channel}</li>
 *   <li>{@code v2.logistics.get_pause_status}</li>
 *   <li>{@code v2.logistics.set_pause_status}</li>
 *   <li>{@code v2.logistics.get_operating_hours}</li>
 *   <li>{@code v2.logistics.get_operating_hour_restrictions}</li>
 *   <li>{@code v2.logistics.update_operating_hours}</li>
 *   <li>{@code v2.logistics.delete_special_operating_hour}</li>
 *   <li>{@code v2.logistics.get_order_count_limit_outside_instant_operating_time}</li>
 *   <li>{@code v2.logistics.set_order_count_limit_outside_instant_operating_time}</li>
 *   <li>{@code v2.logistics.batch_update_tpf_warehouse_tracking_status}</li>
 *   <li>{@code v2.logistics.batch_ship_order}</li>
 *   <li>{@code v2.logistics.update_tracking_status}</li>
 *   <li>{@code v2.logistics.get_booking_shipping_parameter}</li>
 *   <li>{@code v2.logistics.ship_booking}</li>
 *   <li>{@code v2.logistics.get_booking_tracking_number}</li>
 *   <li>{@code v2.logistics.get_booking_shipping_document_parameter}</li>
 *   <li>{@code v2.logistics.create_booking_shipping_document}</li>
 *   <li>{@code v2.logistics.get_booking_shipping_document_result}</li>
 *   <li>{@code v2.logistics.download_booking_shipping_document}</li>
 *   <li>{@code v2.logistics.get_booking_shipping_document_data_info}</li>
 *   <li>{@code v2.logistics.get_booking_tracking_info}</li>
 *   <li>{@code v2.logistics.get_mart_packaging_info}</li>
 *   <li>{@code v2.logistics.set_mart_packaging_info}</li>
 *   <li>{@code v2.logistics.upload_serviceable_polygon}</li>
 *   <li>{@code v2.logistics.check_polygon_update_status}</li>
 *   <li>{@code v2.logistics.update_self_collection_order_logistics}</li>
 * </ul>
 */
public class ShopeeLogisticsApi {

    private static final String PATH_GET_SHIPPING_PARAMETER =
            "/api/v2/logistics/get_shipping_parameter";
    private static final String PATH_GET_MASS_SHIPPING_PARAMETER =
            "/api/v2/logistics/get_mass_shipping_parameter";
    private static final String PATH_SHIP_ORDER = "/api/v2/logistics/ship_order";
    private static final String PATH_MASS_SHIP_ORDER = "/api/v2/logistics/mass_ship_order";
    private static final String PATH_UPDATE_SHIPPING_ORDER =
            "/api/v2/logistics/update_shipping_order";
    private static final String PATH_GET_TRACKING_NUMBER =
            "/api/v2/logistics/get_tracking_number";
    private static final String PATH_GET_MASS_TRACKING_NUMBER =
            "/api/v2/logistics/get_mass_tracking_number";
    private static final String PATH_GET_SHIPPING_DOCUMENT_PARAMETER =
            "/api/v2/logistics/get_shipping_document_parameter";
    private static final String PATH_CREATE_SHIPPING_DOCUMENT =
            "/api/v2/logistics/create_shipping_document";
    private static final String PATH_GET_SHIPPING_DOCUMENT_RESULT =
            "/api/v2/logistics/get_shipping_document_result";
    private static final String PATH_DOWNLOAD_SHIPPING_DOCUMENT =
            "/api/v2/logistics/download_shipping_document";
    private static final String PATH_GET_SHIPPING_DOCUMENT_DATA_INFO =
            "/api/v2/logistics/get_shipping_document_data_info";
    private static final String PATH_GET_TRACKING_INFO = "/api/v2/logistics/get_tracking_info";
    private static final String PATH_DOWNLOAD_TO_LABEL = "/api/v2/logistics/download_to_label";
    private static final String PATH_DOWNLOAD_TO_LABEL_FILELINK =
            "/api/v2/logistics/download_to_label_filelink";
    private static final String PATH_CREATE_SHIPPING_DOCUMENT_JOB =
            "/api/v2/logistics/create_shipping_document_job";
    private static final String PATH_GET_SHIPPING_DOCUMENT_JOB_STATUS =
            "/api/v2/logistics/get_shipping_document_job_status";
    private static final String PATH_DOWNLOAD_SHIPPING_DOCUMENT_JOB =
            "/api/v2/logistics/download_shipping_document_job";
    private static final String PATH_DOWNLOAD_SHIPPING_DOCUMENT_JOB_FILELINK =
            "/api/v2/logistics/download_shipping_document_job_filelink";
    private static final String PATH_GET_ADDRESS_LIST = "/api/v2/logistics/get_address_list";
    private static final String PATH_SET_ADDRESS_CONFIG =
            "/api/v2/logistics/set_address_config";
    private static final String PATH_UPDATE_ADDRESS = "/api/v2/logistics/update_address";
    private static final String PATH_DELETE_ADDRESS = "/api/v2/logistics/delete_address";
    private static final String PATH_GET_CHANNEL_LIST = "/api/v2/logistics/get_channel_list";
    private static final String PATH_UPDATE_CHANNEL = "/api/v2/logistics/update_channel";
    private static final String PATH_GET_PAUSE_STATUS = "/api/v2/logistics/get_pause_status";
    private static final String PATH_SET_PAUSE_STATUS = "/api/v2/logistics/set_pause_status";
    private static final String PATH_GET_OPERATING_HOURS = "/api/v2/logistics/get_operating_hours";
    private static final String PATH_GET_OPERATING_HOUR_RESTRICTIONS =
            "/api/v2/logistics/get_operating_hour_restrictions";
    private static final String PATH_UPDATE_OPERATING_HOURS =
            "/api/v2/logistics/update_operating_hours";
    private static final String PATH_DELETE_SPECIAL_OPERATING_HOUR =
            "/api/v2/logistics/delete_special_operating_hour";
    private static final String PATH_GET_ORDER_COUNT_LIMIT_OUTSIDE_INSTANT_OPERATING_TIME =
            "/api/v2/logistics/get_order_count_limit_outside_instant_operating_time";
    private static final String PATH_SET_ORDER_COUNT_LIMIT_OUTSIDE_INSTANT_OPERATING_TIME =
            "/api/v2/logistics/set_order_count_limit_outside_instant_operating_time";
    private static final String PATH_BATCH_UPDATE_TPF_WAREHOUSE_TRACKING_STATUS =
            "/api/v2/logistics/batch_update_tpf_warehouse_tracking_status";
    private static final String PATH_BATCH_SHIP_ORDER = "/api/v2/logistics/batch_ship_order";
    private static final String PATH_UPDATE_TRACKING_STATUS =
            "/api/v2/logistics/update_tracking_status";
    private static final String PATH_GET_BOOKING_SHIPPING_PARAMETER =
            "/api/v2/logistics/get_booking_shipping_parameter";
    private static final String PATH_SHIP_BOOKING = "/api/v2/logistics/ship_booking";
    private static final String PATH_GET_BOOKING_TRACKING_NUMBER =
            "/api/v2/logistics/get_booking_tracking_number";
    private static final String PATH_GET_BOOKING_SHIPPING_DOCUMENT_PARAMETER =
            "/api/v2/logistics/get_booking_shipping_document_parameter";
    private static final String PATH_CREATE_BOOKING_SHIPPING_DOCUMENT =
            "/api/v2/logistics/create_booking_shipping_document";
    private static final String PATH_GET_BOOKING_SHIPPING_DOCUMENT_RESULT =
            "/api/v2/logistics/get_booking_shipping_document_result";
    private static final String PATH_DOWNLOAD_BOOKING_SHIPPING_DOCUMENT =
            "/api/v2/logistics/download_booking_shipping_document";
    private static final String PATH_GET_BOOKING_SHIPPING_DOCUMENT_DATA_INFO =
            "/api/v2/logistics/get_booking_shipping_document_data_info";
    private static final String PATH_GET_BOOKING_TRACKING_INFO =
            "/api/v2/logistics/get_booking_tracking_info";
    private static final String PATH_GET_MART_PACKAGING_INFO =
            "/api/v2/logistics/get_mart_packaging_info";
    private static final String PATH_SET_MART_PACKAGING_INFO =
            "/api/v2/logistics/set_mart_packaging_info";
    private static final String PATH_UPLOAD_SERVICEABLE_POLYGON =
            "/api/v2/logistics/upload_serviceable_polygon";
    private static final String PATH_CHECK_POLYGON_UPDATE_STATUS =
            "/api/v2/logistics/check_polygon_update_status";
    private static final String PATH_UPDATE_SELF_COLLECTION_ORDER_LOGISTICS =
            "/api/v2/logistics/update_self_collection_order_logistics";

    private final ShopeeClient client;

    public ShopeeLogisticsApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_shipping_parameter
    // ------------------------------------------------------------------

    /** Get the shipping parameter of an order (explicit access token). */
    public ShopeeApiResponse<GetShippingParameterResult> getShippingParameter(
            GetShippingParameterRequest request, long shopId, String accessToken) {
        return getShippingParameter(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping parameter of an order; shop resolved by shopId. */
    public ShopeeApiResponse<GetShippingParameterResult> getShippingParameter(
            GetShippingParameterRequest request, long shopId) {
        return getShippingParameter(request, client.registry().target(shopId));
    }

    /** Get the shipping parameter of an order; shop resolved by alias. */
    public ShopeeApiResponse<GetShippingParameterResult> getShippingParameter(
            GetShippingParameterRequest request, String shopAlias) {
        return getShippingParameter(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingParameterResult> getShippingParameter(
            GetShippingParameterRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHIPPING_PARAMETER,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShippingParameterResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_mass_shipping_parameter
    // ------------------------------------------------------------------

    /** Batch-get the shipping parameters (explicit access token). */
    public ShopeeApiResponse<GetMassShippingParameterResult> getMassShippingParameter(
            GetMassShippingParameterRequest request, long shopId, String accessToken) {
        return getMassShippingParameter(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch-get the shipping parameters; shop resolved by shopId. */
    public ShopeeApiResponse<GetMassShippingParameterResult> getMassShippingParameter(
            GetMassShippingParameterRequest request, long shopId) {
        return getMassShippingParameter(request, client.registry().target(shopId));
    }

    /** Batch-get the shipping parameters; shop resolved by alias. */
    public ShopeeApiResponse<GetMassShippingParameterResult> getMassShippingParameter(
            GetMassShippingParameterRequest request, String shopAlias) {
        return getMassShippingParameter(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMassShippingParameterResult> getMassShippingParameter(
            GetMassShippingParameterRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_MASS_SHIPPING_PARAMETER,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetMassShippingParameterResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.ship_order
    // ------------------------------------------------------------------

    /** Ship an order (explicit access token). */
    public ShopeeApiResponse<Void> shipOrder(ShipOrderRequest request,
                                             long shopId, String accessToken) {
        return shipOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Ship an order; shop resolved by shopId. */
    public ShopeeApiResponse<Void> shipOrder(ShipOrderRequest request, long shopId) {
        return shipOrder(request, client.registry().target(shopId));
    }

    /** Ship an order; shop resolved by alias. */
    public ShopeeApiResponse<Void> shipOrder(ShipOrderRequest request, String shopAlias) {
        return shipOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> shipOrder(ShipOrderRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHIP_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.mass_ship_order
    // ------------------------------------------------------------------

    /** Batch-ship orders (explicit access token). */
    public ShopeeApiResponse<MassShipOrderResult> massShipOrder(MassShipOrderRequest request,
                                                                long shopId, String accessToken) {
        return massShipOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch-ship orders; shop resolved by shopId. */
    public ShopeeApiResponse<MassShipOrderResult> massShipOrder(MassShipOrderRequest request,
                                                                long shopId) {
        return massShipOrder(request, client.registry().target(shopId));
    }

    /** Batch-ship orders; shop resolved by alias. */
    public ShopeeApiResponse<MassShipOrderResult> massShipOrder(MassShipOrderRequest request,
                                                                String shopAlias) {
        return massShipOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<MassShipOrderResult> massShipOrder(MassShipOrderRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_MASS_SHIP_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, MassShipOrderResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_shipping_order
    // ------------------------------------------------------------------

    /** Update the shipping order (explicit access token). */
    public ShopeeApiResponse<Void> updateShippingOrder(UpdateShippingOrderRequest request,
                                                       long shopId, String accessToken) {
        return updateShippingOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the shipping order; shop resolved by shopId. */
    public ShopeeApiResponse<Void> updateShippingOrder(UpdateShippingOrderRequest request,
                                                       long shopId) {
        return updateShippingOrder(request, client.registry().target(shopId));
    }

    /** Update the shipping order; shop resolved by alias. */
    public ShopeeApiResponse<Void> updateShippingOrder(UpdateShippingOrderRequest request,
                                                       String shopAlias) {
        return updateShippingOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateShippingOrder(UpdateShippingOrderRequest request,
                                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SHIPPING_ORDER,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_tracking_number
    // ------------------------------------------------------------------

    /** Get the tracking number of an order (explicit access token). */
    public ShopeeApiResponse<GetTrackingNumberResult> getTrackingNumber(
            GetTrackingNumberRequest request, long shopId, String accessToken) {
        return getTrackingNumber(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the tracking number of an order; shop resolved by shopId. */
    public ShopeeApiResponse<GetTrackingNumberResult> getTrackingNumber(
            GetTrackingNumberRequest request, long shopId) {
        return getTrackingNumber(request, client.registry().target(shopId));
    }

    /** Get the tracking number of an order; shop resolved by alias. */
    public ShopeeApiResponse<GetTrackingNumberResult> getTrackingNumber(
            GetTrackingNumberRequest request, String shopAlias) {
        return getTrackingNumber(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTrackingNumberResult> getTrackingNumber(
            GetTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TRACKING_NUMBER,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_mass_tracking_number
    // ------------------------------------------------------------------

    /** Batch-get tracking numbers (explicit access token). */
    public ShopeeApiResponse<GetMassTrackingNumberResult> getMassTrackingNumber(
            GetMassTrackingNumberRequest request, long shopId, String accessToken) {
        return getMassTrackingNumber(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch-get tracking numbers; shop resolved by shopId. */
    public ShopeeApiResponse<GetMassTrackingNumberResult> getMassTrackingNumber(
            GetMassTrackingNumberRequest request, long shopId) {
        return getMassTrackingNumber(request, client.registry().target(shopId));
    }

    /** Batch-get tracking numbers; shop resolved by alias. */
    public ShopeeApiResponse<GetMassTrackingNumberResult> getMassTrackingNumber(
            GetMassTrackingNumberRequest request, String shopAlias) {
        return getMassTrackingNumber(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMassTrackingNumberResult> getMassTrackingNumber(
            GetMassTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_MASS_TRACKING_NUMBER,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetMassTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_shipping_document_parameter
    // ------------------------------------------------------------------

    /** Get the shipping document parameters (explicit access token). */
    public ShopeeApiResponse<GetShippingDocumentParameterResult> getShippingDocumentParameter(
            GetShippingDocumentParameterRequest request, long shopId, String accessToken) {
        return getShippingDocumentParameter(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping document parameters; shop resolved by shopId. */
    public ShopeeApiResponse<GetShippingDocumentParameterResult> getShippingDocumentParameter(
            GetShippingDocumentParameterRequest request, long shopId) {
        return getShippingDocumentParameter(request, client.registry().target(shopId));
    }

    /** Get the shipping document parameters; shop resolved by alias. */
    public ShopeeApiResponse<GetShippingDocumentParameterResult> getShippingDocumentParameter(
            GetShippingDocumentParameterRequest request, String shopAlias) {
        return getShippingDocumentParameter(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingDocumentParameterResult> getShippingDocumentParameter(
            GetShippingDocumentParameterRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_SHIPPING_DOCUMENT_PARAMETER,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShippingDocumentParameterResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.create_shipping_document
    // ------------------------------------------------------------------

    /** Create a shipping document task (explicit access token). */
    public ShopeeApiResponse<CreateShippingDocumentResult> createShippingDocument(
            CreateShippingDocumentRequest request, long shopId, String accessToken) {
        return createShippingDocument(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a shipping document task; shop resolved by shopId. */
    public ShopeeApiResponse<CreateShippingDocumentResult> createShippingDocument(
            CreateShippingDocumentRequest request, long shopId) {
        return createShippingDocument(request, client.registry().target(shopId));
    }

    /** Create a shipping document task; shop resolved by alias. */
    public ShopeeApiResponse<CreateShippingDocumentResult> createShippingDocument(
            CreateShippingDocumentRequest request, String shopAlias) {
        return createShippingDocument(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CreateShippingDocumentResult> createShippingDocument(
            CreateShippingDocumentRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CREATE_SHIPPING_DOCUMENT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreateShippingDocumentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_shipping_document_result
    // ------------------------------------------------------------------

    /** Poll the shipping document task status (explicit access token). */
    public ShopeeApiResponse<GetShippingDocumentResultResult> getShippingDocumentResult(
            GetShippingDocumentResultRequest request, long shopId, String accessToken) {
        return getShippingDocumentResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Poll the shipping document task status; shop resolved by shopId. */
    public ShopeeApiResponse<GetShippingDocumentResultResult> getShippingDocumentResult(
            GetShippingDocumentResultRequest request, long shopId) {
        return getShippingDocumentResult(request, client.registry().target(shopId));
    }

    /** Poll the shipping document task status; shop resolved by alias. */
    public ShopeeApiResponse<GetShippingDocumentResultResult> getShippingDocumentResult(
            GetShippingDocumentResultRequest request, String shopAlias) {
        return getShippingDocumentResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingDocumentResultResult> getShippingDocumentResult(
            GetShippingDocumentResultRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_SHIPPING_DOCUMENT_RESULT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShippingDocumentResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_shipping_document (binary)
    // ------------------------------------------------------------------

    /**
     * Download the shipping document (waybill file, explicit access token).
     * The successful answer is the binary file itself, not the JSON
     * envelope; see {@link #downloadShippingDocumentAsResponse} for the
     * raw HTTP result.
     *
     * @return the waybill bytes
     */
    public byte[] downloadShippingDocument(DownloadShippingDocumentRequest request,
                                           long shopId, String accessToken) {
        return downloadShippingDocumentAsResponse(request, ShopTarget.of(shopId, accessToken))
                .getBodyBytes();
    }

    /** Download the shipping document; shop resolved by shopId. */
    public byte[] downloadShippingDocument(DownloadShippingDocumentRequest request,
                                           long shopId) {
        return downloadShippingDocumentAsResponse(request, client.registry().target(shopId))
                .getBodyBytes();
    }

    /** Download the shipping document; shop resolved by alias. */
    public byte[] downloadShippingDocument(DownloadShippingDocumentRequest request,
                                           String shopAlias) {
        return downloadShippingDocumentAsResponse(request, client.registry().target(shopAlias))
                .getBodyBytes();
    }

    /**
     * Same as {@link #downloadShippingDocument(DownloadShippingDocumentRequest,
     * long, String)} but returns the raw {@link BinaryHttpResponse}
     * (status + bytes + content type).
     */
    public BinaryHttpResponse downloadShippingDocumentAsResponse(
            DownloadShippingDocumentRequest request, long shopId, String accessToken) {
        return downloadShippingDocumentAsResponse(request, ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse downloadShippingDocumentAsResponse(
            DownloadShippingDocumentRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DOWNLOAD_SHIPPING_DOCUMENT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_shipping_document_data_info
    // ------------------------------------------------------------------

    /** Get the shipping document data info (explicit access token). */
    public ShopeeApiResponse<GetShippingDocumentDataInfoResult> getShippingDocumentDataInfo(
            GetShippingDocumentDataInfoRequest request, long shopId, String accessToken) {
        return getShippingDocumentDataInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping document data info; shop resolved by shopId. */
    public ShopeeApiResponse<GetShippingDocumentDataInfoResult> getShippingDocumentDataInfo(
            GetShippingDocumentDataInfoRequest request, long shopId) {
        return getShippingDocumentDataInfo(request, client.registry().target(shopId));
    }

    /** Get the shipping document data info; shop resolved by alias. */
    public ShopeeApiResponse<GetShippingDocumentDataInfoResult> getShippingDocumentDataInfo(
            GetShippingDocumentDataInfoRequest request, String shopAlias) {
        return getShippingDocumentDataInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingDocumentDataInfoResult> getShippingDocumentDataInfo(
            GetShippingDocumentDataInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_SHIPPING_DOCUMENT_DATA_INFO,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShippingDocumentDataInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_tracking_info
    // ------------------------------------------------------------------

    /** Get the tracking info of an order (explicit access token). */
    public ShopeeApiResponse<GetTrackingInfoResult> getTrackingInfo(
            GetTrackingInfoRequest request, long shopId, String accessToken) {
        return getTrackingInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the tracking info of an order; shop resolved by shopId. */
    public ShopeeApiResponse<GetTrackingInfoResult> getTrackingInfo(
            GetTrackingInfoRequest request, long shopId) {
        return getTrackingInfo(request, client.registry().target(shopId));
    }

    /** Get the tracking info of an order; shop resolved by alias. */
    public ShopeeApiResponse<GetTrackingInfoResult> getTrackingInfo(
            GetTrackingInfoRequest request, String shopAlias) {
        return getTrackingInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTrackingInfoResult> getTrackingInfo(
            GetTrackingInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TRACKING_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetTrackingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_to_label (binary)
    // ------------------------------------------------------------------

    /**
     * Download the TO label file (binary, explicit access token).
     *
     * @return the label file bytes
     */
    public byte[] downloadToLabel(DownloadToLabelRequest request,
                                  long shopId, String accessToken) {
        return downloadToLabelAsResponse(request, ShopTarget.of(shopId, accessToken))
                .getBodyBytes();
    }

    /** Download the TO label file; shop resolved by shopId. */
    public byte[] downloadToLabel(DownloadToLabelRequest request, long shopId) {
        return downloadToLabelAsResponse(request, client.registry().target(shopId))
                .getBodyBytes();
    }

    /** Download the TO label file; shop resolved by alias. */
    public byte[] downloadToLabel(DownloadToLabelRequest request, String shopAlias) {
        return downloadToLabelAsResponse(request, client.registry().target(shopAlias))
                .getBodyBytes();
    }

    /**
     * Same as {@link #downloadToLabel(DownloadToLabelRequest, long, String)}
     * but returns the raw {@link BinaryHttpResponse}.
     */
    public BinaryHttpResponse downloadToLabelAsResponse(DownloadToLabelRequest request,
                                                        long shopId, String accessToken) {
        return downloadToLabelAsResponse(request, ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse downloadToLabelAsResponse(DownloadToLabelRequest request,
                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DOWNLOAD_TO_LABEL, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_to_label_filelink (flat response)
    // ------------------------------------------------------------------

    /** Get the TO label download link (explicit access token). */
    public ShopeeApiResponse<FileLinkResult> downloadToLabelFilelink(
            DownloadToLabelFilelinkRequest request, long shopId, String accessToken) {
        return downloadToLabelFilelink(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the TO label download link; shop resolved by shopId. */
    public ShopeeApiResponse<FileLinkResult> downloadToLabelFilelink(
            DownloadToLabelFilelinkRequest request, long shopId) {
        return downloadToLabelFilelink(request, client.registry().target(shopId));
    }

    /** Get the TO label download link; shop resolved by alias. */
    public ShopeeApiResponse<FileLinkResult> downloadToLabelFilelink(
            DownloadToLabelFilelinkRequest request, String shopAlias) {
        return downloadToLabelFilelink(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FileLinkResult> downloadToLabelFilelink(
            DownloadToLabelFilelinkRequest request, ShopTarget target) {
        // The answer is a flat {"file_link": "..."} without the envelope.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_DOWNLOAD_TO_LABEL_FILELINK).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .payload(request.toPayload()).dataField("*")
                .build();
        return client.execute(target, apiRequest, FileLinkResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.create_shipping_document_job
    // ------------------------------------------------------------------

    /** Create a shipping document job (explicit access token). */
    public ShopeeApiResponse<CreateShippingDocumentJobResult> createShippingDocumentJob(
            CreateShippingDocumentJobRequest request, long shopId, String accessToken) {
        return createShippingDocumentJob(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a shipping document job; shop resolved by shopId. */
    public ShopeeApiResponse<CreateShippingDocumentJobResult> createShippingDocumentJob(
            CreateShippingDocumentJobRequest request, long shopId) {
        return createShippingDocumentJob(request, client.registry().target(shopId));
    }

    /** Create a shipping document job; shop resolved by alias. */
    public ShopeeApiResponse<CreateShippingDocumentJobResult> createShippingDocumentJob(
            CreateShippingDocumentJobRequest request, String shopAlias) {
        return createShippingDocumentJob(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CreateShippingDocumentJobResult> createShippingDocumentJob(
            CreateShippingDocumentJobRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CREATE_SHIPPING_DOCUMENT_JOB,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreateShippingDocumentJobResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_shipping_document_job_status
    // ------------------------------------------------------------------

    /** Get the shipping document job status (explicit access token). */
    public ShopeeApiResponse<GetShippingDocumentJobStatusResult> getShippingDocumentJobStatus(
            GetShippingDocumentJobStatusRequest request, long shopId, String accessToken) {
        return getShippingDocumentJobStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping document job status; shop resolved by shopId. */
    public ShopeeApiResponse<GetShippingDocumentJobStatusResult> getShippingDocumentJobStatus(
            GetShippingDocumentJobStatusRequest request, long shopId) {
        return getShippingDocumentJobStatus(request, client.registry().target(shopId));
    }

    /** Get the shipping document job status; shop resolved by alias. */
    public ShopeeApiResponse<GetShippingDocumentJobStatusResult> getShippingDocumentJobStatus(
            GetShippingDocumentJobStatusRequest request, String shopAlias) {
        return getShippingDocumentJobStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingDocumentJobStatusResult> getShippingDocumentJobStatus(
            GetShippingDocumentJobStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_GET_SHIPPING_DOCUMENT_JOB_STATUS, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShippingDocumentJobStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_shipping_document_job (binary)
    // ------------------------------------------------------------------

    /**
     * Download the shipping document job file (binary, explicit access
     * token).
     *
     * @return the file bytes
     */
    public byte[] downloadShippingDocumentJob(DownloadShippingDocumentJobRequest request,
                                              long shopId, String accessToken) {
        return downloadShippingDocumentJobAsResponse(request,
                ShopTarget.of(shopId, accessToken)).getBodyBytes();
    }

    /** Download the shipping document job file; shop resolved by shopId. */
    public byte[] downloadShippingDocumentJob(DownloadShippingDocumentJobRequest request,
                                              long shopId) {
        return downloadShippingDocumentJobAsResponse(request,
                client.registry().target(shopId)).getBodyBytes();
    }

    /** Download the shipping document job file; shop resolved by alias. */
    public byte[] downloadShippingDocumentJob(DownloadShippingDocumentJobRequest request,
                                              String shopAlias) {
        return downloadShippingDocumentJobAsResponse(request,
                client.registry().target(shopAlias)).getBodyBytes();
    }

    /**
     * Same as {@link #downloadShippingDocumentJob(DownloadShippingDocumentJobRequest,
     * long, String)} but returns the raw {@link BinaryHttpResponse}.
     */
    public BinaryHttpResponse downloadShippingDocumentJobAsResponse(
            DownloadShippingDocumentJobRequest request, long shopId, String accessToken) {
        return downloadShippingDocumentJobAsResponse(request, ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse downloadShippingDocumentJobAsResponse(
            DownloadShippingDocumentJobRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DOWNLOAD_SHIPPING_DOCUMENT_JOB,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_shipping_document_job_filelink (flat)
    // ------------------------------------------------------------------

    /** Get the shipping document job download link (explicit access token). */
    public ShopeeApiResponse<FileLinkResult> downloadShippingDocumentJobFilelink(
            DownloadShippingDocumentJobFilelinkRequest request, long shopId, String accessToken) {
        return downloadShippingDocumentJobFilelink(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping document job download link; shop resolved by shopId. */
    public ShopeeApiResponse<FileLinkResult> downloadShippingDocumentJobFilelink(
            DownloadShippingDocumentJobFilelinkRequest request, long shopId) {
        return downloadShippingDocumentJobFilelink(request, client.registry().target(shopId));
    }

    /** Get the shipping document job download link; shop resolved by alias. */
    public ShopeeApiResponse<FileLinkResult> downloadShippingDocumentJobFilelink(
            DownloadShippingDocumentJobFilelinkRequest request, String shopAlias) {
        return downloadShippingDocumentJobFilelink(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<FileLinkResult> downloadShippingDocumentJobFilelink(
            DownloadShippingDocumentJobFilelinkRequest request, ShopTarget target) {
        // The answer is a flat {"file_link": "..."} without the envelope.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_DOWNLOAD_SHIPPING_DOCUMENT_JOB_FILELINK).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .payload(request.toPayload()).dataField("*")
                .build();
        return client.execute(target, apiRequest, FileLinkResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_address_list
    // ------------------------------------------------------------------

    /** Get the shop address list (explicit access token). */
    public ShopeeApiResponse<GetAddressListResult> getAddressList(long shopId,
                                                                  String accessToken) {
        return getAddressList(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop address list; shop resolved by shopId. */
    public ShopeeApiResponse<GetAddressListResult> getAddressList(long shopId) {
        return getAddressList(client.registry().target(shopId));
    }

    /** Get the shop address list; shop resolved by alias. */
    public ShopeeApiResponse<GetAddressListResult> getAddressList(String shopAlias) {
        return getAddressList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAddressListResult> getAddressList(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ADDRESS_LIST, ApiType.SHOP,
                target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, GetAddressListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.set_address_config
    // ------------------------------------------------------------------

    /** Set the address configuration (explicit access token). */
    public ShopeeApiResponse<Void> setAddressConfig(SetAddressConfigRequest request,
                                                    long shopId, String accessToken) {
        return setAddressConfig(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the address configuration; shop resolved by shopId. */
    public ShopeeApiResponse<Void> setAddressConfig(SetAddressConfigRequest request,
                                                    long shopId) {
        return setAddressConfig(request, client.registry().target(shopId));
    }

    /** Set the address configuration; shop resolved by alias. */
    public ShopeeApiResponse<Void> setAddressConfig(SetAddressConfigRequest request,
                                                    String shopAlias) {
        return setAddressConfig(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> setAddressConfig(SetAddressConfigRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_ADDRESS_CONFIG, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_address
    // ------------------------------------------------------------------

    /** Update a shop address (explicit access token). */
    public ShopeeApiResponse<Void> updateAddress(UpdateAddressRequest request,
                                                 long shopId, String accessToken) {
        return updateAddress(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a shop address; shop resolved by shopId. */
    public ShopeeApiResponse<Void> updateAddress(UpdateAddressRequest request, long shopId) {
        return updateAddress(request, client.registry().target(shopId));
    }

    /** Update a shop address; shop resolved by alias. */
    public ShopeeApiResponse<Void> updateAddress(UpdateAddressRequest request, String shopAlias) {
        return updateAddress(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateAddress(UpdateAddressRequest request,
                                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_ADDRESS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.delete_address
    // ------------------------------------------------------------------

    /** Delete a shop address (explicit access token). */
    public ShopeeApiResponse<Void> deleteAddress(DeleteAddressRequest request,
                                                 long shopId, String accessToken) {
        return deleteAddress(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a shop address; shop resolved by shopId. */
    public ShopeeApiResponse<Void> deleteAddress(DeleteAddressRequest request, long shopId) {
        return deleteAddress(request, client.registry().target(shopId));
    }

    /** Delete a shop address; shop resolved by alias. */
    public ShopeeApiResponse<Void> deleteAddress(DeleteAddressRequest request, String shopAlias) {
        return deleteAddress(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteAddress(DeleteAddressRequest request,
                                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_ADDRESS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_channel_list
    // ------------------------------------------------------------------

    /** Get the logistics channel list (explicit access token). */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(long shopId,
                                                                  String accessToken) {
        return getChannelList(ShopTarget.of(shopId, accessToken));
    }

    /** Get the logistics channel list; shop resolved by shopId. */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(long shopId) {
        return getChannelList(client.registry().target(shopId));
    }

    /** Get the logistics channel list; shop resolved by alias. */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(String shopAlias) {
        return getChannelList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetChannelListResult> getChannelList(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CHANNEL_LIST, ApiType.SHOP,
                target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, GetChannelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_channel
    // ------------------------------------------------------------------

    /** Update a logistics channel (explicit access token). */
    public ShopeeApiResponse<UpdateChannelResult> updateChannel(UpdateChannelRequest request,
                                                                long shopId, String accessToken) {
        return updateChannel(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a logistics channel; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateChannelResult> updateChannel(UpdateChannelRequest request,
                                                                long shopId) {
        return updateChannel(request, client.registry().target(shopId));
    }

    /** Update a logistics channel; shop resolved by alias. */
    public ShopeeApiResponse<UpdateChannelResult> updateChannel(UpdateChannelRequest request,
                                                                String shopAlias) {
        return updateChannel(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateChannelResult> updateChannel(UpdateChannelRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_CHANNEL, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateChannelResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_pause_status
    // ------------------------------------------------------------------

    /** Get the pause status of the shop logistics channels (explicit token). */
    public ShopeeApiResponse<PauseStatusResult> getPauseStatus(long shopId, String accessToken) {
        return getPauseStatus(ShopTarget.of(shopId, accessToken));
    }

    /** Get the pause status; shop resolved by shopId. */
    public ShopeeApiResponse<PauseStatusResult> getPauseStatus(long shopId) {
        return getPauseStatus(client.registry().target(shopId));
    }

    /** Get the pause status; shop resolved by alias. */
    public ShopeeApiResponse<PauseStatusResult> getPauseStatus(String shopAlias) {
        return getPauseStatus(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<PauseStatusResult> getPauseStatus(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PAUSE_STATUS, ApiType.SHOP,
                target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, PauseStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.set_pause_status
    // ------------------------------------------------------------------

    /** Set the pause status of the shop logistics channels (explicit token). */
    public ShopeeApiResponse<PauseStatusResult> setPauseStatus(SetPauseStatusRequest request,
                                                               long shopId, String accessToken) {
        return setPauseStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the pause status; shop resolved by shopId. */
    public ShopeeApiResponse<PauseStatusResult> setPauseStatus(SetPauseStatusRequest request,
                                                               long shopId) {
        return setPauseStatus(request, client.registry().target(shopId));
    }

    /** Set the pause status; shop resolved by alias. */
    public ShopeeApiResponse<PauseStatusResult> setPauseStatus(SetPauseStatusRequest request,
                                                               String shopAlias) {
        return setPauseStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<PauseStatusResult> setPauseStatus(SetPauseStatusRequest request,
                                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_PAUSE_STATUS, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, PauseStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_operating_hours
    // ------------------------------------------------------------------

    /** Get the operating hours of the shop (explicit access token). */
    public ShopeeApiResponse<GetOperatingHoursResult> getOperatingHours(long shopId,
                                                                        String accessToken) {
        return getOperatingHours(ShopTarget.of(shopId, accessToken));
    }

    /** Get the operating hours; shop resolved by shopId. */
    public ShopeeApiResponse<GetOperatingHoursResult> getOperatingHours(long shopId) {
        return getOperatingHours(client.registry().target(shopId));
    }

    /** Get the operating hours; shop resolved by alias. */
    public ShopeeApiResponse<GetOperatingHoursResult> getOperatingHours(String shopAlias) {
        return getOperatingHours(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOperatingHoursResult> getOperatingHours(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_OPERATING_HOURS, ApiType.SHOP,
                target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, GetOperatingHoursResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_operating_hour_restrictions
    // ------------------------------------------------------------------

    /** Get the operating hour restrictions of the shop (explicit token). */
    public ShopeeApiResponse<GetOperatingHourRestrictionsResult> getOperatingHourRestrictions(
            long shopId, String accessToken) {
        return getOperatingHourRestrictions(ShopTarget.of(shopId, accessToken));
    }

    /** Get the operating hour restrictions; shop resolved by shopId. */
    public ShopeeApiResponse<GetOperatingHourRestrictionsResult> getOperatingHourRestrictions(
            long shopId) {
        return getOperatingHourRestrictions(client.registry().target(shopId));
    }

    /** Get the operating hour restrictions; shop resolved by alias. */
    public ShopeeApiResponse<GetOperatingHourRestrictionsResult> getOperatingHourRestrictions(
            String shopAlias) {
        return getOperatingHourRestrictions(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOperatingHourRestrictionsResult> getOperatingHourRestrictions(
            ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.get(PATH_GET_OPERATING_HOUR_RESTRICTIONS, ApiType.SHOP,
                        target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, GetOperatingHourRestrictionsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_operating_hours
    // ------------------------------------------------------------------

    /** Update the operating hours of the shop (explicit access token). */
    public ShopeeApiResponse<UpdateOperatingHoursResult> updateOperatingHours(
            UpdateOperatingHoursRequest request, long shopId, String accessToken) {
        return updateOperatingHours(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the operating hours; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateOperatingHoursResult> updateOperatingHours(
            UpdateOperatingHoursRequest request, long shopId) {
        return updateOperatingHours(request, client.registry().target(shopId));
    }

    /** Update the operating hours; shop resolved by alias. */
    public ShopeeApiResponse<UpdateOperatingHoursResult> updateOperatingHours(
            UpdateOperatingHoursRequest request, String shopAlias) {
        return updateOperatingHours(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateOperatingHoursResult> updateOperatingHours(
            UpdateOperatingHoursRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_OPERATING_HOURS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateOperatingHoursResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.delete_special_operating_hour
    // ------------------------------------------------------------------

    /** Delete a special operating hour (explicit access token). */
    public ShopeeApiResponse<Void> deleteSpecialOperatingHour(
            DeleteSpecialOperatingHourRequest request, long shopId, String accessToken) {
        return deleteSpecialOperatingHour(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a special operating hour; shop resolved by shopId. */
    public ShopeeApiResponse<Void> deleteSpecialOperatingHour(
            DeleteSpecialOperatingHourRequest request, long shopId) {
        return deleteSpecialOperatingHour(request, client.registry().target(shopId));
    }

    /** Delete a special operating hour; shop resolved by alias. */
    public ShopeeApiResponse<Void> deleteSpecialOperatingHour(
            DeleteSpecialOperatingHourRequest request, String shopAlias) {
        return deleteSpecialOperatingHour(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteSpecialOperatingHour(
            DeleteSpecialOperatingHourRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_DELETE_SPECIAL_OPERATING_HOUR, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_order_count_limit_outside_instant_operating_time
    // ------------------------------------------------------------------

    /**
     * Get the order count limit outside Instant OPT (explicit access
     * token).
     */
    public ShopeeApiResponse<GetOrderCountLimitOutsideInstantOperatingTimeResult>
            getOrderCountLimitOutsideInstantOperatingTime(long shopId, String accessToken) {
        return getOrderCountLimitOutsideInstantOperatingTime(
                ShopTarget.of(shopId, accessToken));
    }

    /** Get the order count limit outside Instant OPT; shop resolved by shopId. */
    public ShopeeApiResponse<GetOrderCountLimitOutsideInstantOperatingTimeResult>
            getOrderCountLimitOutsideInstantOperatingTime(long shopId) {
        return getOrderCountLimitOutsideInstantOperatingTime(
                client.registry().target(shopId));
    }

    /** Get the order count limit outside Instant OPT; shop resolved by alias. */
    public ShopeeApiResponse<GetOrderCountLimitOutsideInstantOperatingTimeResult>
            getOrderCountLimitOutsideInstantOperatingTime(String shopAlias) {
        return getOrderCountLimitOutsideInstantOperatingTime(
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOrderCountLimitOutsideInstantOperatingTimeResult>
            getOrderCountLimitOutsideInstantOperatingTime(ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.get(PATH_GET_ORDER_COUNT_LIMIT_OUTSIDE_INSTANT_OPERATING_TIME,
                        ApiType.SHOP, target.getScopeId(),
                        new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest,
                GetOrderCountLimitOutsideInstantOperatingTimeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.set_order_count_limit_outside_instant_operating_time
    // ------------------------------------------------------------------

    /**
     * Set the order count limit outside Instant OPT (explicit access
     * token).
     */
    public ShopeeApiResponse<SetOrderCountLimitOutsideInstantOperatingTimeResult>
            setOrderCountLimitOutsideInstantOperatingTime(
                    SetOrderCountLimitOutsideInstantOperatingTimeRequest request, long shopId,
                    String accessToken) {
        return setOrderCountLimitOutsideInstantOperatingTime(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Set the order count limit outside Instant OPT; shop resolved by shopId. */
    public ShopeeApiResponse<SetOrderCountLimitOutsideInstantOperatingTimeResult>
            setOrderCountLimitOutsideInstantOperatingTime(
                    SetOrderCountLimitOutsideInstantOperatingTimeRequest request, long shopId) {
        return setOrderCountLimitOutsideInstantOperatingTime(request,
                client.registry().target(shopId));
    }

    /** Set the order count limit outside Instant OPT; shop resolved by alias. */
    public ShopeeApiResponse<SetOrderCountLimitOutsideInstantOperatingTimeResult>
            setOrderCountLimitOutsideInstantOperatingTime(
                    SetOrderCountLimitOutsideInstantOperatingTimeRequest request, String shopAlias) {
        return setOrderCountLimitOutsideInstantOperatingTime(request,
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SetOrderCountLimitOutsideInstantOperatingTimeResult>
            setOrderCountLimitOutsideInstantOperatingTime(
                    SetOrderCountLimitOutsideInstantOperatingTimeRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_SET_ORDER_COUNT_LIMIT_OUTSIDE_INSTANT_OPERATING_TIME,
                        ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                SetOrderCountLimitOutsideInstantOperatingTimeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.batch_update_tpf_warehouse_tracking_status
    // ------------------------------------------------------------------

    /**
     * Batch update the 3PF warehouse tracking status (explicit access
     * token).
     */
    public ShopeeApiResponse<BatchUpdateTpfWarehouseTrackingStatusResult>
            batchUpdateTpfWarehouseTrackingStatus(
                    BatchUpdateTpfWarehouseTrackingStatusRequest request, long shopId,
                    String accessToken) {
        return batchUpdateTpfWarehouseTrackingStatus(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Batch update the 3PF warehouse tracking status; shop resolved by shopId. */
    public ShopeeApiResponse<BatchUpdateTpfWarehouseTrackingStatusResult>
            batchUpdateTpfWarehouseTrackingStatus(
                    BatchUpdateTpfWarehouseTrackingStatusRequest request, long shopId) {
        return batchUpdateTpfWarehouseTrackingStatus(request,
                client.registry().target(shopId));
    }

    /** Batch update the 3PF warehouse tracking status; shop resolved by alias. */
    public ShopeeApiResponse<BatchUpdateTpfWarehouseTrackingStatusResult>
            batchUpdateTpfWarehouseTrackingStatus(
                    BatchUpdateTpfWarehouseTrackingStatusRequest request, String shopAlias) {
        return batchUpdateTpfWarehouseTrackingStatus(request,
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchUpdateTpfWarehouseTrackingStatusResult>
            batchUpdateTpfWarehouseTrackingStatus(
                    BatchUpdateTpfWarehouseTrackingStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_BATCH_UPDATE_TPF_WAREHOUSE_TRACKING_STATUS,
                        ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                BatchUpdateTpfWarehouseTrackingStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.batch_ship_order
    // ------------------------------------------------------------------

    /** Batch ship orders (explicit access token). */
    public ShopeeApiResponse<BatchShipOrderResult> batchShipOrder(
            BatchShipOrderRequest request, long shopId, String accessToken) {
        return batchShipOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch ship orders; shop resolved by shopId. */
    public ShopeeApiResponse<BatchShipOrderResult> batchShipOrder(
            BatchShipOrderRequest request, long shopId) {
        return batchShipOrder(request, client.registry().target(shopId));
    }

    /** Batch ship orders; shop resolved by alias. */
    public ShopeeApiResponse<BatchShipOrderResult> batchShipOrder(
            BatchShipOrderRequest request, String shopAlias) {
        return batchShipOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchShipOrderResult> batchShipOrder(
            BatchShipOrderRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BATCH_SHIP_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchShipOrderResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_tracking_status
    // ------------------------------------------------------------------

    /** Update the tracking status of an order (explicit access token). */
    public ShopeeApiResponse<UpdateTrackingStatusResult> updateTrackingStatus(
            UpdateTrackingStatusRequest request, long shopId, String accessToken) {
        return updateTrackingStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the tracking status of an order; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateTrackingStatusResult> updateTrackingStatus(
            UpdateTrackingStatusRequest request, long shopId) {
        return updateTrackingStatus(request, client.registry().target(shopId));
    }

    /** Update the tracking status of an order; shop resolved by alias. */
    public ShopeeApiResponse<UpdateTrackingStatusResult> updateTrackingStatus(
            UpdateTrackingStatusRequest request, String shopAlias) {
        return updateTrackingStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateTrackingStatusResult> updateTrackingStatus(
            UpdateTrackingStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_TRACKING_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateTrackingStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_shipping_parameter
    // ------------------------------------------------------------------

    /** Get the shipping parameter of a booking (explicit access token). */
    public ShopeeApiResponse<GetBookingShippingParameterResult>
            getBookingShippingParameter(GetBookingShippingParameterRequest request,
                                        long shopId, String accessToken) {
        return getBookingShippingParameter(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipping parameter of a booking; shop resolved by shopId. */
    public ShopeeApiResponse<GetBookingShippingParameterResult>
            getBookingShippingParameter(GetBookingShippingParameterRequest request,
                                        long shopId) {
        return getBookingShippingParameter(request, client.registry().target(shopId));
    }

    /** Get the shipping parameter of a booking; shop resolved by alias. */
    public ShopeeApiResponse<GetBookingShippingParameterResult>
            getBookingShippingParameter(GetBookingShippingParameterRequest request,
                                        String shopAlias) {
        return getBookingShippingParameter(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingShippingParameterResult>
            getBookingShippingParameter(GetBookingShippingParameterRequest request,
                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_BOOKING_SHIPPING_PARAMETER, ApiType.SHOP, target.getScopeId(),
                request.toQueryParams());
        return client.execute(target, apiRequest, GetBookingShippingParameterResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.ship_booking
    // ------------------------------------------------------------------

    /** Ship a booking (explicit access token). */
    public ShopeeApiResponse<Void> shipBooking(ShipBookingRequest request, long shopId,
                                               String accessToken) {
        return shipBooking(request, ShopTarget.of(shopId, accessToken));
    }

    /** Ship a booking; shop resolved by shopId. */
    public ShopeeApiResponse<Void> shipBooking(ShipBookingRequest request, long shopId) {
        return shipBooking(request, client.registry().target(shopId));
    }

    /** Ship a booking; shop resolved by alias. */
    public ShopeeApiResponse<Void> shipBooking(ShipBookingRequest request, String shopAlias) {
        return shipBooking(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> shipBooking(ShipBookingRequest request,
                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHIP_BOOKING, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_tracking_number (flat response)
    // ------------------------------------------------------------------

    /** Get the tracking number of a booking (explicit access token). */
    public ShopeeApiResponse<BookingTrackingNumberResult> getBookingTrackingNumber(
            GetBookingTrackingNumberRequest request, long shopId, String accessToken) {
        return getBookingTrackingNumber(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the tracking number of a booking; shop resolved by shopId. */
    public ShopeeApiResponse<BookingTrackingNumberResult> getBookingTrackingNumber(
            GetBookingTrackingNumberRequest request, long shopId) {
        return getBookingTrackingNumber(request, client.registry().target(shopId));
    }

    /** Get the tracking number of a booking; shop resolved by alias. */
    public ShopeeApiResponse<BookingTrackingNumberResult> getBookingTrackingNumber(
            GetBookingTrackingNumberRequest request, String shopAlias) {
        return getBookingTrackingNumber(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BookingTrackingNumberResult> getBookingTrackingNumber(
            GetBookingTrackingNumberRequest request, ShopTarget target) {
        // The tracking number sits at the top level, no response envelope.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_BOOKING_TRACKING_NUMBER).apiType(ApiType.SHOP)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .queryParams(request.toQueryParams()).dataField("*")
                .build();
        return client.execute(target, apiRequest, BookingTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_shipping_document_parameter
    // ------------------------------------------------------------------

    /** Get the booking shipping document parameter (explicit access token). */
    public ShopeeApiResponse<GetBookingShippingDocumentParameterResult>
            getBookingShippingDocumentParameter(
                    GetBookingShippingDocumentParameterRequest request, long shopId,
                    String accessToken) {
        return getBookingShippingDocumentParameter(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Get the booking shipping document parameter; shop resolved by shopId. */
    public ShopeeApiResponse<GetBookingShippingDocumentParameterResult>
            getBookingShippingDocumentParameter(
                    GetBookingShippingDocumentParameterRequest request, long shopId) {
        return getBookingShippingDocumentParameter(request,
                client.registry().target(shopId));
    }

    /** Get the booking shipping document parameter; shop resolved by alias. */
    public ShopeeApiResponse<GetBookingShippingDocumentParameterResult>
            getBookingShippingDocumentParameter(
                    GetBookingShippingDocumentParameterRequest request, String shopAlias) {
        return getBookingShippingDocumentParameter(request,
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingShippingDocumentParameterResult>
            getBookingShippingDocumentParameter(
                    GetBookingShippingDocumentParameterRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_GET_BOOKING_SHIPPING_DOCUMENT_PARAMETER, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetBookingShippingDocumentParameterResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.create_booking_shipping_document
    // ------------------------------------------------------------------

    /** Create a booking shipping document task (explicit access token). */
    public ShopeeApiResponse<CreateBookingShippingDocumentResult>
            createBookingShippingDocument(CreateBookingShippingDocumentRequest request,
                                          long shopId, String accessToken) {
        return createBookingShippingDocument(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a booking shipping document task; shop resolved by shopId. */
    public ShopeeApiResponse<CreateBookingShippingDocumentResult>
            createBookingShippingDocument(CreateBookingShippingDocumentRequest request,
                                          long shopId) {
        return createBookingShippingDocument(request, client.registry().target(shopId));
    }

    /** Create a booking shipping document task; shop resolved by alias. */
    public ShopeeApiResponse<CreateBookingShippingDocumentResult>
            createBookingShippingDocument(CreateBookingShippingDocumentRequest request,
                                          String shopAlias) {
        return createBookingShippingDocument(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CreateBookingShippingDocumentResult>
            createBookingShippingDocument(CreateBookingShippingDocumentRequest request,
                                          ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_CREATE_BOOKING_SHIPPING_DOCUMENT, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreateBookingShippingDocumentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_shipping_document_result
    // ------------------------------------------------------------------

    /** Poll the booking shipping document task status (explicit token). */
    public ShopeeApiResponse<GetBookingShippingDocumentResultResult>
            getBookingShippingDocumentResult(GetBookingShippingDocumentResultRequest request,
                                             long shopId, String accessToken) {
        return getBookingShippingDocumentResult(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Poll the booking shipping document task status; shop resolved by shopId. */
    public ShopeeApiResponse<GetBookingShippingDocumentResultResult>
            getBookingShippingDocumentResult(GetBookingShippingDocumentResultRequest request,
                                             long shopId) {
        return getBookingShippingDocumentResult(request, client.registry().target(shopId));
    }

    /** Poll the booking shipping document task status; shop resolved by alias. */
    public ShopeeApiResponse<GetBookingShippingDocumentResultResult>
            getBookingShippingDocumentResult(GetBookingShippingDocumentResultRequest request,
                                             String shopAlias) {
        return getBookingShippingDocumentResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingShippingDocumentResultResult>
            getBookingShippingDocumentResult(GetBookingShippingDocumentResultRequest request,
                                             ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_GET_BOOKING_SHIPPING_DOCUMENT_RESULT, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetBookingShippingDocumentResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.download_booking_shipping_document (binary)
    // ------------------------------------------------------------------

    /**
     * Download the booking shipping document (waybill file, explicit
     * access token).
     *
     * @return the waybill bytes
     */
    public byte[] downloadBookingShippingDocument(
            DownloadBookingShippingDocumentRequest request, long shopId, String accessToken) {
        return downloadBookingShippingDocumentAsResponse(request,
                ShopTarget.of(shopId, accessToken)).getBodyBytes();
    }

    /** Download the booking shipping document; shop resolved by shopId. */
    public byte[] downloadBookingShippingDocument(
            DownloadBookingShippingDocumentRequest request, long shopId) {
        return downloadBookingShippingDocumentAsResponse(request,
                client.registry().target(shopId)).getBodyBytes();
    }

    /** Download the booking shipping document; shop resolved by alias. */
    public byte[] downloadBookingShippingDocument(
            DownloadBookingShippingDocumentRequest request, String shopAlias) {
        return downloadBookingShippingDocumentAsResponse(request,
                client.registry().target(shopAlias)).getBodyBytes();
    }

    /**
     * Same as {@link #downloadBookingShippingDocument(
     * DownloadBookingShippingDocumentRequest, long, String)} but returns
     * the raw {@link BinaryHttpResponse}.
     */
    public BinaryHttpResponse downloadBookingShippingDocumentAsResponse(
            DownloadBookingShippingDocumentRequest request, long shopId, String accessToken) {
        return downloadBookingShippingDocumentAsResponse(request,
                ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse downloadBookingShippingDocumentAsResponse(
            DownloadBookingShippingDocumentRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_DOWNLOAD_BOOKING_SHIPPING_DOCUMENT, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_shipping_document_data_info
    // ------------------------------------------------------------------

    /** Get the booking shipping document data info (explicit access token). */
    public ShopeeApiResponse<GetBookingShippingDocumentDataInfoResult>
            getBookingShippingDocumentDataInfo(
                    GetBookingShippingDocumentDataInfoRequest request, long shopId,
                    String accessToken) {
        return getBookingShippingDocumentDataInfo(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Get the booking shipping document data info; shop resolved by shopId. */
    public ShopeeApiResponse<GetBookingShippingDocumentDataInfoResult>
            getBookingShippingDocumentDataInfo(
                    GetBookingShippingDocumentDataInfoRequest request, long shopId) {
        return getBookingShippingDocumentDataInfo(request, client.registry().target(shopId));
    }

    /** Get the booking shipping document data info; shop resolved by alias. */
    public ShopeeApiResponse<GetBookingShippingDocumentDataInfoResult>
            getBookingShippingDocumentDataInfo(
                    GetBookingShippingDocumentDataInfoRequest request, String shopAlias) {
        return getBookingShippingDocumentDataInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingShippingDocumentDataInfoResult>
            getBookingShippingDocumentDataInfo(
                    GetBookingShippingDocumentDataInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_GET_BOOKING_SHIPPING_DOCUMENT_DATA_INFO, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetBookingShippingDocumentDataInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_booking_tracking_info
    // ------------------------------------------------------------------

    /** Get the tracking info of a booking (explicit access token). */
    public ShopeeApiResponse<GetBookingTrackingInfoResult> getBookingTrackingInfo(
            GetBookingTrackingInfoRequest request, long shopId, String accessToken) {
        return getBookingTrackingInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the tracking info of a booking; shop resolved by shopId. */
    public ShopeeApiResponse<GetBookingTrackingInfoResult> getBookingTrackingInfo(
            GetBookingTrackingInfoRequest request, long shopId) {
        return getBookingTrackingInfo(request, client.registry().target(shopId));
    }

    /** Get the tracking info of a booking; shop resolved by alias. */
    public ShopeeApiResponse<GetBookingTrackingInfoResult> getBookingTrackingInfo(
            GetBookingTrackingInfoRequest request, String shopAlias) {
        return getBookingTrackingInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingTrackingInfoResult> getBookingTrackingInfo(
            GetBookingTrackingInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BOOKING_TRACKING_INFO,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBookingTrackingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.get_mart_packaging_info
    // ------------------------------------------------------------------

    /** Get the mart packaging info (explicit access token). */
    public ShopeeApiResponse<MartPackagingInfoResult> getMartPackagingInfo(long shopId,
                                                                           String accessToken) {
        return getMartPackagingInfo(ShopTarget.of(shopId, accessToken));
    }

    /** Get the mart packaging info; shop resolved by shopId. */
    public ShopeeApiResponse<MartPackagingInfoResult> getMartPackagingInfo(long shopId) {
        return getMartPackagingInfo(client.registry().target(shopId));
    }

    /** Get the mart packaging info; shop resolved by alias. */
    public ShopeeApiResponse<MartPackagingInfoResult> getMartPackagingInfo(String shopAlias) {
        return getMartPackagingInfo(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<MartPackagingInfoResult> getMartPackagingInfo(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_MART_PACKAGING_INFO,
                ApiType.SHOP, target.getScopeId(), new java.util.HashMap<String, String>());
        return client.execute(target, apiRequest, MartPackagingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.set_mart_packaging_info
    // ------------------------------------------------------------------

    /** Set the mart packaging info (explicit access token). */
    public ShopeeApiResponse<MartPackagingInfoResult> setMartPackagingInfo(
            SetMartPackagingInfoRequest request, long shopId, String accessToken) {
        return setMartPackagingInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the mart packaging info; shop resolved by shopId. */
    public ShopeeApiResponse<MartPackagingInfoResult> setMartPackagingInfo(
            SetMartPackagingInfoRequest request, long shopId) {
        return setMartPackagingInfo(request, client.registry().target(shopId));
    }

    /** Set the mart packaging info; shop resolved by alias. */
    public ShopeeApiResponse<MartPackagingInfoResult> setMartPackagingInfo(
            SetMartPackagingInfoRequest request, String shopAlias) {
        return setMartPackagingInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<MartPackagingInfoResult> setMartPackagingInfo(
            SetMartPackagingInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_MART_PACKAGING_INFO,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, MartPackagingInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.upload_serviceable_polygon (multipart)
    // ------------------------------------------------------------------

    /** Upload the serviceable polygon file (explicit access token, multipart). */
    public ShopeeApiResponse<UploadServiceablePolygonResult> uploadServiceablePolygon(
            UploadServiceablePolygonRequest request, long shopId, String accessToken) {
        return uploadServiceablePolygon(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload the serviceable polygon file; shop resolved by shopId. */
    public ShopeeApiResponse<UploadServiceablePolygonResult> uploadServiceablePolygon(
            UploadServiceablePolygonRequest request, long shopId) {
        return uploadServiceablePolygon(request, client.registry().target(shopId));
    }

    /** Upload the serviceable polygon file; shop resolved by alias. */
    public ShopeeApiResponse<UploadServiceablePolygonResult> uploadServiceablePolygon(
            UploadServiceablePolygonRequest request, String shopAlias) {
        return uploadServiceablePolygon(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UploadServiceablePolygonResult> uploadServiceablePolygon(
            UploadServiceablePolygonRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_SERVICEABLE_POLYGON).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, UploadServiceablePolygonResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.check_polygon_update_status
    // ------------------------------------------------------------------

    /** Check the polygon upload status (explicit access token). */
    public ShopeeApiResponse<CheckPolygonUpdateStatusResult> checkPolygonUpdateStatus(
            CheckPolygonUpdateStatusRequest request, long shopId, String accessToken) {
        return checkPolygonUpdateStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Check the polygon upload status; shop resolved by shopId. */
    public ShopeeApiResponse<CheckPolygonUpdateStatusResult> checkPolygonUpdateStatus(
            CheckPolygonUpdateStatusRequest request, long shopId) {
        return checkPolygonUpdateStatus(request, client.registry().target(shopId));
    }

    /** Check the polygon upload status; shop resolved by alias. */
    public ShopeeApiResponse<CheckPolygonUpdateStatusResult> checkPolygonUpdateStatus(
            CheckPolygonUpdateStatusRequest request, String shopAlias) {
        return checkPolygonUpdateStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CheckPolygonUpdateStatusResult> checkPolygonUpdateStatus(
            CheckPolygonUpdateStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CHECK_POLYGON_UPDATE_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CheckPolygonUpdateStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.logistics.update_self_collection_order_logistics
    // ------------------------------------------------------------------

    /**
     * Update the self-collection order logistics (explicit access token).
     */
    public ShopeeApiResponse<Void> updateSelfCollectionOrderLogistics(
            UpdateSelfCollectionOrderLogisticsRequest request, long shopId,
            String accessToken) {
        return updateSelfCollectionOrderLogistics(request,
                ShopTarget.of(shopId, accessToken));
    }

    /** Update the self-collection order logistics; shop resolved by shopId. */
    public ShopeeApiResponse<Void> updateSelfCollectionOrderLogistics(
            UpdateSelfCollectionOrderLogisticsRequest request, long shopId) {
        return updateSelfCollectionOrderLogistics(request,
                client.registry().target(shopId));
    }

    /** Update the self-collection order logistics; shop resolved by alias. */
    public ShopeeApiResponse<Void> updateSelfCollectionOrderLogistics(
            UpdateSelfCollectionOrderLogisticsRequest request, String shopAlias) {
        return updateSelfCollectionOrderLogistics(request,
                client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateSelfCollectionOrderLogistics(
            UpdateSelfCollectionOrderLogisticsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_UPDATE_SELF_COLLECTION_ORDER_LOGISTICS, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }
}