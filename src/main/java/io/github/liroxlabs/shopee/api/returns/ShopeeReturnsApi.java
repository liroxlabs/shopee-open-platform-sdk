package io.github.liroxlabs.shopee.api.returns;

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
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.returns.*} (Returns) endpoints of the Shopee
 * Open Platform.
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
 * <p>Implements the following 15 endpoints:
 * <ul>
 *   <li>{@code v2.returns.get_return_list}</li>
 *   <li>{@code v2.returns.get_return_detail}</li>
 *   <li>{@code v2.returns.confirm}</li>
 *   <li>{@code v2.returns.dispute}</li>
 *   <li>{@code v2.returns.get_available_solutions}</li>
 *   <li>{@code v2.returns.offer}</li>
 *   <li>{@code v2.returns.accept_offer}</li>
 *   <li>{@code v2.returns.convert_image}</li>
 *   <li>{@code v2.returns.upload_proof}</li>
 *   <li>{@code v2.returns.query_proof}</li>
 *   <li>{@code v2.returns.get_return_dispute_reason}</li>
 *   <li>{@code v2.returns.cancel_dispute}</li>
 *   <li>{@code v2.returns.get_shipping_carrier}</li>
 *   <li>{@code v2.returns.upload_shipping_proof}</li>
 *   <li>{@code v2.returns.get_reverse_tracking_info}</li>
 * </ul>
 */
public class ShopeeReturnsApi {

    private static final String PATH_GET_RETURN_LIST = "/api/v2/returns/get_return_list";
    private static final String PATH_GET_RETURN_DETAIL = "/api/v2/returns/get_return_detail";
    private static final String PATH_CONFIRM = "/api/v2/returns/confirm";
    private static final String PATH_DISPUTE = "/api/v2/returns/dispute";
    private static final String PATH_GET_AVAILABLE_SOLUTIONS =
            "/api/v2/returns/get_available_solutions";
    private static final String PATH_OFFER = "/api/v2/returns/offer";
    private static final String PATH_ACCEPT_OFFER = "/api/v2/returns/accept_offer";
    private static final String PATH_CONVERT_IMAGE = "/api/v2/returns/convert_image";
    private static final String PATH_UPLOAD_PROOF = "/api/v2/returns/upload_proof";
    private static final String PATH_QUERY_PROOF = "/api/v2/returns/query_proof";
    private static final String PATH_GET_RETURN_DISPUTE_REASON =
            "/api/v2/returns/get_return_dispute_reason";
    private static final String PATH_CANCEL_DISPUTE = "/api/v2/returns/cancel_dispute";
    private static final String PATH_GET_SHIPPING_CARRIER =
            "/api/v2/returns/get_shipping_carrier";
    private static final String PATH_UPLOAD_SHIPPING_PROOF =
            "/api/v2/returns/upload_shipping_proof";
    private static final String PATH_GET_REVERSE_TRACKING_INFO =
            "/api/v2/returns/get_reverse_tracking_info";

    private final ShopeeClient client;

    public ShopeeReturnsApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.returns.get_return_list
    // ------------------------------------------------------------------

    /** List the return/refund requests (explicit access token). */
    public ShopeeApiResponse<GetReturnListResult> getReturnList(GetReturnListRequest request,
                                                                long shopId,
                                                                String accessToken) {
        return getReturnList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the return/refund requests; shop resolved by shopId. */
    public ShopeeApiResponse<GetReturnListResult> getReturnList(GetReturnListRequest request,
                                                                long shopId) {
        return getReturnList(request, client.registry().target(shopId));
    }

    /** List the return/refund requests; shop resolved by alias. */
    public ShopeeApiResponse<GetReturnListResult> getReturnList(GetReturnListRequest request,
                                                                String shopAlias) {
        return getReturnList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetReturnListResult> getReturnList(
            GetReturnListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_RETURN_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetReturnListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.get_return_detail
    // ------------------------------------------------------------------

    /** Get a return/refund request detail (explicit access token). */
    public ShopeeApiResponse<GetReturnDetailResult> getReturnDetail(
            GetReturnDetailRequest request, long shopId, String accessToken) {
        return getReturnDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get a return/refund request detail; shop resolved by shopId. */
    public ShopeeApiResponse<GetReturnDetailResult> getReturnDetail(
            GetReturnDetailRequest request, long shopId) {
        return getReturnDetail(request, client.registry().target(shopId));
    }

    /** Get a return/refund request detail; shop resolved by alias. */
    public ShopeeApiResponse<GetReturnDetailResult> getReturnDetail(
            GetReturnDetailRequest request, String shopAlias) {
        return getReturnDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetReturnDetailResult> getReturnDetail(
            GetReturnDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_RETURN_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetReturnDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.confirm
    // ------------------------------------------------------------------

    /** Confirm the return/refund request (explicit access token). */
    public ShopeeApiResponse<ReturnSnResult> confirm(ConfirmRequest request, long shopId,
                                                     String accessToken) {
        return confirm(request, ShopTarget.of(shopId, accessToken));
    }

    /** Confirm the return/refund request; shop resolved by shopId. */
    public ShopeeApiResponse<ReturnSnResult> confirm(ConfirmRequest request, long shopId) {
        return confirm(request, client.registry().target(shopId));
    }

    /** Confirm the return/refund request; shop resolved by alias. */
    public ShopeeApiResponse<ReturnSnResult> confirm(ConfirmRequest request, String shopAlias) {
        return confirm(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ReturnSnResult> confirm(ConfirmRequest request,
                                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CONFIRM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ReturnSnResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.dispute
    // ------------------------------------------------------------------

    /** Dispute the return/refund request (explicit access token). */
    public ShopeeApiResponse<DisputeResult> dispute(DisputeRequest request, long shopId,
                                                    String accessToken) {
        return dispute(request, ShopTarget.of(shopId, accessToken));
    }

    /** Dispute the return/refund request; shop resolved by shopId. */
    public ShopeeApiResponse<DisputeResult> dispute(DisputeRequest request, long shopId) {
        return dispute(request, client.registry().target(shopId));
    }

    /** Dispute the return/refund request; shop resolved by alias. */
    public ShopeeApiResponse<DisputeResult> dispute(DisputeRequest request, String shopAlias) {
        return dispute(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DisputeResult> dispute(DisputeRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DISPUTE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DisputeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.get_available_solutions
    // ------------------------------------------------------------------

    /** Get the offer solutions available to the seller (explicit token). */
    public ShopeeApiResponse<GetAvailableSolutionsResult> getAvailableSolutions(
            GetAvailableSolutionsRequest request, long shopId, String accessToken) {
        return getAvailableSolutions(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the available offer solutions; shop resolved by shopId. */
    public ShopeeApiResponse<GetAvailableSolutionsResult> getAvailableSolutions(
            GetAvailableSolutionsRequest request, long shopId) {
        return getAvailableSolutions(request, client.registry().target(shopId));
    }

    /** Get the available offer solutions; shop resolved by alias. */
    public ShopeeApiResponse<GetAvailableSolutionsResult> getAvailableSolutions(
            GetAvailableSolutionsRequest request, String shopAlias) {
        return getAvailableSolutions(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAvailableSolutionsResult> getAvailableSolutions(
            GetAvailableSolutionsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_AVAILABLE_SOLUTIONS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAvailableSolutionsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.offer
    // ------------------------------------------------------------------

    /** Offer a new solution to the buyer (explicit access token). */
    public ShopeeApiResponse<ReturnSnResult> offer(OfferRequest request, long shopId,
                                                   String accessToken) {
        return offer(request, ShopTarget.of(shopId, accessToken));
    }

    /** Offer a new solution to the buyer; shop resolved by shopId. */
    public ShopeeApiResponse<ReturnSnResult> offer(OfferRequest request, long shopId) {
        return offer(request, client.registry().target(shopId));
    }

    /** Offer a new solution to the buyer; shop resolved by alias. */
    public ShopeeApiResponse<ReturnSnResult> offer(OfferRequest request, String shopAlias) {
        return offer(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ReturnSnResult> offer(OfferRequest request,
                                                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_OFFER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ReturnSnResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.accept_offer
    // ------------------------------------------------------------------

    /** Accept the buyer's offer (explicit access token). */
    public ShopeeApiResponse<ReturnSnResult> acceptOffer(AcceptOfferRequest request,
                                                         long shopId, String accessToken) {
        return acceptOffer(request, ShopTarget.of(shopId, accessToken));
    }

    /** Accept the buyer's offer; shop resolved by shopId. */
    public ShopeeApiResponse<ReturnSnResult> acceptOffer(AcceptOfferRequest request,
                                                         long shopId) {
        return acceptOffer(request, client.registry().target(shopId));
    }

    /** Accept the buyer's offer; shop resolved by alias. */
    public ShopeeApiResponse<ReturnSnResult> acceptOffer(AcceptOfferRequest request,
                                                         String shopAlias) {
        return acceptOffer(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ReturnSnResult> acceptOffer(AcceptOfferRequest request,
                                                          ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ACCEPT_OFFER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ReturnSnResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.convert_image (multipart)
    // ------------------------------------------------------------------

    /** Convert a proof image to an image-server URL (explicit token). */
    public ShopeeApiResponse<ConvertImageResult> convertImage(ConvertImageRequest request,
                                                              long shopId, String accessToken) {
        return convertImage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Convert a proof image to an image-server URL; shop by shopId. */
    public ShopeeApiResponse<ConvertImageResult> convertImage(ConvertImageRequest request,
                                                              long shopId) {
        return convertImage(request, client.registry().target(shopId));
    }

    /** Convert a proof image to an image-server URL; shop by alias. */
    public ShopeeApiResponse<ConvertImageResult> convertImage(ConvertImageRequest request,
                                                              String shopAlias) {
        return convertImage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ConvertImageResult> convertImage(
            ConvertImageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_CONVERT_IMAGE).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, ConvertImageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.upload_proof
    // ------------------------------------------------------------------

    /** Upload the dispute proof (explicit access token). */
    public ShopeeApiResponse<Void> uploadProof(UploadProofRequest request, long shopId,
                                               String accessToken) {
        return uploadProof(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload the dispute proof; shop resolved by shopId. */
    public ShopeeApiResponse<Void> uploadProof(UploadProofRequest request, long shopId) {
        return uploadProof(request, client.registry().target(shopId));
    }

    /** Upload the dispute proof; shop resolved by alias. */
    public ShopeeApiResponse<Void> uploadProof(UploadProofRequest request, String shopAlias) {
        return uploadProof(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> uploadProof(UploadProofRequest request,
                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPLOAD_PROOF, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.query_proof
    // ------------------------------------------------------------------

    /** Query the uploaded dispute proof (explicit access token). */
    public ShopeeApiResponse<QueryProofResult> queryProof(QueryProofRequest request,
                                                          long shopId, String accessToken) {
        return queryProof(request, ShopTarget.of(shopId, accessToken));
    }

    /** Query the uploaded dispute proof; shop resolved by shopId. */
    public ShopeeApiResponse<QueryProofResult> queryProof(QueryProofRequest request,
                                                          long shopId) {
        return queryProof(request, client.registry().target(shopId));
    }

    /** Query the uploaded dispute proof; shop resolved by alias. */
    public ShopeeApiResponse<QueryProofResult> queryProof(QueryProofRequest request,
                                                          String shopAlias) {
        return queryProof(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<QueryProofResult> queryProof(QueryProofRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_QUERY_PROOF, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, QueryProofResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.get_return_dispute_reason
    // ------------------------------------------------------------------

    /** Get the available dispute reasons (explicit access token). */
    public ShopeeApiResponse<GetReturnDisputeReasonResult> getReturnDisputeReason(
            GetReturnDisputeReasonRequest request, long shopId, String accessToken) {
        return getReturnDisputeReason(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the available dispute reasons; shop resolved by shopId. */
    public ShopeeApiResponse<GetReturnDisputeReasonResult> getReturnDisputeReason(
            GetReturnDisputeReasonRequest request, long shopId) {
        return getReturnDisputeReason(request, client.registry().target(shopId));
    }

    /** Get the available dispute reasons; shop resolved by alias. */
    public ShopeeApiResponse<GetReturnDisputeReasonResult> getReturnDisputeReason(
            GetReturnDisputeReasonRequest request, String shopAlias) {
        return getReturnDisputeReason(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetReturnDisputeReasonResult> getReturnDisputeReason(
            GetReturnDisputeReasonRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_RETURN_DISPUTE_REASON,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetReturnDisputeReasonResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.cancel_dispute
    // ------------------------------------------------------------------

    /** Cancel the dispute (explicit access token). */
    public ShopeeApiResponse<CancelDisputeResult> cancelDispute(CancelDisputeRequest request,
                                                                long shopId,
                                                                String accessToken) {
        return cancelDispute(request, ShopTarget.of(shopId, accessToken));
    }

    /** Cancel the dispute; shop resolved by shopId. */
    public ShopeeApiResponse<CancelDisputeResult> cancelDispute(CancelDisputeRequest request,
                                                                long shopId) {
        return cancelDispute(request, client.registry().target(shopId));
    }

    /** Cancel the dispute; shop resolved by alias. */
    public ShopeeApiResponse<CancelDisputeResult> cancelDispute(CancelDisputeRequest request,
                                                                String shopAlias) {
        return cancelDispute(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CancelDisputeResult> cancelDispute(
            CancelDisputeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CANCEL_DISPUTE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CancelDisputeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.get_shipping_carrier
    // ------------------------------------------------------------------

    /** Get the available reverse logistics carriers (explicit token). */
    public ShopeeApiResponse<GetShippingCarrierResult> getShippingCarrier(
            GetShippingCarrierRequest request, long shopId, String accessToken) {
        return getShippingCarrier(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the available reverse logistics carriers; shop by shopId. */
    public ShopeeApiResponse<GetShippingCarrierResult> getShippingCarrier(
            GetShippingCarrierRequest request, long shopId) {
        return getShippingCarrier(request, client.registry().target(shopId));
    }

    /** Get the available reverse logistics carriers; shop by alias. */
    public ShopeeApiResponse<GetShippingCarrierResult> getShippingCarrier(
            GetShippingCarrierRequest request, String shopAlias) {
        return getShippingCarrier(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShippingCarrierResult> getShippingCarrier(
            GetShippingCarrierRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHIPPING_CARRIER,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShippingCarrierResult.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.upload_shipping_proof
    // ------------------------------------------------------------------

    /** Upload the seller-arrange shipping proof (explicit access token). */
    public ShopeeApiResponse<Void> uploadShippingProof(UploadShippingProofRequest request,
                                                       long shopId, String accessToken) {
        return uploadShippingProof(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload the seller-arrange shipping proof; shop by shopId. */
    public ShopeeApiResponse<Void> uploadShippingProof(UploadShippingProofRequest request,
                                                       long shopId) {
        return uploadShippingProof(request, client.registry().target(shopId));
    }

    /** Upload the seller-arrange shipping proof; shop by alias. */
    public ShopeeApiResponse<Void> uploadShippingProof(UploadShippingProofRequest request,
                                                       String shopAlias) {
        return uploadShippingProof(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> uploadShippingProof(UploadShippingProofRequest request,
                                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPLOAD_SHIPPING_PROOF,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.returns.get_reverse_tracking_info
    // ------------------------------------------------------------------

    /** Get the reverse logistics tracking info (explicit access token). */
    public ShopeeApiResponse<GetReverseTrackingInfoResult> getReverseTrackingInfo(
            GetReverseTrackingInfoRequest request, long shopId, String accessToken) {
        return getReverseTrackingInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the reverse logistics tracking info; shop by shopId. */
    public ShopeeApiResponse<GetReverseTrackingInfoResult> getReverseTrackingInfo(
            GetReverseTrackingInfoRequest request, long shopId) {
        return getReverseTrackingInfo(request, client.registry().target(shopId));
    }

    /** Get the reverse logistics tracking info; shop by alias. */
    public ShopeeApiResponse<GetReverseTrackingInfoResult> getReverseTrackingInfo(
            GetReverseTrackingInfoRequest request, String shopAlias) {
        return getReverseTrackingInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetReverseTrackingInfoResult> getReverseTrackingInfo(
            GetReverseTrackingInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_REVERSE_TRACKING_INFO,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetReverseTrackingInfoResult.class);
    }
}