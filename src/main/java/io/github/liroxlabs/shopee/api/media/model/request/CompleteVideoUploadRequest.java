package io.github.liroxlabs.shopee.api.media.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media.complete_video_upload}: marks the chunked
 * video upload as complete so that Shopee starts transcoding it.
 *
 * <p>This is a <b>public</b> endpoint (partner-level, no shop or user
 * scope).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CompleteVideoUploadRequest {

    /** The unique ID of the upload task (from v2.media.init_video_upload). Required. */
    private String videoUploadId;

    private CompleteVideoUploadRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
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

        public CompleteVideoUploadRequest build() {
            CompleteVideoUploadRequest request = new CompleteVideoUploadRequest(this);
            request.validate();
            return request;
        }
    }
}