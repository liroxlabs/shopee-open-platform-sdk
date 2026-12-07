package io.github.liroxlabs.shopee.api.mediaspace.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media_space.get_video_upload_result} and
 * {@code v2.media_space.cancel_video_upload} (both need only the upload
 * session id).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoUploadIdRequest {

    /** The upload session id from {@code init_video_upload}. */
    private String videoUploadId;

    private VideoUploadIdRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("video_upload_id", videoUploadId);
        return m;
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("video_upload_id", videoUploadId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.trim().isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String videoUploadId;

        public Builder videoUploadId(String videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public VideoUploadIdRequest build() {
            VideoUploadIdRequest request = new VideoUploadIdRequest(this);
            request.validate();
            return request;
        }
    }
}