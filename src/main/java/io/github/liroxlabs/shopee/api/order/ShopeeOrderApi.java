package io.github.liroxlabs.shopee.api.order;

import io.github.liroxlabs.shopee.api.order.enums.CancelOrderReason;
import io.github.liroxlabs.shopee.api.order.model.request.CancelOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.response.CancelOrderResult;
import io.github.liroxlabs.shopee.api.order.model.request.DownloadFbsInvoicesRequest;
import io.github.liroxlabs.shopee.api.order.model.response.DownloadFbsInvoicesResult;
import io.github.liroxlabs.shopee.api.order.model.request.DownloadInvoiceDocRequest;
import io.github.liroxlabs.shopee.api.order.model.request.FbsBatchDownload;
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
import io.github.liroxlabs.shopee.api.order.model.request.GetOrderListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetOrderListResult;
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
import io.github.liroxlabs.shopee.api.order.model.request.SearchPackageListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.SearchPackageListResult;
import io.github.liroxlabs.shopee.api.order.model.request.SetNoteRequest;
import io.github.liroxlabs.shopee.api.order.model.request.SplitOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.response.SplitOrderResult;
import io.github.liroxlabs.shopee.api.order.model.request.UnsplitOrderRequest;
import io.github.liroxlabs.shopee.api.order.model.request.UploadInvoiceDocRequest;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Strongly-typed facade for the Shopee Order module ({@code v2.order.*}).
 *
 * <p>Every order endpoint maps 1:1 to one method of this class
 * (method name = endpoint name in camelCase). Three calling styles per
 * method:
 * <ul>
 *   <li>{@code (request, shopId, accessToken)} - explicit token, works
 *       without a ShopRegistry</li>
 *   <li>{@code (request, shopId)} - shop + token resolved from the ShopRegistry</li>
 *   <li>{@code (request, shopAlias)} - shop resolved from the ShopRegistry by name</li>
 * </ul>
 *
 * <p>Implemented endpoints (all 22 of the module):
 * <ul>
 *   <li>{@code v2.order.get_order_list} - {@link #getOrderList}</li>
 *   <li>{@code v2.order.get_order_detail} - {@link #getOrderDetail}</li>
 *   <li>{@code v2.order.get_shipment_list} - {@link #getShipmentList}</li>
 *   <li>{@code v2.order.search_package_list} - {@link #searchPackageList}</li>
 *   <li>{@code v2.order.get_package_detail} - {@link #getPackageDetail}</li>
 *   <li>{@code v2.order.split_order} - {@link #splitOrder}</li>
 *   <li>{@code v2.order.unsplit_order} - {@link #unsplitOrder}</li>
 *   <li>{@code v2.order.cancel_order} - {@link #cancelOrder}</li>
 *   <li>{@code v2.order.handle_buyer_cancellation} - {@link #handleBuyerCancellation}</li>
 *   <li>{@code v2.order.set_note} - {@link #setNote}</li>
 *   <li>{@code v2.order.get_pending_buyer_invoice_order_list} -
 *       {@link #getPendingBuyerInvoiceOrderList}</li>
 *   <li>{@code v2.order.get_buyer_invoice_info} - {@link #getBuyerInvoiceInfo}</li>
 *   <li>{@code v2.order.upload_invoice_doc} - {@link #uploadInvoiceDoc} (multipart file upload)</li>
 *   <li>{@code v2.order.download_invoice_doc} - {@link #downloadInvoiceDoc} (binary download)</li>
 *   <li>{@code v2.order.handle_prescription_check} - {@link #handlePrescriptionCheck}</li>
 *   <li>{@code v2.order.get_warehouse_filter_config} - {@link #getWarehouseFilterConfig}</li>
 *   <li>{@code v2.order.get_booking_list} - {@link #getBookingList}</li>
 *   <li>{@code v2.order.get_booking_detail} - {@link #getBookingDetail}</li>
 *   <li>{@code v2.order.generate_fbs_invoices} - {@link #generateFbsInvoices}</li>
 *   <li>{@code v2.order.get_fbs_invoices_result} - {@link #getFbsInvoicesResult}</li>
 *   <li>{@code v2.order.download_fbs_invoices} - {@link #downloadFbsInvoices}</li>
 *   <li>{@code v2.order.get_estimate_cancel_value} - {@link #getEstimateCancelValue}</li>
 * </ul>
 * @author lizhibao
 *
 * <p>Implements the following 22 endpoints:
 * <ul>
 *   <li>{@code v2.order.get_order_list}</li>
 *   <li>{@code v2.order.get_order_detail}</li>
 *   <li>{@code v2.order.get_shipment_list}</li>
 *   <li>{@code v2.order.search_package_list}</li>
 *   <li>{@code v2.order.get_package_detail}</li>
 *   <li>{@code v2.order.split_order}</li>
 *   <li>{@code v2.order.unsplit_order}</li>
 *   <li>{@code v2.order.cancel_order}</li>
 *   <li>{@code v2.order.handle_buyer_cancellation}</li>
 *   <li>{@code v2.order.set_note}</li>
 *   <li>{@code v2.order.get_pending_buyer_invoice_order_list}</li>
 *   <li>{@code v2.order.get_buyer_invoice_info}</li>
 *   <li>{@code v2.order.upload_invoice_doc}</li>
 *   <li>{@code v2.order.download_invoice_doc}</li>
 *   <li>{@code v2.order.handle_prescription_check}</li>
 *   <li>{@code v2.order.get_warehouse_filter_config}</li>
 *   <li>{@code v2.order.get_booking_list}</li>
 *   <li>{@code v2.order.get_booking_detail}</li>
 *   <li>{@code v2.order.generate_fbs_invoices}</li>
 *   <li>{@code v2.order.get_fbs_invoices_result}</li>
 *   <li>{@code v2.order.download_fbs_invoices}</li>
 *   <li>{@code v2.order.get_estimate_cancel_value}</li>
 * </ul>
 */
public class ShopeeOrderApi {

    private static final String PATH_GET_ORDER_LIST = "/api/v2/order/get_order_list";
    private static final String PATH_GET_ORDER_DETAIL = "/api/v2/order/get_order_detail";
    private static final String PATH_GET_SHIPMENT_LIST = "/api/v2/order/get_shipment_list";
    private static final String PATH_SEARCH_PACKAGE_LIST = "/api/v2/order/search_package_list";
    private static final String PATH_GET_PACKAGE_DETAIL = "/api/v2/order/get_package_detail";
    private static final String PATH_SPLIT_ORDER = "/api/v2/order/split_order";
    private static final String PATH_UNSPLIT_ORDER = "/api/v2/order/unsplit_order";
    private static final String PATH_CANCEL_ORDER = "/api/v2/order/cancel_order";
    private static final String PATH_HANDLE_BUYER_CANCELLATION = "/api/v2/order/handle_buyer_cancellation";
    private static final String PATH_SET_NOTE = "/api/v2/order/set_note";
    private static final String PATH_GET_PENDING_BUYER_INVOICE_ORDER_LIST =
            "/api/v2/order/get_pending_buyer_invoice_order_list";
    private static final String PATH_GET_BUYER_INVOICE_INFO = "/api/v2/order/get_buyer_invoice_info";
    private static final String PATH_UPLOAD_INVOICE_DOC = "/api/v2/order/upload_invoice_doc";
    private static final String PATH_DOWNLOAD_INVOICE_DOC = "/api/v2/order/download_invoice_doc";
    private static final String PATH_HANDLE_PRESCRIPTION_CHECK = "/api/v2/order/handle_prescription_check";
    private static final String PATH_GET_WAREHOUSE_FILTER_CONFIG =
            "/api/v2/order/get_warehouse_filter_config";
    private static final String PATH_GET_BOOKING_LIST = "/api/v2/order/get_booking_list";
    private static final String PATH_GET_BOOKING_DETAIL = "/api/v2/order/get_booking_detail";
    private static final String PATH_GENERATE_FBS_INVOICES = "/api/v2/order/generate_fbs_invoices";
    private static final String PATH_GET_FBS_INVOICES_RESULT = "/api/v2/order/get_fbs_invoices_result";
    private static final String PATH_DOWNLOAD_FBS_INVOICES = "/api/v2/order/download_fbs_invoices";
    private static final String PATH_GET_ESTIMATE_CANCEL_VALUE = "/api/v2/order/get_estimate_cancel_value";

    private final ShopeeClient client;

    public ShopeeOrderApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.order.get_order_list - search orders
    // ------------------------------------------------------------------

    /**
     * Search orders (explicit access token; client default host).
     *
     * @param request   business parameters (validates the 15-day window on build)
     * @param shopId    shop id
     * @param accessToken valid access token of this shop
     */
    public ShopeeApiResponse<GetOrderListResult> getOrderList(GetOrderListRequest request,
                                                              long shopId, String accessToken) {
        return getOrderList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search orders; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetOrderListResult> getOrderList(GetOrderListRequest request,
                                                              long shopId) {
        return getOrderList(request, client.registry().target(shopId));
    }

    /** Search orders; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetOrderListResult> getOrderList(GetOrderListRequest request,
                                                              String shopAlias) {
        return getOrderList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOrderListResult> getOrderList(GetOrderListRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ORDER_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetOrderListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_order_detail - full order content
    // ------------------------------------------------------------------

    /** Get order detail (explicit access token; client default host). */
    public ShopeeApiResponse<GetOrderDetailResult> getOrderDetail(GetOrderDetailRequest request,
                                                                  long shopId, String accessToken) {
        return getOrderDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get order detail; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetOrderDetailResult> getOrderDetail(GetOrderDetailRequest request,
                                                                  long shopId) {
        return getOrderDetail(request, client.registry().target(shopId));
    }

    /** Get order detail; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetOrderDetailResult> getOrderDetail(GetOrderDetailRequest request,
                                                                  String shopAlias) {
        return getOrderDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOrderDetailResult> getOrderDetail(GetOrderDetailRequest request,
                                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ORDER_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetOrderDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_shipment_list - orders to ship
    // ------------------------------------------------------------------

    /** Get the shipment list (orders with status READY_TO_SHIP or RETRY_SHIP). */
    public ShopeeApiResponse<GetShipmentListResult> getShipmentList(GetShipmentListRequest request,
                                                                    long shopId, String accessToken) {
        return getShipmentList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the shipment list; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetShipmentListResult> getShipmentList(GetShipmentListRequest request,
                                                                    long shopId) {
        return getShipmentList(request, client.registry().target(shopId));
    }

    /** Get the shipment list; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetShipmentListResult> getShipmentList(GetShipmentListRequest request,
                                                                    String shopAlias) {
        return getShipmentList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShipmentListResult> getShipmentList(GetShipmentListRequest request,
                                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHIPMENT_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShipmentListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.search_package_list - unshipped packages with filters
    // ------------------------------------------------------------------

    /** Search unshipped packages with filters and sorting. */
    public ShopeeApiResponse<SearchPackageListResult> searchPackageList(SearchPackageListRequest request,
                                                                        long shopId, String accessToken) {
        return searchPackageList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search unshipped packages; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<SearchPackageListResult> searchPackageList(SearchPackageListRequest request,
                                                                        long shopId) {
        return searchPackageList(request, client.registry().target(shopId));
    }

    /** Search unshipped packages; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<SearchPackageListResult> searchPackageList(SearchPackageListRequest request,
                                                                        String shopAlias) {
        return searchPackageList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SearchPackageListResult> searchPackageList(SearchPackageListRequest request,
                                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEARCH_PACKAGE_LIST, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SearchPackageListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_package_detail - full package content
    // ------------------------------------------------------------------

    /** Get package detail. */
    public ShopeeApiResponse<GetPackageDetailResult> getPackageDetail(GetPackageDetailRequest request,
                                                                      long shopId, String accessToken) {
        return getPackageDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get package detail; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetPackageDetailResult> getPackageDetail(GetPackageDetailRequest request,
                                                                      long shopId) {
        return getPackageDetail(request, client.registry().target(shopId));
    }

    /** Get package detail; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetPackageDetailResult> getPackageDetail(GetPackageDetailRequest request,
                                                                      String shopAlias) {
        return getPackageDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPackageDetailResult> getPackageDetail(GetPackageDetailRequest request,
                                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PACKAGE_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPackageDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.split_order - split an order into packages
    // ------------------------------------------------------------------

    /** Split an order into multiple packages (must cover all order items). */
    public ShopeeApiResponse<SplitOrderResult> splitOrder(SplitOrderRequest request,
                                                          long shopId, String accessToken) {
        return splitOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Split an order; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<SplitOrderResult> splitOrder(SplitOrderRequest request, long shopId) {
        return splitOrder(request, client.registry().target(shopId));
    }

    /** Split an order; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<SplitOrderResult> splitOrder(SplitOrderRequest request, String shopAlias) {
        return splitOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SplitOrderResult> splitOrder(SplitOrderRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SPLIT_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SplitOrderResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.unsplit_order - undo a split (READY_TO_SHIP only)
    // ------------------------------------------------------------------

    /** Undo a previous split: the order ends up with a single package. */
    public ShopeeApiResponse<Void> unsplitOrder(UnsplitOrderRequest request,
                                                long shopId, String accessToken) {
        return unsplitOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Undo a split; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> unsplitOrder(UnsplitOrderRequest request, long shopId) {
        return unsplitOrder(request, client.registry().target(shopId));
    }

    /** Undo a split; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> unsplitOrder(UnsplitOrderRequest request, String shopAlias) {
        return unsplitOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> unsplitOrder(UnsplitOrderRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNSPLIT_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.order.cancel_order - cancel before shipment
    // ------------------------------------------------------------------

    /**
     * Cancel an order (only before it has been shipped).
     *
     * @param request business parameters; {@code item_list} is required when
     *                {@link CancelOrderReason#OUT_OF_STOCK}
     */
    public ShopeeApiResponse<CancelOrderResult> cancelOrder(CancelOrderRequest request,
                                                            long shopId, String accessToken) {
        return cancelOrder(request, ShopTarget.of(shopId, accessToken));
    }

    /** Cancel an order; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<CancelOrderResult> cancelOrder(CancelOrderRequest request, long shopId) {
        return cancelOrder(request, client.registry().target(shopId));
    }

    /** Cancel an order; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<CancelOrderResult> cancelOrder(CancelOrderRequest request, String shopAlias) {
        return cancelOrder(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CancelOrderResult> cancelOrder(CancelOrderRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CANCEL_ORDER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CancelOrderResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.handle_buyer_cancellation - accept / reject a buyer request
    // ------------------------------------------------------------------

    /** Accept or reject a buyer's cancellation application. */
    public ShopeeApiResponse<HandleBuyerCancellationResult> handleBuyerCancellation(
            HandleBuyerCancellationRequest request, long shopId, String accessToken) {
        return handleBuyerCancellation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Handle a buyer cancellation; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<HandleBuyerCancellationResult> handleBuyerCancellation(
            HandleBuyerCancellationRequest request, long shopId) {
        return handleBuyerCancellation(request, client.registry().target(shopId));
    }

    /** Handle a buyer cancellation; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<HandleBuyerCancellationResult> handleBuyerCancellation(
            HandleBuyerCancellationRequest request, String shopAlias) {
        return handleBuyerCancellation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<HandleBuyerCancellationResult> handleBuyerCancellation(
            HandleBuyerCancellationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_HANDLE_BUYER_CANCELLATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, HandleBuyerCancellationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.set_note - set the seller note
    // ------------------------------------------------------------------

    /** Set the seller's note for an order (an empty string clears it). */
    public ShopeeApiResponse<Void> setNote(SetNoteRequest request, long shopId, String accessToken) {
        return setNote(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set a note; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> setNote(SetNoteRequest request, long shopId) {
        return setNote(request, client.registry().target(shopId));
    }

    /** Set a note; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> setNote(SetNoteRequest request, String shopAlias) {
        return setNote(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> setNote(SetNoteRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_NOTE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_pending_buyer_invoice_order_list (PH/BR)
    // ------------------------------------------------------------------

    /** Get the orders pending invoice upload (PH and BR local sellers only). */
    public ShopeeApiResponse<GetPendingBuyerInvoiceOrderListResult> getPendingBuyerInvoiceOrderList(
            GetPendingBuyerInvoiceOrderListRequest request, long shopId, String accessToken) {
        return getPendingBuyerInvoiceOrderList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get pending invoice orders; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetPendingBuyerInvoiceOrderListResult> getPendingBuyerInvoiceOrderList(
            GetPendingBuyerInvoiceOrderListRequest request, long shopId) {
        return getPendingBuyerInvoiceOrderList(request, client.registry().target(shopId));
    }

    /** Get pending invoice orders; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetPendingBuyerInvoiceOrderListResult> getPendingBuyerInvoiceOrderList(
            GetPendingBuyerInvoiceOrderListRequest request, String shopAlias) {
        return getPendingBuyerInvoiceOrderList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPendingBuyerInvoiceOrderListResult> getPendingBuyerInvoiceOrderList(
            GetPendingBuyerInvoiceOrderListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PENDING_BUYER_INVOICE_ORDER_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPendingBuyerInvoiceOrderListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_buyer_invoice_info (VN/TH/PH)
    // ------------------------------------------------------------------

    /**
     * Get the buyer-submitted invoice info (VN, TH and PH local sellers only).
     * The payload arrives at the top level of the envelope
     * ({@code invoice_info_list}); the response data is mapped accordingly.
     */
    public ShopeeApiResponse<GetBuyerInvoiceInfoResult> getBuyerInvoiceInfo(
            GetBuyerInvoiceInfoRequest request, long shopId, String accessToken) {
        return getBuyerInvoiceInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get buyer invoice info; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBuyerInvoiceInfoResult> getBuyerInvoiceInfo(
            GetBuyerInvoiceInfoRequest request, long shopId) {
        return getBuyerInvoiceInfo(request, client.registry().target(shopId));
    }

    /** Get buyer invoice info; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBuyerInvoiceInfoResult> getBuyerInvoiceInfo(
            GetBuyerInvoiceInfoRequest request, String shopAlias) {
        return getBuyerInvoiceInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBuyerInvoiceInfoResult> getBuyerInvoiceInfo(
            GetBuyerInvoiceInfoRequest request, ShopTarget target) {
        // payload sits in the top-level envelope field "invoice_info_list"
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_BUYER_INVOICE_INFO)
                .apiType(ApiType.SHOP)
                .method(HttpMethod.POST)
                .scopeId(target.getScopeId())
                .payload(request.toPayload())
                .dataField("invoice_info_list")
                .build();
        return client.execute(target, apiRequest, GetBuyerInvoiceInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.upload_invoice_doc (PH/BR, multipart file upload)
    // ------------------------------------------------------------------

    /**
     * Upload the invoice document of an order (PH and BR local sellers only).
     * Sent as {@code multipart/form-data} with text fields {@code order_sn} +
     * {@code file_type} and the binary {@code file} part (max 1 MB).
     * The successful answer has no payload: check {@code isSuccess()}.
     */
    public ShopeeApiResponse<Void> uploadInvoiceDoc(UploadInvoiceDocRequest request,
                                                    long shopId, String accessToken) {
        return uploadInvoiceDoc(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload an invoice document; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> uploadInvoiceDoc(UploadInvoiceDocRequest request, long shopId) {
        return uploadInvoiceDoc(request, client.registry().target(shopId));
    }

    /** Upload an invoice document; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> uploadInvoiceDoc(UploadInvoiceDocRequest request, String shopAlias) {
        return uploadInvoiceDoc(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> uploadInvoiceDoc(UploadInvoiceDocRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_INVOICE_DOC)
                .apiType(ApiType.SHOP)
                .method(HttpMethod.POST)
                .scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.order.download_invoice_doc (PH/BR, binary download)
    // ------------------------------------------------------------------

    /**
     * Download the invoice document uploaded for an order (PH and BR local
     * sellers only).
     *
     * <p>The successful answer is the binary file itself (not the JSON
     * envelope), so this method returns the raw bytes. A non-2xx HTTP status
     * is still returned (the body may carry an error message) - check
     * {@link #downloadInvoiceDocAsResponse} if you need the raw HTTP result.
     *
     * @return the invoice document bytes
     */
    public byte[] downloadInvoiceDoc(DownloadInvoiceDocRequest request,
                                     long shopId, String accessToken) {
        return downloadInvoiceDocAsResponse(request, ShopTarget.of(shopId, accessToken))
                .getBodyBytes();
    }

    /** Download an invoice document; shop resolved from the ShopRegistry by shopId. */
    public byte[] downloadInvoiceDoc(DownloadInvoiceDocRequest request, long shopId) {
        return downloadInvoiceDocAsResponse(request, client.registry().target(shopId))
                .getBodyBytes();
    }

    /** Download an invoice document; shop resolved from the ShopRegistry by alias. */
    public byte[] downloadInvoiceDoc(DownloadInvoiceDocRequest request, String shopAlias) {
        return downloadInvoiceDocAsResponse(request, client.registry().target(shopAlias))
                .getBodyBytes();
    }

    /**
     * Same as {@link #downloadInvoiceDoc(DownloadInvoiceDocRequest, long, String)}
     * but returns the raw {@link BinaryHttpResponse} (status + bytes +
     * content type), for callers that need the HTTP status or headers.
     */
    public BinaryHttpResponse downloadInvoiceDocAsResponse(DownloadInvoiceDocRequest request,
                                                           long shopId, String accessToken) {
        return downloadInvoiceDocAsResponse(request, ShopTarget.of(shopId, accessToken));
    }

    private BinaryHttpResponse downloadInvoiceDocAsResponse(DownloadInvoiceDocRequest request,
                                                            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_DOWNLOAD_INVOICE_DOC, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.download(target, apiRequest);
    }

    // ------------------------------------------------------------------
    // v2.order.handle_prescription_check (PH/TH/ID)
    // ------------------------------------------------------------------

    /** Approve or reject a prescription (PH/TH/ID prescription orders). */
    public ShopeeApiResponse<HandlePrescriptionCheckResult> handlePrescriptionCheck(
            HandlePrescriptionCheckRequest request, long shopId, String accessToken) {
        return handlePrescriptionCheck(request, ShopTarget.of(shopId, accessToken));
    }

    /** Handle a prescription check; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<HandlePrescriptionCheckResult> handlePrescriptionCheck(
            HandlePrescriptionCheckRequest request, long shopId) {
        return handlePrescriptionCheck(request, client.registry().target(shopId));
    }

    /** Handle a prescription check; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<HandlePrescriptionCheckResult> handlePrescriptionCheck(
            HandlePrescriptionCheckRequest request, String shopAlias) {
        return handlePrescriptionCheck(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<HandlePrescriptionCheckResult> handlePrescriptionCheck(
            HandlePrescriptionCheckRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_HANDLE_PRESCRIPTION_CHECK,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, HandlePrescriptionCheckResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_warehouse_filter_config (multi-warehouse, no parameters)
    // ------------------------------------------------------------------

    /**
     * Get the warehouse filters of the shop: all warehouses with packages
     * that have not been SHIPPED (multi-warehouse shops). No business
     * parameters.
     */
    public ShopeeApiResponse<GetWarehouseFilterConfigResult> getWarehouseFilterConfig(
            long shopId, String accessToken) {
        return getWarehouseFilterConfig(ShopTarget.of(shopId, accessToken));
    }

    /** Get warehouse filters; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetWarehouseFilterConfigResult> getWarehouseFilterConfig(long shopId) {
        return getWarehouseFilterConfig(client.registry().target(shopId));
    }

    /** Get warehouse filters; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetWarehouseFilterConfigResult> getWarehouseFilterConfig(
            String shopAlias) {
        return getWarehouseFilterConfig(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetWarehouseFilterConfigResult> getWarehouseFilterConfig(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_WAREHOUSE_FILTER_CONFIG,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetWarehouseFilterConfigResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_booking_list - search bookings
    // ------------------------------------------------------------------

    /** Search bookings, optionally filtered by status (15-day window). */
    public ShopeeApiResponse<GetBookingListResult> getBookingList(GetBookingListRequest request,
                                                                  long shopId, String accessToken) {
        return getBookingList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search bookings; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBookingListResult> getBookingList(GetBookingListRequest request,
                                                                  long shopId) {
        return getBookingList(request, client.registry().target(shopId));
    }

    /** Search bookings; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBookingListResult> getBookingList(GetBookingListRequest request,
                                                                  String shopAlias) {
        return getBookingList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingListResult> getBookingList(GetBookingListRequest request,
                                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BOOKING_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBookingListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_booking_detail - full booking content
    // ------------------------------------------------------------------

    /** Get booking detail. */
    public ShopeeApiResponse<GetBookingDetailResult> getBookingDetail(GetBookingDetailRequest request,
                                                                      long shopId, String accessToken) {
        return getBookingDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get booking detail; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBookingDetailResult> getBookingDetail(GetBookingDetailRequest request,
                                                                      long shopId) {
        return getBookingDetail(request, client.registry().target(shopId));
    }

    /** Get booking detail; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBookingDetailResult> getBookingDetail(GetBookingDetailRequest request,
                                                                      String shopAlias) {
        return getBookingDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBookingDetailResult> getBookingDetail(GetBookingDetailRequest request,
                                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BOOKING_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBookingDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.generate_fbs_invoices (BR, step 1 of the FBS document flow)
    // ------------------------------------------------------------------

    /**
     * Create a task to download a specific FBS tax document (BR,
     * Fulfilled by Shopee). Workflow: generate -&gt;
     * {@link #getFbsInvoicesResult} (poll until READY) -&gt;
     * {@link #downloadFbsInvoices}. The payload arrives at the top level of
     * the envelope ({@code result_list}).
     *
     * @param request business parameters ({@code batch_download})
     */
    public ShopeeApiResponse<GenerateFbsInvoicesResult> generateFbsInvoices(
            GenerateFbsInvoicesRequest request, long shopId, String accessToken) {
        return generateFbsInvoices(request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate FBS invoices; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GenerateFbsInvoicesResult> generateFbsInvoices(
            GenerateFbsInvoicesRequest request, long shopId) {
        return generateFbsInvoices(request, client.registry().target(shopId));
    }

    /** Generate FBS invoices; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GenerateFbsInvoicesResult> generateFbsInvoices(
            GenerateFbsInvoicesRequest request, String shopAlias) {
        return generateFbsInvoices(request, client.registry().target(shopAlias));
    }

    /** Convenience overload: build the {@code batch_download} object inline. */
    public ShopeeApiResponse<GenerateFbsInvoicesResult> generateFbsInvoices(
            FbsBatchDownload batchDownload, long shopId, String accessToken) {
        return generateFbsInvoices(GenerateFbsInvoicesRequest.builder()
                .batchDownload(batchDownload).build(), shopId, accessToken);
    }

    private ShopeeApiResponse<GenerateFbsInvoicesResult> generateFbsInvoices(
            GenerateFbsInvoicesRequest request, ShopTarget target) {
        // payload sits in the top-level envelope field "result_list"
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GENERATE_FBS_INVOICES)
                .apiType(ApiType.SHOP)
                .method(HttpMethod.POST)
                .scopeId(target.getScopeId())
                .payload(request.toPayload())
                .dataField("result_list")
                .build();
        return client.execute(target, apiRequest, GenerateFbsInvoicesResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_fbs_invoices_result (BR, step 2 of the FBS document flow)
    // ------------------------------------------------------------------

    /**
     * Consult the status of previously requested FBS tax document batch
     * downloads. The payload arrives at the top level of the envelope
     * ({@code result_list}).
     */
    public ShopeeApiResponse<GetFbsInvoicesResult> getFbsInvoicesResult(
            GetFbsInvoicesResultRequest request, long shopId, String accessToken) {
        return getFbsInvoicesResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get FBS invoice results; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetFbsInvoicesResult> getFbsInvoicesResult(
            GetFbsInvoicesResultRequest request, long shopId) {
        return getFbsInvoicesResult(request, client.registry().target(shopId));
    }

    /** Get FBS invoice results; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetFbsInvoicesResult> getFbsInvoicesResult(
            GetFbsInvoicesResultRequest request, String shopAlias) {
        return getFbsInvoicesResult(request, client.registry().target(shopAlias));
    }

    /** Convenience overload: query a single task id. */
    public ShopeeApiResponse<GetFbsInvoicesResult> getFbsInvoicesResult(
            long requestId, long shopId, String accessToken) {
        return getFbsInvoicesResult(GetFbsInvoicesResultRequest.builder()
                .requestIdList(requestId).build(), shopId, accessToken);
    }

    private ShopeeApiResponse<GetFbsInvoicesResult> getFbsInvoicesResult(
            GetFbsInvoicesResultRequest request, ShopTarget target) {
        // payload sits in the top-level envelope field "result_list"
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_FBS_INVOICES_RESULT)
                .apiType(ApiType.SHOP)
                .method(HttpMethod.POST)
                .scopeId(target.getScopeId())
                .payload(request.toPayload())
                .dataField("result_list")
                .build();
        return client.execute(target, apiRequest, GetFbsInvoicesResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.download_fbs_invoices (BR, step 3 of the FBS document flow)
    // ------------------------------------------------------------------

    /**
     * Download FBS tax documents once the corresponding task reports status
     * READY. The response carries {@code request_id} + {@code file_link}
     * (the link expires 30 minutes after being generated).
     */
    public ShopeeApiResponse<DownloadFbsInvoicesResult> downloadFbsInvoices(
            DownloadFbsInvoicesRequest request, long shopId, String accessToken) {
        return downloadFbsInvoices(request, ShopTarget.of(shopId, accessToken));
    }

    /** Download FBS invoices; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<DownloadFbsInvoicesResult> downloadFbsInvoices(
            DownloadFbsInvoicesRequest request, long shopId) {
        return downloadFbsInvoices(request, client.registry().target(shopId));
    }

    /** Download FBS invoices; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<DownloadFbsInvoicesResult> downloadFbsInvoices(
            DownloadFbsInvoicesRequest request, String shopAlias) {
        return downloadFbsInvoices(request, client.registry().target(shopAlias));
    }

    /** Convenience overload: download a single task. */
    public ShopeeApiResponse<DownloadFbsInvoicesResult> downloadFbsInvoices(
            long requestId, long shopId, String accessToken) {
        return downloadFbsInvoices(DownloadFbsInvoicesRequest.builder()
                .requestIdList(requestId).build(), shopId, accessToken);
    }

    private ShopeeApiResponse<DownloadFbsInvoicesResult> downloadFbsInvoices(
            DownloadFbsInvoicesRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DOWNLOAD_FBS_INVOICES, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DownloadFbsInvoicesResult.class);
    }

    // ------------------------------------------------------------------
    // v2.order.get_estimate_cancel_value - partial cancellation preview
    // ------------------------------------------------------------------

    /**
     * Estimate the refund value of a partial order cancellation for the given
     * item quantities, before submitting the actual cancellation.
     */
    public ShopeeApiResponse<GetEstimateCancelValueResult> getEstimateCancelValue(
            GetEstimateCancelValueRequest request, long shopId, String accessToken) {
        return getEstimateCancelValue(request, ShopTarget.of(shopId, accessToken));
    }

    /** Estimate a cancellation value; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetEstimateCancelValueResult> getEstimateCancelValue(
            GetEstimateCancelValueRequest request, long shopId) {
        return getEstimateCancelValue(request, client.registry().target(shopId));
    }

    /** Estimate a cancellation value; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetEstimateCancelValueResult> getEstimateCancelValue(
            GetEstimateCancelValueRequest request, String shopAlias) {
        return getEstimateCancelValue(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetEstimateCancelValueResult> getEstimateCancelValue(
            GetEstimateCancelValueRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ESTIMATE_CANCEL_VALUE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetEstimateCancelValueResult.class);
    }
}