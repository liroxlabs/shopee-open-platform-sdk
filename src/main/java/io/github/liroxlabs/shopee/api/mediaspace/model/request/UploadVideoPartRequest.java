package io.github.liroxlabs.shopee.api.mediaspace.model.request;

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
 * Request of {@code v2.media_space.upload_video_part}
 * ({@code POST /api/v2/media_space/upload_video_part}, multipart/form-data).
 *
 * <p>The part size should be exactly 4 MB, except the last part of the
 * file.
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class UploadVideoPartRequest {

    /** The upload session id from {@code init_video_upload}. */
    private String videoUploadId;

    /** Sequence of the current part, starts from 0. */
    private Long partSeq;

    /** MD5 of this part. */
    private String contentMd5;

    /** Absolute path of the part file (alternative to {@code fileBytes}). */
    private String filePath;

    /** File name (defaults to the file name in {@code filePath}). */
    private String fileName;

    /** In-memory part bytes (alternative to {@code filePath}). */
    private byte[] fileBytes;

    /** MIME type of the part (defaults to application/octet-stream). */
    private String fileContentType;

    private UploadVideoPartRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
        this.partSeq = b.partSeq;
        this.contentMd5 = b.contentMd5;
        this.filePath = b.filePath;
        this.fileName = b.fileName;
        this.fileBytes = b.fileBytes;
        this.fileContentType = b.fileContentType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Reads the part from {@code filePath} when {@code fileBytes} is not
     * set.
     *
     * @throws ShopeeApiException when the file cannot be read
     */
    public void loadFile() {
        if (fileBytes == null) {
            if (filePath == null || filePath.isEmpty()) {
                throw new IllegalArgumentException("filePath or fileBytes is required");
            }
            try {
                fileBytes = Files.readAllBytes(Paths.get(filePath));
            } catch (Exception e) {
                throw new ShopeeApiException("file_read_error",
                        "Failed to read file: " + filePath + " - " + e.getMessage(),
                        null, e);
            }
            if (fileName == null || fileName.isEmpty()) {
                int slash = Math.max(filePath.lastIndexOf('/'), filePath.lastIndexOf('\\'));
                fileName = slash >= 0 ? filePath.substring(slash + 1) : filePath;
            }
        }
    }

    /**
     * The multipart payload: form fields {@code video_upload_id},
     * {@code part_seq}, {@code content_md5} + file part
     * {@code part_content}.
     */
    public MultipartForm toMultipart() {
        String name = fileName != null && !fileName.isEmpty() ? fileName : filePath;
        String contentType = fileContentType != null && !fileContentType.isEmpty()
                ? fileContentType : "application/octet-stream";
        return MultipartForm.builder()
                .field("video_upload_id", videoUploadId)
                .field("part_seq", String.valueOf(partSeq))
                .field("content_md5", contentMd5)
                .file("part_content", name, fileBytes, contentType)
                .build();
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.trim().isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
        if (partSeq == null || partSeq < 0L) {
            throw new IllegalArgumentException("partSeq is required (starts from 0)");
        }
        if (contentMd5 == null || contentMd5.trim().isEmpty()) {
            throw new IllegalArgumentException("contentMd5 is required");
        }
        if (fileBytes == null && (filePath == null || filePath.isEmpty())) {
            throw new IllegalArgumentException("filePath or fileBytes is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()} and reads the file. */
    public static final class Builder {

        private String videoUploadId;
        private Long partSeq;
        private String contentMd5;
        private String filePath;
        private String fileName;
        private byte[] fileBytes;
        private String fileContentType;

        public Builder videoUploadId(String videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder partSeq(Long partSeq) {
            this.partSeq = partSeq;
            return this;
        }

        public Builder contentMd5(String contentMd5) {
            this.contentMd5 = contentMd5;
            return this;
        }

        public Builder filePath(String filePath) {
            this.filePath = filePath;
            return this;
        }

        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        public Builder fileBytes(byte[] fileBytes) {
            this.fileBytes = fileBytes;
            return this;
        }

        public Builder fileContentType(String fileContentType) {
            this.fileContentType = fileContentType;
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