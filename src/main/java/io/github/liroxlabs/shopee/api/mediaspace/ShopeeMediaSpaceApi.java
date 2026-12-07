package io.github.liroxlabs.shopee.api.mediaspace;

import io.github.liroxlabs.shopee.api.mediaspace.model.request.CompleteVideoUploadRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.InitVideoUploadRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.UploadVideoPartRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.VideoUploadIdRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.GetVideoUploadResult;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.InitVideoUploadResult;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.media_space.*} (Media Space) endpoints of the
 * Shopee Open Platform: the chunked video upload flow
 * (init -&gt; upload parts -&gt; complete, plus result/cancel) and image
 * uploads.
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
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.media_space.init_video_upload}</li>
 *   <li>{@code v2.media_space.upload_video_part}</li>
 *   <li>{@code v2.media_space.complete_video_upload}</li>
 *   <li>{@code v2.media_space.get_video_upload_result}</li>
 *   <li>{@code v2.media_space.cancel_video_upload}</li>
 *   <li>{@code v2.media_space.upload_image}</li>
 * </ul>
 */
public class ShopeeMediaSpaceApi {

    private static final String PATH_INIT_VIDEO_UPLOAD =
            "/api/v2/media_space/init_video_upload";
    private static final String PATH_UPLOAD_VIDEO_PART =
            "/api/v2/media_space/upload_video_part";
    private static final String PATH_COMPLETE_VIDEO_UPLOAD =
            "/api/v2/media_space/complete_video_upload";
    private static final String PATH_GET_VIDEO_UPLOAD_RESULT =
            "/api/v2/media_space/get_video_upload_result";
    private static final String PATH_CANCEL_VIDEO_UPLOAD =
            "/api/v2/media_space/cancel_video_upload";
    private static final String PATH_UPLOAD_IMAGE =
            "/api/v2/media_space/upload_image";

    private final ShopeeClient client;

    public ShopeeMediaSpaceApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.media_space.init_video_upload
    // ------------------------------------------------------------------

    /** Initiate a chunked video upload (explicit access token). */
    public ShopeeApiResponse<InitVideoUploadResult> initVideoUpload(
            InitVideoUploadRequest request, long shopId, String accessToken) {
        return initVideoUpload(request, ShopTarget.of(shopId, accessToken));
    }

    /** Initiate a chunked video upload; shop resolved by shopId. */
    public ShopeeApiResponse<InitVideoUploadResult> initVideoUpload(
            InitVideoUploadRequest request, long shopId) {
        return initVideoUpload(request, client.registry().target(shopId));
    }

    /** Initiate a chunked video upload; shop resolved by alias. */
    public ShopeeApiResponse<InitVideoUploadResult> initVideoUpload(
            InitVideoUploadRequest request, String shopAlias) {
        return initVideoUpload(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<InitVideoUploadResult> initVideoUpload(
            InitVideoUploadRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_INIT_VIDEO_UPLOAD,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, InitVideoUploadResult.class);
    }

    // ------------------------------------------------------------------
    // v2.media_space.upload_video_part (multipart)
    // ------------------------------------------------------------------

    /** Upload one part of the video (explicit access token). */
    public ShopeeApiResponse<Void> uploadVideoPart(UploadVideoPartRequest request,
                                                   long shopId, String accessToken) {
        return uploadVideoPart(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload one part of the video; shop resolved by shopId. */
    public ShopeeApiResponse<Void> uploadVideoPart(UploadVideoPartRequest request,
                                                   long shopId) {
        return uploadVideoPart(request, client.registry().target(shopId));
    }

    /** Upload one part of the video; shop resolved by alias. */
    public ShopeeApiResponse<Void> uploadVideoPart(UploadVideoPartRequest request,
                                                   String shopAlias) {
        return uploadVideoPart(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> uploadVideoPart(UploadVideoPartRequest request,
                                                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_VIDEO_PART).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.media_space.complete_video_upload
    // ------------------------------------------------------------------

    /** Mark the video upload as complete (explicit access token). */
    public ShopeeApiResponse<Void> completeVideoUpload(
            CompleteVideoUploadRequest request, long shopId, String accessToken) {
        return completeVideoUpload(request, ShopTarget.of(shopId, accessToken));
    }

    /** Mark the video upload as complete; shop resolved by shopId. */
    public ShopeeApiResponse<Void> completeVideoUpload(
            CompleteVideoUploadRequest request, long shopId) {
        return completeVideoUpload(request, client.registry().target(shopId));
    }

    /** Mark the video upload as complete; shop resolved by alias. */
    public ShopeeApiResponse<Void> completeVideoUpload(
            CompleteVideoUploadRequest request, String shopAlias) {
        return completeVideoUpload(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> completeVideoUpload(
            CompleteVideoUploadRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_COMPLETE_VIDEO_UPLOAD,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.media_space.get_video_upload_result
    // ------------------------------------------------------------------

    /** Get the status of a video upload (explicit access token). */
    public ShopeeApiResponse<GetVideoUploadResult> getVideoUploadResult(
            VideoUploadIdRequest request, long shopId, String accessToken) {
        return getVideoUploadResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the status of a video upload; shop resolved by shopId. */
    public ShopeeApiResponse<GetVideoUploadResult> getVideoUploadResult(
            VideoUploadIdRequest request, long shopId) {
        return getVideoUploadResult(request, client.registry().target(shopId));
    }

    /** Get the status of a video upload; shop resolved by alias. */
    public ShopeeApiResponse<GetVideoUploadResult> getVideoUploadResult(
            VideoUploadIdRequest request, String shopAlias) {
        return getVideoUploadResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVideoUploadResult> getVideoUploadResult(
            VideoUploadIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_UPLOAD_RESULT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoUploadResult.class);
    }

    // ------------------------------------------------------------------
    // v2.media_space.cancel_video_upload
    // ------------------------------------------------------------------

    /** Cancel a video upload (explicit access token). */
    public ShopeeApiResponse<Void> cancelVideoUpload(VideoUploadIdRequest request,
                                                     long shopId, String accessToken) {
        return cancelVideoUpload(request, ShopTarget.of(shopId, accessToken));
    }

    /** Cancel a video upload; shop resolved by shopId. */
    public ShopeeApiResponse<Void> cancelVideoUpload(VideoUploadIdRequest request,
                                                     long shopId) {
        return cancelVideoUpload(request, client.registry().target(shopId));
    }

    /** Cancel a video upload; shop resolved by alias. */
    public ShopeeApiResponse<Void> cancelVideoUpload(VideoUploadIdRequest request,
                                                     String shopAlias) {
        return cancelVideoUpload(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> cancelVideoUpload(VideoUploadIdRequest request,
                                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CANCEL_VIDEO_UPLOAD,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.media_space.upload_image (multipart)
    // ------------------------------------------------------------------

    /** Upload an image to the media space (explicit access token). */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            long shopId,
                                                            String accessToken) {
        return uploadImage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload an image to the media space; shop resolved by shopId. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            long shopId) {
        return uploadImage(request, client.registry().target(shopId));
    }

    /** Upload an image to the media space; shop resolved by alias. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            String shopAlias) {
        return uploadImage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UploadImageResult> uploadImage(
            UploadImageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_IMAGE).apiType(ApiType.SHOP)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, UploadImageResult.class);
    }
}