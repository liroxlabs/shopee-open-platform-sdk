package io.github.liroxlabs.shopee.api.media.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.media.init_video_upload}: initializes a chunked
 * video upload and returns the upload task id plus the part size the
 * video must be split into.
 *
 * <p>This is a <b>public</b> endpoint (partner-level, no shop or user
 * scope).
 */
@Builder(builderClassName = "Builder")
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

    private InitVideoUploadRequest(
            Integer business,
            Integer scene,
            String fileName,
            Long fileSize,
            Integer duration) {
        this.business = business;
        this.scene = scene;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.duration = duration;
        validate();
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
}