package io.github.liroxlabs.shopee.api.mediaspace.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media_space.init_video_upload}
 * ({@code POST /api/v2/media_space/init_video_upload}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitVideoUploadRequest {

    /** Maximum video file size: 30 MB. */
    public static final long MAX_FILE_SIZE = 30L * 1024L * 1024L;

    /** MD5 of the video file. */
    private String fileMd5;

    /** Size of the video file in bytes (max 30 MB). */
    private Long fileSize;

    private InitVideoUploadRequest(Builder b) {
        this.fileMd5 = b.fileMd5;
        this.fileSize = b.fileSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("file_md5", fileMd5);
        m.put("file_size", fileSize);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (fileMd5 == null || fileMd5.trim().isEmpty()) {
            throw new IllegalArgumentException("fileMd5 is required");
        }
        if (fileSize == null || fileSize <= 0L) {
            throw new IllegalArgumentException("fileSize is required (bytes > 0)");
        }
        if (fileSize > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(
                    "fileSize exceeds the 30 MB limit (" + fileSize + " bytes)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String fileMd5;
        private Long fileSize;

        public Builder fileMd5(String fileMd5) {
            this.fileMd5 = fileMd5;
            return this;
        }

        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        public InitVideoUploadRequest build() {
            InitVideoUploadRequest request = new InitVideoUploadRequest(this);
            request.validate();
            return request;
        }
    }
}