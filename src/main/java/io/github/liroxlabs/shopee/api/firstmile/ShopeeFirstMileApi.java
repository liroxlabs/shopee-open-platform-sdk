package io.github.liroxlabs.shopee.api.firstmile;

import io.github.liroxlabs.shopee.api.firstmile.model.request.BindCourierDeliveryFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.BindFirstMileTrackingNumberRequest;
import io.github.liroxlabs.shopee.api.firstmile.model.request.CancelCourierDeliveryFirstMileTrackingNumberRequest;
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
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetDetailResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetTrackingNumberListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetTransitWarehouseListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetUnbindOrderListResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.GetWaybillFilelinkResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.UnbindFirstMileTrackingNumberAllResult;
import io.github.liroxlabs.shopee.api.firstmile.model.response.UnbindFirstMileTrackingNumberResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.first_mile.*} (FirstMile) endpoints of the
 * Shopee Open Platform: first-mile (cross-border) logistics - generating,
 * binding and unbinding first-mile tracking numbers, courier delivery
 * bindings, channels, transit warehouses and waybills.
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
 * <p>{@link #getWaybill} is the exception: its successful answer is the
 * binary waybill file (not the JSON envelope), so it returns the raw bytes
 * (use {@link #getWaybillAsResponse} for the HTTP status / headers).
 *
 * <p>Implements the following 18 endpoints:
 * <ul>
 *   <li>{@code v2.first_mile.get_unbind_order_list}</li>
 *   <li>{@code v2.first_mile.get_detail}</li>
 *   <li>{@code v2.first_mile.generate_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.bind_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.unbind_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.get_tracking_number_list}</li>
 *   <li>{@code v2.first_mile.get_waybill}</li>
 *   <li>{@code v2.first_mile.get_channel_list}</li>
 *   <li>{@code v2.first_mile.get_courier_delivery_channel_list}</li>
 *   <li>{@code v2.first_mile.get_transit_warehouse_list}</li>
 *   <li>{@code v2.first_mile.generate_and_bind_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.bind_courier_delivery_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.unbind_first_mile_tracking_number_all}</li>
 *   <li>{@code v2.first_mile.get_courier_delivery_detail}</li>
 *   <li>{@code v2.first_mile.get_courier_delivery_waybill}</li>
 *   <li>{@code v2.first_mile.get_courier_delivery_tracking_number_list}</li>
 *   <li>{@code v2.first_mile.cancel_courier_delivery_first_mile_tracking_number}</li>
 *   <li>{@code v2.first_mile.get_waybill_filelink}</li>
 * </ul>
 */
public class ShopeeFirstMileApi {

    private static final String PATH_BIND_COURIER_DELIVERY =
            "/api/v2/first_mile/bind_courier_delivery_first_mile_tracking_number";
    private static final String PATH_BIND =
            "/api/v2/first_mile/bind_first_mile_tracking_number";
    private static final String PATH_CANCEL_COURIER_DELIVERY =
            "/api/v2/first_mile/cancel_courier_delivery_first_mile_tracking_number";
    private static final String PATH_GENERATE_AND_BIND =
            "/api/v2/first_mile/generate_and_bind_first_mile_tracking_number";
    private static final String PATH_GENERATE =
            "/api/v2/first_mile/generate_first_mile_tracking_number";
    private static final String PATH_GET_CHANNEL_LIST =
            "/api/v2/first_mile/get_channel_list";
    private static final String PATH_GET_COURIER_DELIVERY_CHANNEL_LIST =
            "/api/v2/first_mile/get_courier_delivery_channel_list";
    private static final String PATH_GET_COURIER_DELIVERY_DETAIL =
            "/api/v2/first_mile/get_courier_delivery_detail";
    private static final String PATH_GET_COURIER_DELIVERY_TN_LIST =
            "/api/v2/first_mile/get_courier_delivery_tracking_number_list";
    private static final String PATH_GET_COURIER_DELIVERY_WAYBILL =
            "/api/v2/first_mile/get_courier_delivery_waybill";
    private static final String PATH_GET_DETAIL = "/api/v2/first_mile/get_detail";
    private static final String PATH_GET_TN_LIST =
            "/api/v2/first_mile/get_tracking_number_list";
    private static final String PATH_GET_TRANSIT_WAREHOUSE_LIST =
            "/api/v2/first_mile/get_transit_warehouse_list";
    private static final String PATH_GET_UNBIND_ORDER_LIST =
            "/api/v2/first_mile/get_unbind_order_list";
    private static final String PATH_GET_WAYBILL = "/api/v2/first_mile/get_waybill";
    private static final String PATH_GET_WAYBILL_FILELINK =
            "/api/v2/first_mile/get_waybill_filelink";
    private static final String PATH_UNBIND =
            "/api/v2/first_mile/unbind_first_mile_tracking_number";
    private static final String PATH_UNBIND_ALL =
            "/api/v2/first_mile/unbind_first_mile_tracking_number_all";

    private final ShopeeClient client;

    public ShopeeFirstMileApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_unbind_order_list
    // ------------------------------------------------------------------

    /** Get the unbound orders (explicit access token). */
    public ShopeeApiResponse<GetUnbindOrderListResult> getUnbindOrderList(
            GetUnbindOrderListRequest request, long shopId, String accessToken) {
        return getUnbindOrderList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the unbound orders; shop resolved by shopId. */
    public ShopeeApiResponse<GetUnbindOrderListResult> getUnbindOrderList(
            GetUnbindOrderListRequest request, long shopId) {
        return getUnbindOrderList(request, client.registry().target(shopId));
    }

    /** Get the unbound orders; shop resolved by alias. */
    public ShopeeApiResponse<GetUnbindOrderListResult> getUnbindOrderList(
            GetUnbindOrderListRequest request, String shopAlias) {
        return getUnbindOrderList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetUnbindOrderListResult> getUnbindOrderList(
            GetUnbindOrderListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_UNBIND_ORDER_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetUnbindOrderListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_detail
    // ------------------------------------------------------------------

    /** Get the detail of a first-mile tracking number (explicit token). */
    public ShopeeApiResponse<GetDetailResult> getDetail(GetDetailRequest request,
                                                        long shopId, String accessToken) {
        return getDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the detail of a first-mile tracking number; shop by shopId. */
    public ShopeeApiResponse<GetDetailResult> getDetail(GetDetailRequest request,
                                                        long shopId) {
        return getDetail(request, client.registry().target(shopId));
    }

    /** Get the detail of a first-mile tracking number; shop by alias. */
    public ShopeeApiResponse<GetDetailResult> getDetail(GetDetailRequest request,
                                                        String shopAlias) {
        return getDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetDetailResult> getDetail(GetDetailRequest request,
                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.generate_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Generate first-mile tracking numbers (explicit access token). */
    public ShopeeApiResponse<GenerateFirstMileTrackingNumberResult> generateFirstMileTrackingNumber(
            GenerateFirstMileTrackingNumberRequest request, long shopId, String accessToken) {
        return generateFirstMileTrackingNumber(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate first-mile tracking numbers; shop resolved by shopId. */
    public ShopeeApiResponse<GenerateFirstMileTrackingNumberResult> generateFirstMileTrackingNumber(
            GenerateFirstMileTrackingNumberRequest request, long shopId) {
        return generateFirstMileTrackingNumber(
                request, client.registry().target(shopId));
    }

    /** Generate first-mile tracking numbers; shop resolved by alias. */
    public ShopeeApiResponse<GenerateFirstMileTrackingNumberResult> generateFirstMileTrackingNumber(
            GenerateFirstMileTrackingNumberRequest request, String shopAlias) {
        return generateFirstMileTrackingNumber(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GenerateFirstMileTrackingNumberResult> generateFirstMileTrackingNumber(
            GenerateFirstMileTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GENERATE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GenerateFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.bind_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Bind orders to a first-mile tracking number (explicit token). */
    public ShopeeApiResponse<BindFirstMileTrackingNumberResult> bindFirstMileTrackingNumber(
            BindFirstMileTrackingNumberRequest request, long shopId, String accessToken) {
        return bindFirstMileTrackingNumber(request, ShopTarget.of(shopId, accessToken));
    }

    /** Bind orders to a first-mile tracking number; shop by shopId. */
    public ShopeeApiResponse<BindFirstMileTrackingNumberResult> bindFirstMileTrackingNumber(
            BindFirstMileTrackingNumberRequest request, long shopId) {
        return bindFirstMileTrackingNumber(request, client.registry().target(shopId));
    }

    /** Bind orders to a first-mile tracking number; shop by alias. */
    public ShopeeApiResponse<BindFirstMileTrackingNumberResult> bindFirstMileTrackingNumber(
            BindFirstMileTrackingNumberRequest request, String shopAlias) {
        return bindFirstMileTrackingNumber(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BindFirstMileTrackingNumberResult> bindFirstMileTrackingNumber(
            BindFirstMileTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BIND,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BindFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.unbind_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Unbind orders from a first-mile tracking number (explicit token). */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberResult> unbindFirstMileTrackingNumber(
            UnbindFirstMileTrackingNumberRequest request, long shopId, String accessToken) {
        return unbindFirstMileTrackingNumber(request, ShopTarget.of(shopId, accessToken));
    }

    /** Unbind orders from a first-mile tracking number; shop by shopId. */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberResult> unbindFirstMileTrackingNumber(
            UnbindFirstMileTrackingNumberRequest request, long shopId) {
        return unbindFirstMileTrackingNumber(request, client.registry().target(shopId));
    }

    /** Unbind orders from a first-mile tracking number; shop by alias. */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberResult> unbindFirstMileTrackingNumber(
            UnbindFirstMileTrackingNumberRequest request, String shopAlias) {
        return unbindFirstMileTrackingNumber(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UnbindFirstMileTrackingNumberResult> unbindFirstMileTrackingNumber(
            UnbindFirstMileTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNBIND,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UnbindFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_tracking_number_list
    // ------------------------------------------------------------------

    /** Get the tracking numbers of a declare range (explicit token). */
    public ShopeeApiResponse<GetTrackingNumberListResult> getTrackingNumberList(
            GetTrackingNumberListRequest request, long shopId, String accessToken) {
        return getTrackingNumberList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the tracking numbers of a declare range; shop by shopId. */
    public ShopeeApiResponse<GetTrackingNumberListResult> getTrackingNumberList(
            GetTrackingNumberListRequest request, long shopId) {
        return getTrackingNumberList(request, client.registry().target(shopId));
    }

    /** Get the tracking numbers of a declare range; shop by alias. */
    public ShopeeApiResponse<GetTrackingNumberListResult> getTrackingNumberList(
            GetTrackingNumberListRequest request, String shopAlias) {
        return getTrackingNumberList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTrackingNumberListResult> getTrackingNumberList(
            GetTrackingNumberListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TN_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetTrackingNumberListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_waybill (binary download)
    // ------------------------------------------------------------------

    /**
     * Download the waybill file of the given first-mile tracking numbers
     * (up to 50).
     *
     * <p>The successful answer is the binary file itself (not the JSON
     * envelope), so this method returns the raw bytes. A non-2xx HTTP
     * status is still returned (the body may carry an error message) -
     * check {@link #getWaybillAsResponse} if you need the raw HTTP result.
     *
     * @return the waybill file bytes
     */
    public byte[] getWaybill(GetWaybillRequest request,
                             long shopId, String accessToken) {
        return getWaybillAsResponse(request, ShopTarget.of(shopId, accessToken))
                .getBodyBytes();
    }

    /** Download the waybill file; shop resolved from the ShopRegistry by shopId. */
    public byte[] getWaybill(GetWaybillRequest request, long shopId) {
        return getWaybillAsResponse(request, client.registry().target(shopId))
                .getBodyBytes();
    }

    /** Download the waybill file; shop resolved from the ShopRegistry by alias. */
    public byte[] getWaybill(GetWaybillRequest request, String shopAlias) {
        return getWaybillAsResponse(request, client.registry().target(shopAlias))
                .getBodyBytes();
    }

    /**
     * Same as {@link #getWaybill(GetWaybillRequest, long, String)} but
     * returns the raw {@link BinaryHttpResponse} (status + bytes + content
     * type), for callers that need the HTTP status or headers.
     */
    public BinaryHttpResponse getWaybillAsResponse(GetWaybillRequest request,
                                                   long shopId, String accessToken) {
        return getWaybillAsResponse(request, ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse getWaybillAsResponse(GetWaybillRequest request,
                                                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_WAYBILL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_channel_list
    // ------------------------------------------------------------------

    /** Get the first-mile channels of a region (explicit access token). */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(
            GetChannelListRequest request, long shopId, String accessToken) {
        return getChannelList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the first-mile channels of a region; shop resolved by shopId. */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(
            GetChannelListRequest request, long shopId) {
        return getChannelList(request, client.registry().target(shopId));
    }

    /** Get the first-mile channels of a region; shop resolved by alias. */
    public ShopeeApiResponse<GetChannelListResult> getChannelList(
            GetChannelListRequest request, String shopAlias) {
        return getChannelList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetChannelListResult> getChannelList(
            GetChannelListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CHANNEL_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetChannelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_courier_delivery_channel_list
    // ------------------------------------------------------------------

    /** Get the courier delivery channels (explicit access token). */
    public ShopeeApiResponse<GetCourierDeliveryChannelListResult> getCourierDeliveryChannelList(
            GetCourierDeliveryChannelListRequest request, long shopId, String accessToken) {
        return getCourierDeliveryChannelList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the courier delivery channels; shop resolved by shopId. */
    public ShopeeApiResponse<GetCourierDeliveryChannelListResult> getCourierDeliveryChannelList(
            GetCourierDeliveryChannelListRequest request, long shopId) {
        return getCourierDeliveryChannelList(request, client.registry().target(shopId));
    }

    /** Get the courier delivery channels; shop resolved by alias. */
    public ShopeeApiResponse<GetCourierDeliveryChannelListResult> getCourierDeliveryChannelList(
            GetCourierDeliveryChannelListRequest request, String shopAlias) {
        return getCourierDeliveryChannelList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCourierDeliveryChannelListResult> getCourierDeliveryChannelList(
            GetCourierDeliveryChannelListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_COURIER_DELIVERY_CHANNEL_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetCourierDeliveryChannelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_transit_warehouse_list
    // ------------------------------------------------------------------

    /** Get the transit warehouses (explicit access token). */
    public ShopeeApiResponse<GetTransitWarehouseListResult> getTransitWarehouseList(
            GetTransitWarehouseListRequest request, long shopId, String accessToken) {
        return getTransitWarehouseList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the transit warehouses; shop resolved by shopId. */
    public ShopeeApiResponse<GetTransitWarehouseListResult> getTransitWarehouseList(
            GetTransitWarehouseListRequest request, long shopId) {
        return getTransitWarehouseList(request, client.registry().target(shopId));
    }

    /** Get the transit warehouses; shop resolved by alias. */
    public ShopeeApiResponse<GetTransitWarehouseListResult> getTransitWarehouseList(
            GetTransitWarehouseListRequest request, String shopAlias) {
        return getTransitWarehouseList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTransitWarehouseListResult> getTransitWarehouseList(
            GetTransitWarehouseListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_TRANSIT_WAREHOUSE_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetTransitWarehouseListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.generate_and_bind_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Generate a courier delivery tracking number and bind orders (explicit token). */
    public ShopeeApiResponse<GenerateAndBindFirstMileTrackingNumberResult>
            generateAndBindFirstMileTrackingNumber(
                    GenerateAndBindFirstMileTrackingNumberRequest request,
                    long shopId, String accessToken) {
        return generateAndBindFirstMileTrackingNumber(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate and bind; shop resolved by shopId. */
    public ShopeeApiResponse<GenerateAndBindFirstMileTrackingNumberResult>
            generateAndBindFirstMileTrackingNumber(
                    GenerateAndBindFirstMileTrackingNumberRequest request, long shopId) {
        return generateAndBindFirstMileTrackingNumber(
                request, client.registry().target(shopId));
    }

    /** Generate and bind; shop resolved by alias. */
    public ShopeeApiResponse<GenerateAndBindFirstMileTrackingNumberResult>
            generateAndBindFirstMileTrackingNumber(
                    GenerateAndBindFirstMileTrackingNumberRequest request, String shopAlias) {
        return generateAndBindFirstMileTrackingNumber(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GenerateAndBindFirstMileTrackingNumberResult>
            generateAndBindFirstMileTrackingNumber(
                    GenerateAndBindFirstMileTrackingNumberRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GENERATE_AND_BIND,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GenerateAndBindFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.bind_courier_delivery_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Bind orders to a courier delivery binding id (explicit token). */
    public ShopeeApiResponse<BindCourierDeliveryFirstMileTrackingNumberResult>
            bindCourierDeliveryFirstMileTrackingNumber(
                    BindCourierDeliveryFirstMileTrackingNumberRequest request,
                    long shopId, String accessToken) {
        return bindCourierDeliveryFirstMileTrackingNumber(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Bind orders to a courier delivery binding id; shop by shopId. */
    public ShopeeApiResponse<BindCourierDeliveryFirstMileTrackingNumberResult>
            bindCourierDeliveryFirstMileTrackingNumber(
                    BindCourierDeliveryFirstMileTrackingNumberRequest request, long shopId) {
        return bindCourierDeliveryFirstMileTrackingNumber(
                request, client.registry().target(shopId));
    }

    /** Bind orders to a courier delivery binding id; shop by alias. */
    public ShopeeApiResponse<BindCourierDeliveryFirstMileTrackingNumberResult>
            bindCourierDeliveryFirstMileTrackingNumber(
                    BindCourierDeliveryFirstMileTrackingNumberRequest request,
                    String shopAlias) {
        return bindCourierDeliveryFirstMileTrackingNumber(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BindCourierDeliveryFirstMileTrackingNumberResult>
            bindCourierDeliveryFirstMileTrackingNumber(
                    BindCourierDeliveryFirstMileTrackingNumberRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BIND_COURIER_DELIVERY,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                BindCourierDeliveryFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.unbind_first_mile_tracking_number_all
    // ------------------------------------------------------------------

    /** Unbind orders from whatever they are bound to (explicit token). */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberAllResult>
            unbindFirstMileTrackingNumberAll(
                    UnbindFirstMileTrackingNumberAllRequest request,
                    long shopId, String accessToken) {
        return unbindFirstMileTrackingNumberAll(request, ShopTarget.of(shopId, accessToken));
    }

    /** Unbind orders from whatever they are bound to; shop by shopId. */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberAllResult>
            unbindFirstMileTrackingNumberAll(
                    UnbindFirstMileTrackingNumberAllRequest request, long shopId) {
        return unbindFirstMileTrackingNumberAll(request, client.registry().target(shopId));
    }

    /** Unbind orders from whatever they are bound to; shop by alias. */
    public ShopeeApiResponse<UnbindFirstMileTrackingNumberAllResult>
            unbindFirstMileTrackingNumberAll(
                    UnbindFirstMileTrackingNumberAllRequest request, String shopAlias) {
        return unbindFirstMileTrackingNumberAll(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UnbindFirstMileTrackingNumberAllResult>
            unbindFirstMileTrackingNumberAll(
                    UnbindFirstMileTrackingNumberAllRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNBIND_ALL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UnbindFirstMileTrackingNumberAllResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_courier_delivery_detail
    // ------------------------------------------------------------------

    /** Get the detail of a courier delivery binding id (explicit token). */
    public ShopeeApiResponse<GetCourierDeliveryDetailResult> getCourierDeliveryDetail(
            GetCourierDeliveryDetailRequest request, long shopId, String accessToken) {
        return getCourierDeliveryDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the detail of a courier delivery binding id; shop by shopId. */
    public ShopeeApiResponse<GetCourierDeliveryDetailResult> getCourierDeliveryDetail(
            GetCourierDeliveryDetailRequest request, long shopId) {
        return getCourierDeliveryDetail(request, client.registry().target(shopId));
    }

    /** Get the detail of a courier delivery binding id; shop by alias. */
    public ShopeeApiResponse<GetCourierDeliveryDetailResult> getCourierDeliveryDetail(
            GetCourierDeliveryDetailRequest request, String shopAlias) {
        return getCourierDeliveryDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCourierDeliveryDetailResult> getCourierDeliveryDetail(
            GetCourierDeliveryDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_COURIER_DELIVERY_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCourierDeliveryDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_courier_delivery_waybill
    // ------------------------------------------------------------------

    /** Get the waybills of the given binding ids (explicit token). */
    public ShopeeApiResponse<GetCourierDeliveryWaybillResult> getCourierDeliveryWaybill(
            GetCourierDeliveryWaybillRequest request, long shopId, String accessToken) {
        return getCourierDeliveryWaybill(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the waybills of the given binding ids; shop by shopId. */
    public ShopeeApiResponse<GetCourierDeliveryWaybillResult> getCourierDeliveryWaybill(
            GetCourierDeliveryWaybillRequest request, long shopId) {
        return getCourierDeliveryWaybill(request, client.registry().target(shopId));
    }

    /** Get the waybills of the given binding ids; shop by alias. */
    public ShopeeApiResponse<GetCourierDeliveryWaybillResult> getCourierDeliveryWaybill(
            GetCourierDeliveryWaybillRequest request, String shopAlias) {
        return getCourierDeliveryWaybill(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCourierDeliveryWaybillResult> getCourierDeliveryWaybill(
            GetCourierDeliveryWaybillRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_COURIER_DELIVERY_WAYBILL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetCourierDeliveryWaybillResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_courier_delivery_tracking_number_list
    // ------------------------------------------------------------------

    /** Get the courier delivery tracking numbers of a range (explicit token). */
    public ShopeeApiResponse<GetCourierDeliveryTrackingNumberListResult>
            getCourierDeliveryTrackingNumberList(
                    GetCourierDeliveryTrackingNumberListRequest request,
                    long shopId, String accessToken) {
        return getCourierDeliveryTrackingNumberList(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the courier delivery tracking numbers; shop by shopId. */
    public ShopeeApiResponse<GetCourierDeliveryTrackingNumberListResult>
            getCourierDeliveryTrackingNumberList(
                    GetCourierDeliveryTrackingNumberListRequest request, long shopId) {
        return getCourierDeliveryTrackingNumberList(request, client.registry().target(shopId));
    }

    /** Get the courier delivery tracking numbers; shop by alias. */
    public ShopeeApiResponse<GetCourierDeliveryTrackingNumberListResult>
            getCourierDeliveryTrackingNumberList(
                    GetCourierDeliveryTrackingNumberListRequest request, String shopAlias) {
        return getCourierDeliveryTrackingNumberList(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCourierDeliveryTrackingNumberListResult>
            getCourierDeliveryTrackingNumberList(
                    GetCourierDeliveryTrackingNumberListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_COURIER_DELIVERY_TN_LIST,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetCourierDeliveryTrackingNumberListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.cancel_courier_delivery_first_mile_tracking_number
    // ------------------------------------------------------------------

    /** Cancel a courier delivery binding id (explicit access token). */
    public ShopeeApiResponse<CancelCourierDeliveryFirstMileTrackingNumberResult>
            cancelCourierDeliveryFirstMileTrackingNumber(
                    CancelCourierDeliveryFirstMileTrackingNumberRequest request,
                    long shopId, String accessToken) {
        return cancelCourierDeliveryFirstMileTrackingNumber(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Cancel a courier delivery binding id; shop resolved by shopId. */
    public ShopeeApiResponse<CancelCourierDeliveryFirstMileTrackingNumberResult>
            cancelCourierDeliveryFirstMileTrackingNumber(
                    CancelCourierDeliveryFirstMileTrackingNumberRequest request, long shopId) {
        return cancelCourierDeliveryFirstMileTrackingNumber(
                request, client.registry().target(shopId));
    }

    /** Cancel a courier delivery binding id; shop resolved by alias. */
    public ShopeeApiResponse<CancelCourierDeliveryFirstMileTrackingNumberResult>
            cancelCourierDeliveryFirstMileTrackingNumber(
                    CancelCourierDeliveryFirstMileTrackingNumberRequest request,
                    String shopAlias) {
        return cancelCourierDeliveryFirstMileTrackingNumber(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CancelCourierDeliveryFirstMileTrackingNumberResult>
            cancelCourierDeliveryFirstMileTrackingNumber(
                    CancelCourierDeliveryFirstMileTrackingNumberRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CANCEL_COURIER_DELIVERY,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                CancelCourierDeliveryFirstMileTrackingNumberResult.class);
    }

    // ------------------------------------------------------------------
    // v2.first_mile.get_waybill_filelink (flat payload)
    // ------------------------------------------------------------------

    /** Get the waybill file download link (explicit access token). */
    public ShopeeApiResponse<GetWaybillFilelinkResult> getWaybillFilelink(
            GetWaybillFilelinkRequest request, long shopId, String accessToken) {
        return getWaybillFilelink(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the waybill file download link; shop resolved by shopId. */
    public ShopeeApiResponse<GetWaybillFilelinkResult> getWaybillFilelink(
            GetWaybillFilelinkRequest request, long shopId) {
        return getWaybillFilelink(request, client.registry().target(shopId));
    }

    /** Get the waybill file download link; shop resolved by alias. */
    public ShopeeApiResponse<GetWaybillFilelinkResult> getWaybillFilelink(
            GetWaybillFilelinkRequest request, String shopAlias) {
        return getWaybillFilelink(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetWaybillFilelinkResult> getWaybillFilelink(
            GetWaybillFilelinkRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_WAYBILL_FILELINK).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .payload(request.toPayload())
                .dataField("*")
                .build();
        return client.execute(target, apiRequest, GetWaybillFilelinkResult.class);
    }
}