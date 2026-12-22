package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_video_detail}: the detail of one video.
 *
 * <p>Pass <b>exactly one</b> of the two ids: {@code videoUploadId} for
 * videos in draft status, {@code postId} for videos already posted to
 * Shopee Video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailRequest {

    /** The video_upload_id of a draft video. */
    private String videoUploadId;

    /** The post_id of a posted video. */
    private String postId;

    private GetVideoDetailRequest(String videoUploadId, String postId) {
        this.videoUploadId = videoUploadId;
        this.postId = postId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (videoUploadId != null) {
            m.put("video_upload_id", videoUploadId);
        }
        if (postId != null) {
            m.put("post_id", postId);
        }
        return m;
    }

    /** @throws IllegalArgumentException when neither or both ids are set */
    public void validate() {
        boolean hasUploadId = videoUploadId != null && !videoUploadId.isEmpty();
        boolean hasPostId = postId != null && !postId.isEmpty();
        if (!hasUploadId && !hasPostId) {
            throw new IllegalArgumentException("pass videoUploadId or postId (one of them)");
        }
        if (hasUploadId && hasPostId) {
            throw new IllegalArgumentException(
                    "pass only one of videoUploadId and postId");
        }
    }
}