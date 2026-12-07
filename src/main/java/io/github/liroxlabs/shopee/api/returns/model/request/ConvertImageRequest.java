package io.github.liroxlabs.shopee.api.returns.model.request;

import java.io.IOException;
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
 * Request of {@code v2.returns.convert_image}
 * ({@code POST /api/v2/returns/convert_image}, multipart/form-data).
 *
 * <p>The proof picture must be a .jpg / .jpeg / .png file of at most 10 MB;
 * only one picture is allowed.
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class ConvertImageRequest {

    /** The serial number of the return. */
    private String returnSn;

    /** Absolute path of the image file to upload. */
    private String filePath;

    /** File name (defaults to the file name in {@code filePath}). */
    private String fileName;

    /** In-memory image bytes (alternative to {@code filePath}). */
    private byte[] fileBytes;

    /** MIME type of the image (defaults by file extension). */
    private String fileContentType;

    /** Max upload size: 10 MB. */
    public static final long MAX_FILE_SIZE = 10L * 1024 * 1024;

    private ConvertImageRequest(Builder b) {
        this.returnSn = b.returnSn;
        this.filePath = b.filePath;
        this.fileName = b.fileName;
        this.fileBytes = b.fileBytes;
        this.fileContentType = b.fileContentType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     * @throws ShopeeApiException when the file cannot be read or is too large
     */
    public void build() {
        validate();
        if (fileBytes == null) {
            if (filePath == null || filePath.isEmpty()) {
                throw new IllegalArgumentException("filePath or fileBytes is required");
            }
            try {
                fileBytes = Files.readAllBytes(Paths.get(filePath));
            } catch (IOException e) {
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
                    "File size " + fileBytes.length + " exceeds the 10 MB limit",
                    (String) null);
        }
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
        if (fileBytes == null && (filePath == null || filePath.isEmpty())) {
            throw new IllegalArgumentException("filePath or fileBytes is required");
        }
        String name = fileName != null && !fileName.isEmpty() ? fileName : filePath;
        if (name != null) {
            String lower = name.toLowerCase(Locale.ROOT);
            if (!lower.endsWith(".jpg") && !lower.endsWith(".jpeg") && !lower.endsWith(".png")) {
                throw new IllegalArgumentException(
                        "only .jpg, .jpeg and .png images are supported");
            }
        }
    }

    /** The multipart payload (form field {@code return_sn} + file part {@code file}). */
    public MultipartForm toMultipart() {
        String contentType = fileContentType;
        if (contentType == null || contentType.isEmpty()) {
            String lower = (fileName != null ? fileName : filePath).toLowerCase(Locale.ROOT);
            if (lower.endsWith(".png")) {
                contentType = "image/png";
            } else {
                contentType = "image/jpeg";
            }
        }
        return MultipartForm.builder()
                .field("return_sn", returnSn)
                .file("file", fileName != null && !fileName.isEmpty()
                        ? fileName : filePath, fileBytes, contentType)
                .build();
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()} and reads the file. */
    public static final class Builder {

        private String returnSn;
        private String filePath;
        private String fileName;
        private byte[] fileBytes;
        private String fileContentType;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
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

        public ConvertImageRequest build() {
            ConvertImageRequest request = new ConvertImageRequest(this);
            request.build();
            return request;
        }
    }
}