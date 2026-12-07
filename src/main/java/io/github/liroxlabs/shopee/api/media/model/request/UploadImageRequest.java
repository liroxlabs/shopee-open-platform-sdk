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
 * Request of {@code v2.media.upload_image}
 * ({@code POST /api/v2/media/upload_image}, multipart/form-data): uploads
 * an image and returns its Shopee-hosted URL.
 *
 * <p>This is a <b>public</b> endpoint (partner-level, no shop or user
 * scope).
 *
 * <p>One image per call; to upload several images (the API allows up to
 * 3 per business/scene combination), call the endpoint once per image.
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class UploadImageRequest {

    /** Maximum image file size: 10 MB. */
    public static final long MAX_FILE_SIZE = 10L * 1024L * 1024L;

    /** The business type of the uploaded image (2 = Returns). Required. */
    private Integer business;

    /**
     * The purpose of the image under the business type
     * (1 = Return Seller Self Arrange Pickup Proof Image when business = 2).
     * Required.
     */
    private Integer scene;

    /** The image file name (defaults to the file name in {@code filePath}). */
    private String fileName;

    /** Absolute path of the image file (alternative to {@code fileBytes}). */
    private String filePath;

    /** In-memory image bytes (alternative to {@code filePath}). */
    private byte[] fileBytes;

    /** MIME type of the image (defaults by file extension). */
    private String fileContentType;

    private UploadImageRequest(Builder b) {
        this.business = b.business;
        this.scene = b.scene;
        this.fileName = b.fileName;
        this.filePath = b.filePath;
        this.fileBytes = b.fileBytes;
        this.fileContentType = b.fileContentType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Reads the image from {@code filePath} when {@code fileBytes} is not
     * set.
     *
     * @throws ShopeeApiException when the file cannot be read or is too large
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
        if (fileBytes.length > MAX_FILE_SIZE) {
            throw new ShopeeApiException("file_too_large",
                    "File size " + fileBytes.length + " exceeds the 10 MB limit");
        }
    }

    /**
     * The multipart payload: the text fields {@code business} and
     * {@code scene} plus the file part {@code images}.
     */
    public MultipartForm toMultipart() {
        String name = fileName != null && !fileName.isEmpty() ? fileName : filePath;
        if (name == null || name.isEmpty()) {
            name = "image";
        }
        String contentType = fileContentType;
        if (contentType == null || contentType.isEmpty()) {
            String lower = (name != null ? name : "").toLowerCase(Locale.ROOT);
            if (lower.endsWith(".png")) {
                contentType = "image/png";
            } else if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
                contentType = "image/jpeg";
            } else {
                contentType = "application/octet-stream";
            }
        }
        return MultipartForm.builder()
                .field("business", String.valueOf(business))
                .field("scene", String.valueOf(scene))
                .file("images", name, fileBytes, contentType)
                .build();
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (business == null) {
            throw new IllegalArgumentException("business is required");
        }
        if (scene == null) {
            throw new IllegalArgumentException("scene is required");
        }
        if (fileBytes == null && (filePath == null || filePath.isEmpty())) {
            throw new IllegalArgumentException("filePath or fileBytes is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()} and reads the file. */
    public static final class Builder {

        private Integer business;
        private Integer scene;
        private String fileName;
        private String filePath;
        private byte[] fileBytes;
        private String fileContentType;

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

        public Builder filePath(String filePath) {
            this.filePath = filePath;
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

        public UploadImageRequest build() {
            UploadImageRequest request = new UploadImageRequest(this);
            request.validate();
            request.loadFile();
            return request;
        }
    }
}