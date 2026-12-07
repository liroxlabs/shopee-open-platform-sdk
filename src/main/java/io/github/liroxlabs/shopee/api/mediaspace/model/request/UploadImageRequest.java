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
 * Request of {@code v2.media_space.upload_image}
 * ({@code POST /api/v2/media_space/upload_image}, multipart/form-data).
 *
 * <p>The image must be a JPG / JPEG / PNG file of at most 10 MB. (The
 * platform accepts up to 8 images per call; this SDK uploads one image per
 * request.)
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class UploadImageRequest {

    /** Maximum image file size: 10 MB. */
    public static final long MAX_FILE_SIZE = 10L * 1024L * 1024L;

    /** The image file name (defaults to the file name in {@code filePath}). */
    private String fileName;

    /** Absolute path of the image file (alternative to {@code fileBytes}). */
    private String filePath;

    /** In-memory image bytes (alternative to {@code filePath}). */
    private byte[] fileBytes;

    /** MIME type of the image (defaults by file extension). */
    private String fileContentType;

    /** normal (square image) or desc (description image). */
    private String scene;

    /** 1:1 or 3:4 (whitelisted sellers only, 1:1 by default). */
    private String ratio;

    private UploadImageRequest(Builder b) {
        this.fileName = b.fileName;
        this.filePath = b.filePath;
        this.fileBytes = b.fileBytes;
        this.fileContentType = b.fileContentType;
        this.scene = b.scene;
        this.ratio = b.ratio;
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
     * The multipart payload: form fields {@code scene}, {@code ratio} +
     * file part {@code image}.
     */
    public MultipartForm toMultipart() {
        String name = fileName != null && !fileName.isEmpty() ? fileName : filePath;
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
                .field("scene", scene)
                .field("ratio", ratio)
                .file("image", name, fileBytes, contentType)
                .build();
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (fileBytes == null && (filePath == null || filePath.isEmpty())) {
            throw new IllegalArgumentException("filePath or fileBytes is required");
        }
        if (scene == null || !scene.matches("normal|desc")) {
            throw new IllegalArgumentException("scene is required (normal/desc)");
        }
        if (ratio == null || !ratio.matches("1:1|3:4")) {
            throw new IllegalArgumentException("ratio is required (1:1/3:4)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()} and reads the file. */
    public static final class Builder {

        private String fileName;
        private String filePath;
        private byte[] fileBytes;
        private String fileContentType;
        private String scene;
        private String ratio;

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

        public Builder scene(String scene) {
            this.scene = scene;
            return this;
        }

        public Builder ratio(String ratio) {
            this.ratio = ratio;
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