package io.github.liroxlabs.shopee.core.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A {@code multipart/form-data} payload for file-upload APIs
 * (e.g. {@code v2.order.upload_invoice_doc}).
 *
 * <p>Carries any number of plain text fields plus exactly one binary file
 * part. The SDK assembles the body and the {@code Content-Type}
 * ({@code multipart/form-data; boundary=...}) header in
 * {@code ShopeeClient}.
 */
@Getter
@EqualsAndHashCode
@ToString(exclude = "fileBytes")
public final class MultipartForm {

    private final Map<String, String> fields;
    private final String fileFieldName;
    private final String fileName;
    private final String fileContentType;
    private final byte[] fileBytes;

    private MultipartForm(Builder b) {
        this.fields = new LinkedHashMap<String, String>(b.fields);
        this.fileFieldName = b.fileFieldName;
        this.fileName = b.fileName;
        this.fileContentType = b.fileContentType;
        this.fileBytes = b.fileBytes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private final Map<String, String> fields = new LinkedHashMap<String, String>();
        private String fileFieldName;
        private String fileName;
        private String fileContentType;
        private byte[] fileBytes;

        /** Adds a plain text form field (insertion order is kept). */
        public Builder field(String name, String value) {
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("field name is required");
            }
            this.fields.put(name, value);
            return this;
        }

        /** Adds the binary file part (content type defaults to application/octet-stream). */
        public Builder file(String fieldName, String fileName, byte[] fileBytes) {
            this.file(fieldName, fileName, fileBytes, null);
            return this;
        }

        /** Adds the binary file part with an explicit content type. */
        public Builder file(String fieldName, String fileName, byte[] fileBytes, String fileContentType) {
            this.fileFieldName = fieldName;
            this.fileName = fileName;
            this.fileBytes = fileBytes;
            this.fileContentType = fileContentType;
            return this;
        }

        public MultipartForm build() {
            if (fileFieldName == null || fileFieldName.isEmpty()) {
                throw new IllegalArgumentException("file field name is required");
            }
            if (fileName == null || fileName.isEmpty()) {
                throw new IllegalArgumentException("file name is required");
            }
            if (fileBytes == null || fileBytes.length == 0) {
                throw new IllegalArgumentException("file content is required");
            }
            return new MultipartForm(this);
        }
    }
}