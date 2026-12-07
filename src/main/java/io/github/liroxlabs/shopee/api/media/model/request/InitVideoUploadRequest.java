package io.github.liroxlabs.shopee.api.media.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media.init_video_upload}: initializes a chunked
 * video upload and returns the upload task id plus the part size the
 * video must be split into.
 *
 * <p>This is a <b>public</b> endpoint (partner-level, no shop or user
 * scope).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitVideoUploadRequest {

    /** The business type (3 = Video). Required. */
    private Integer business;

    /**
     * The purpose of the upload under the business type
     * (1 = Shopee Video when business = 3). Required.
     */
    private Integer scene;

    /** The original video file name. Required. */
    private String fileName;

    /** The total video file size in bytes. Required. */
    private Long fileSize;

    /** The video duration in seconds. Required. */
    private Integer duration;

    private InitVideoUploadRequest(Builder b) {
        this.business = b.business;
        this.scene = b.scene;
        this.fileName = b.fileName;
        this.fileSize = b.fileSize;
        this.duration = b.duration;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("business", business);
        m.put("scene", scene);
        m.put("file_name", fileName);
        m.put("file_size", fileSize);
        m.put("duration", duration);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (business == null) {
            throw new IllegalArgumentException("business is required");
        }
        if (scene == null) {
            throw new IllegalArgumentException("scene is required");
        }
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("fileName is required");
        }
        if (fileSize == null || fileSize <= 0) {
            throw new IllegalArgumentException("fileSize must be a positive byte count: " + fileSize);
        }
        if (duration == null || duration <= 0) {
            throw new IllegalArgumentException("duration must be a positive number of seconds: "
                    + duration);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer business;
        private Integer scene;
        private String fileName;
        private Long fileSize;
        private Integer duration;

        public Builder business(Integer business) {
            this.business = business;
            return this;
        }

        public Builder scene(Integer scene) {
            this.scene = scene;
            return this;
        }

        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        public Builder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        public InitVideoUploadRequest build() {
            InitVideoUploadRequest request = new InitVideoUploadRequest(this);
            request.validate();
            return request;
        }
    }
}