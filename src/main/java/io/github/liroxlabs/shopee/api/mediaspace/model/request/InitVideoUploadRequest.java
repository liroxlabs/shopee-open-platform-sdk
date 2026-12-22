package io.github.liroxlabs.shopee.api.mediaspace.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.media_space.init_video_upload}
 * ({@code POST /api/v2/media_space/init_video_upload}).
 */
@Builder(builderClassName = "Builder")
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

    private InitVideoUploadRequest(String fileMd5, Long fileSize) {
        this.fileMd5 = fileMd5;
        this.fileSize = fileSize;
        validate();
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
}