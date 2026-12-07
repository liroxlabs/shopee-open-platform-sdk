package io.github.liroxlabs.shopee.api.media;

import io.github.liroxlabs.shopee.api.media.model.request.CancelVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.CompleteVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.GetVideoUploadResultRequest;
import io.github.liroxlabs.shopee.api.media.model.request.InitVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.media.model.request.UploadVideoPartRequest;
import io.github.liroxlabs.shopee.api.media.model.response.GetVideoUploadResultResult;
import io.github.liroxlabs.shopee.api.media.model.response.InitVideoUploadResult;
import io.github.liroxlabs.shopee.api.media.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.media.*} (Media) endpoints of the Shopee Open
 * Platform: image uploads and the chunked video upload flow
 * (init → upload parts → complete → poll result / cancel).
 *
 * <p>All of these endpoints are <b>public</b>: they are signed at the
 * partner level only (partner_id + timestamp, no shop/user scope and no
 * access token), so every method takes the request object only.
 *
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.media.upload_image}</li>
 *   <li>{@code v2.media.init_video_upload}</li>
 *   <li>{@code v2.media.upload_video_part}</li>
 *   <li>{@code v2.media.complete_video_upload}</li>
 *   <li>{@code v2.media.get_video_upload_result}</li>
 *   <li>{@code v2.media.cancel_video_upload}</li>
 * </ul>
 */
public class ShopeeMediaApi {

    private static final String PATH_CANCEL_VIDEO_UPLOAD =
            "/api/v2/media/cancel_video_upload";
    private static final String PATH_COMPLETE_VIDEO_UPLOAD =
            "/api/v2/media/complete_video_upload";
    private static final String PATH_GET_VIDEO_UPLOAD_RESULT =
            "/api/v2/media/get_video_upload_result";
    private static final String PATH_INIT_VIDEO_UPLOAD =
            "/api/v2/media/init_video_upload";
    private static final String PATH_UPLOAD_IMAGE = "/api/v2/media/upload_image";
    private static final String PATH_UPLOAD_VIDEO_PART =
            "/api/v2/media/upload_video_part";

    /** The no-scope target of the public endpoints. */
    private static final ShopTarget PUBLIC_TARGET =
            new ShopTarget(null, null, null, null);

    private final ShopeeClient client;

    public ShopeeMediaApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.media.upload_image (multipart)
    // ------------------------------------------------------------------

    /**
     * Upload an image and get its Shopee-hosted URL.
     *
     * @return the uploaded image id + URL
     */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_IMAGE).apiType(ApiType.PUBLIC)
                .method(HttpMethod.POST)
                .multipart(request.toMultipart())
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, UploadImageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.media.init_video_upload
    // ------------------------------------------------------------------

    /**
     * Initialize a chunked video upload.
     *
     * @return the upload task id and the part size to split the video into
     */
    public ShopeeApiResponse<InitVideoUploadResult> initVideoUpload(
            InitVideoUploadRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_INIT_VIDEO_UPLOAD,
                ApiType.PUBLIC, null, request.toPayload());
        return client.execute(PUBLIC_TARGET, apiRequest, InitVideoUploadResult.class);
    }

    // ------------------------------------------------------------------
    // v2.media.upload_video_part (multipart)
    // ------------------------------------------------------------------

    /** Upload one part (chunk) of the video. The answer carries no data. */
    public ShopeeApiResponse<Void> uploadVideoPart(UploadVideoPartRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_VIDEO_PART).apiType(ApiType.PUBLIC)
                .method(HttpMethod.POST)
                .multipart(request.toMultipart())
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.media.complete_video_upload
    // ------------------------------------------------------------------

    /** Mark the chunked video upload as complete. The answer carries no data. */
    public ShopeeApiResponse<Void> completeVideoUpload(CompleteVideoUploadRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_COMPLETE_VIDEO_UPLOAD,
                ApiType.PUBLIC, null, request.toPayload());
        return client.execute(PUBLIC_TARGET, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.media.get_video_upload_result
    // ------------------------------------------------------------------

    /**
     * Get the status of a video upload task (and the transcoded video info
     * once succeeded).
     */
    public ShopeeApiResponse<GetVideoUploadResultResult> getVideoUploadResult(
            GetVideoUploadResultRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_UPLOAD_RESULT,
                ApiType.PUBLIC, null, request.toQueryParams());
        return client.execute(PUBLIC_TARGET, apiRequest, GetVideoUploadResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.media.cancel_video_upload
    // ------------------------------------------------------------------

    /** Cancel a video upload task. The answer carries no data. */
    public ShopeeApiResponse<Void> cancelVideoUpload(CancelVideoUploadRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CANCEL_VIDEO_UPLOAD,
                ApiType.PUBLIC, null, request.toPayload());
        return client.execute(PUBLIC_TARGET, apiRequest, Void.class);
    }
}