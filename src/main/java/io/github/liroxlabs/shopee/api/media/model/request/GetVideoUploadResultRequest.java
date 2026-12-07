package io.github.liroxlabs.shopee.api.media.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media.get_video_upload_result}: polls the status of
 * a video upload task (and returns the transcoded video info once
 * succeeded).
 *
 * <p>This is a <b>public</b> endpoint (partner-level, no shop or user
 * scope).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResultRequest {

    /** The unique ID of the upload task (from v2.media.init_video_upload). Required. */
    private String videoUploadId;

    private GetVideoUploadResultRequest(Builder b) {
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

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.isEmpty()) {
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

        public GetVideoUploadResultRequest build() {
            GetVideoUploadResultRequest request = new GetVideoUploadResultRequest(this);
            request.validate();
            return request;
        }
    }
}