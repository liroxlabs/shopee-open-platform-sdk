package io.github.liroxlabs.shopee.api.chat.model.request;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.request.MultipartForm;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.upload_image}
 * ({@code POST /api/v2/sellerchat/upload_image}, multipart).
 *
 * <p>Only {@code jpg}, {@code jpeg}, {@code png} and {@code gif} are
 * accepted; the file must not exceed 10 MB.
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class UploadImageRequest {

    private static final long MAX_SIZE = 10L * 1024L * 1024L;

    private static final List<String> ALLOWED_EXTENSIONS =
            Arrays.asList("jpg", "jpeg", "png", "gif");

    /** Local path of the image file. */
    private String filePath;

    /** File name used in the multipart part. */
    private String fileName;

    /** Bytes of the image (filled by {@link #build()}). */
    private byte[] fileBytes;

    /** Mime type of the image (filled by {@link #build()}). */
    private String fileContentType;

    private UploadImageRequest(Builder b) {
        this.filePath = b.filePath;
        this.fileName = b.fileName;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Reads the file and validates it.
     *
     * @throws IllegalArgumentException when the path is missing or the
     *         extension is not supported
     * @throws ShopeeApiException when the file cannot be read or exceeds
     *         10 MB
     */
    public void build() {
        if (filePath == null || filePath.isEmpty()) {
            throw new IllegalArgumentException("filePath is required");
        }
        String name = fileName != null ? fileName : filePath.substring(
                Math.max(filePath.lastIndexOf('/'), filePath.lastIndexOf('\\')) + 1);
        String ext = "";
        int dot = name.lastIndexOf('.');
        if (dot >= 0) {
            ext = name.substring(dot + 1).toLowerCase();
        }
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new IllegalArgumentException(
                    "file must be jpg, jpeg, png or gif, was: " + ext);
        }
        byte[] bytes;
        try (InputStream in = new java.io.FileInputStream(filePath)) {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            bytes = out.toByteArray();
        } catch (IOException e) {
            throw new ShopeeApiException("file_read_error",
                    "Failed to read image file: " + filePath, null, e);
        }
        if (bytes.length > MAX_SIZE) {
            throw new ShopeeApiException("file_too_large",
                    "image file exceeds the 10MB limit: " + bytes.length + " bytes",
                    (String) null);
        }
        this.fileBytes = bytes;
        this.fileName = name;
        this.fileContentType = "image/" + ("jpg".equals(ext) ? "jpeg" : ext);
    }

    /**
     * Builds the multipart body for the SDK.
     *
     * @throws IllegalStateException when {@link #build()} has not run yet
     */
    public MultipartForm toMultipart() {
        if (fileBytes == null) {
            throw new IllegalStateException("call build() first to read the file");
        }
        return MultipartForm.builder()
                .file("file", fileName, fileBytes, fileContentType)
                .build();
    }

    /** Fluent builder; {@link #build()} runs validation and reads the file. */
    public static final class Builder {

        private String filePath;
        private String fileName;

        public Builder filePath(String filePath) {
            this.filePath = filePath;
            return this;
        }

        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        public UploadImageRequest build() {
            UploadImageRequest request = new UploadImageRequest(this);
            request.build();
            return request;
        }
    }
}