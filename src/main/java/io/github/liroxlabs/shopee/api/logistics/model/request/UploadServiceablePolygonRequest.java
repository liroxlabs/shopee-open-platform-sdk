package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.io.IOException;
import java.io.InputStream;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.request.MultipartForm;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.upload_serviceable_polygon}
 * ({@code POST /api/v2/logistics/upload_serviceable_polygon}, multipart).
 *
 * <p>Uploads a {@code .kml} file denoting the serviceable area of the
 * shop; the returned task id is polled via
 * check_polygon_update_status.
 */
@Getter
@Setter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public class UploadServiceablePolygonRequest {

    private static final long MAX_SIZE = 10L * 1024L * 1024L;

    /** Local path of the .kml file. */
    private String filePath;

    /** File name used in the multipart part. */
    private String fileName;

    /** Bytes of the file (filled by {@link #build()}). */
    private byte[] fileBytes;

    /** Mime type of the file (filled by {@link #build()}). */
    private String fileContentType;

    private UploadServiceablePolygonRequest(Builder b) {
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
     *         extension is not {@code kml}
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
        if (!"kml".equals(ext)) {
            throw new IllegalArgumentException("file must be a .kml file, was: " + ext);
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
                    "Failed to read kml file: " + filePath, null, e);
        }
        if (bytes.length > MAX_SIZE) {
            throw new ShopeeApiException("file_too_large",
                    "kml file exceeds the 10MB limit: " + bytes.length + " bytes",
                    (String) null);
        }
        this.fileBytes = bytes;
        this.fileName = name;
        this.fileContentType = "application/vnd.google-earth.kml+xml";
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

        public UploadServiceablePolygonRequest build() {
            UploadServiceablePolygonRequest request = new UploadServiceablePolygonRequest(this);
            request.build();
            return request;
        }
    }
}