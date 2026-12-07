package io.github.liroxlabs.shopee.api.media.model.request;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Locale;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.request.MultipartForm;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media.upload_video_part}
 * ({@code POST /api/v2/media/upload_video_part}, multipart/form-data):
 * uploads one part (chunk) of the video being uploaded.
 *
 * <p>Part size must be exactly the {@code part_size} returned by
 * {@code v2.media.init_video_upload}, except the last part of the file.
 * This is a <b>public</b> endpoint (partner-level).
 */
@Getter
@Setter
@ToString(exclude = "partContentBytes")
@EqualsAndHashCode(exclude = "partContentBytes")
public class UploadVideoPartRequest {

    /** The unique ID of the upload task (from v2.media.init_video_upload). Required. */
    private String videoUploadId;

    /** The sequence number of this part, starting from 0. Required. */
    private Integer partSeq;

    /** The MD5 checksum of this part (hex string, 32 chars). Required. */
    private String partMd5;

    /** The file name of the part (defaults to the file name in {@code partContentPath}). */
    private String partFileName;

    /** Absolute path of the part file (alternative to {@code partContentBytes}). */
    private String partContentPath;

    /** In-memory part bytes (alternative to {@code partContentPath}). */
    private byte[] partContentBytes;

    private UploadVideoPartRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
        this.partSeq = b.partSeq;
        this.partMd5 = b.partMd5;
        this.partFileName = b.partFileName;
        this.partContentPath = b.partContentPath;
        this.partContentBytes = b.partContentBytes;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Reads the part from {@code partContentPath} when
     * {@code partContentBytes} is not set.
     *
     * @throws ShopeeApiException when the file cannot be read
     */
    public void loadFile() {
        if (partContentBytes == null) {
            if (partContentPath == null || partContentPath.isEmpty()) {
                throw new IllegalArgumentException(
                        "partContentPath or partContentBytes is required");
            }
            try {
                partContentBytes = Files.readAllBytes(Paths.get(partContentPath));
            } catch (Exception e) {
                throw new ShopeeApiException("file_read_error",
                        "Failed to read file: " + partContentPath + " - " + e.getMessage(),
                        null, e);
            }
            if (partFileName == null || partFileName.isEmpty()) {
                int slash = Math.max(partContentPath.lastIndexOf('/'),
                        partContentPath.lastIndexOf('\\'));
                partFileName = slash >= 0 ? partContentPath.substring(slash + 1)
                        : partContentPath;
            }
        }
    }

    /**
     * The multipart payload: the text fields {@code video_upload_id},
     * {@code part_seq} and {@code part_md5} plus the file part
     * {@code part_content}.
     */
    public MultipartForm toMultipart() {
        String name = partFileName != null && !partFileName.isEmpty()
                ? partFileName : partContentPath;
        if (name == null || name.isEmpty()) {
            name = "part.bin";
        }
        return MultipartForm.builder()
                .field("video_upload_id", videoUploadId)
                .field("part_seq", String.valueOf(partSeq))
                .field("part_md5", partMd5)
                .file("part_content", name, partContentBytes,
                        "application/octet-stream")
                .build();
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
        if (partSeq == null || partSeq < 0) {
            throw new IllegalArgumentException("partSeq must be >= 0 (starts from 0): " + partSeq);
        }
        if (partMd5 == null || !partMd5.matches("[a-fA-F0-9]{32}")) {
            throw new IllegalArgumentException(
                    "partMd5 must be a 32-character hex MD5 checksum: " + partMd5);
        }
        if (partContentBytes == null && (partContentPath == null || partContentPath.isEmpty())) {
            throw new IllegalArgumentException(
                    "partContentPath or partContentBytes is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()} and reads the file. */
    public static final class Builder {

        private String videoUploadId;
        private Integer partSeq;
        private String partMd5;
        private String partFileName;
        private String partContentPath;
        private byte[] partContentBytes;

        public Builder videoUploadId(String videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder partSeq(Integer partSeq) {
            this.partSeq = partSeq;
            return this;
        }

        public Builder partMd5(String partMd5) {
            this.partMd5 = partMd5;
            return this;
        }

        public Builder partFileName(String partFileName) {
            this.partFileName = partFileName;
            return this;
        }

        public Builder partContentPath(String partContentPath) {
            this.partContentPath = partContentPath;
            return this;
        }

        public Builder partContentBytes(byte[] partContentBytes) {
            this.partContentBytes = partContentBytes;
            return this;
        }

        public UploadVideoPartRequest build() {
            UploadVideoPartRequest request = new UploadVideoPartRequest(this);
            request.validate();
            request.loadFile();
            return request;
        }
    }
}