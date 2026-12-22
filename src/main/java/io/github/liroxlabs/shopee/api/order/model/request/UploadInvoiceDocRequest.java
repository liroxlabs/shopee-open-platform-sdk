package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.core.request.MultipartForm;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.upload_invoice_doc}
 * ({@code POST /api/v2/order/upload_invoice_doc}, multipart/form-data).
 * PH and BR local sellers only: uploads the invoice document of an order.
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn} / {@code file_type} required</li>
 *   <li>{@code file_type} in 1 (pdf) / 2 (jpeg) / 3 (png) / 4 (xml)</li>
 *   <li>file present, at most 1 MB</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString(exclude = "fileBytes")
@EqualsAndHashCode(exclude = "fileBytes")
public final class UploadInvoiceDocRequest {

    /** Shopee file size limit: 1 MB. */
    private static final int MAX_FILE_BYTES = 1024 * 1024;

    private final String orderSn;
    private final int fileType;
    private final String fileName;
    private final byte[] fileBytes;

    private UploadInvoiceDocRequest(
            final String orderSn,
            final int fileType,
            final String fileName,
            final byte[] fileBytes) {
        this.orderSn = orderSn;
        this.fileType = fileType;
        this.fileName = fileName;
        this.fileBytes = fileBytes;
        validate();
    }

    /**
     * The request as its multipart/form-data payload: text fields
     * {@code order_sn} + {@code file_type} and the binary {@code file} part.
     */
    public MultipartForm toMultipart() {
        return MultipartForm.builder()
                .field("order_sn", orderSn)
                .field("file_type", String.valueOf(fileType))
                .file("file", fileName, fileBytes, contentType())
                .build();
    }

    private String contentType() {
        switch (fileType) {
            case 1: return "application/pdf";
            case 2: return "image/jpeg";
            case 3: return "image/png";
            case 4: return "application/xml";
            default: return "application/octet-stream";
        }
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (fileType < 1 || fileType > 4) {
            throw new IllegalArgumentException("fileType must be 1 (pdf), 2 (jpeg), 3 (png) or 4 (xml)");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("fileName is required");
        }
        if (fileBytes == null || fileBytes.length == 0) {
            throw new IllegalArgumentException("fileBytes is required");
        }
        if (fileBytes.length > MAX_FILE_BYTES) {
            throw new IllegalArgumentException("the file must not exceed 1 MB (Shopee limitation)");
        }
    }
}