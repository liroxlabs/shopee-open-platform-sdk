package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_video_detail}: the detail of one video.
 *
 * <p>Pass <b>exactly one</b> of the two ids: {@code videoUploadId} for
 * videos in draft status, {@code postId} for videos already posted to
 * Shopee Video.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailRequest {

    /** The video_upload_id of a draft video. */
    private String videoUploadId;

    /** The post_id of a posted video. */
    private String postId;

    private GetVideoDetailRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
        this.postId = b.postId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String videoUploadId;
        private String postId;

        public Builder videoUploadId(String videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder postId(String postId) {
            this.postId = postId;
            return this;
        }

        public GetVideoDetailRequest build() {
            GetVideoDetailRequest request = new GetVideoDetailRequest(this);
            request.validate();
            return request;
        }
    }
}