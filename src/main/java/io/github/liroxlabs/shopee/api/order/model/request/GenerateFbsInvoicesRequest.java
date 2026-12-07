package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.generate_fbs_invoices}
 * ({@code POST /api/v2/order/generate_fbs_invoices}).
 *
 * <p>Creates a task to download a specific tax document (sales invoice,
 * remessa invoice, ...) issued as part of the Fulfilled by Shopee process.
 * Workflow: generate -&gt; {@code get_fbs_invoices_result} (poll status) -&gt;
 * {@code download_fbs_invoices}; the download link expires 30 minutes after
 * being generated.
 *
 * <p>Note: this endpoint returns its payload at the <b>top level</b> of the
 * envelope (field {@code result_list}) with a numeric {@code error}
 * (0 = success) - the facade applies the corresponding {@code dataField}.
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code batch_download} required with {@code start} / {@code end} /
 *       {@code document_type} / {@code file_type} / {@code cnpj}</li>
 *   <li>{@code end} &gt;= {@code start}</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GenerateFbsInvoicesRequest {

    private final FbsBatchDownload batchDownload;

    private GenerateFbsInvoicesRequest(Builder b) {
        this.batchDownload = b.batchDownload;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload. */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (batchDownload == null) {
            throw new IllegalArgumentException("batchDownload is required");
        }
        FbsBatchDownload bd = batchDownload;
        if (bd.getStart() == null) {
            throw new IllegalArgumentException("batchDownload.start is required (YYYYMMDD)");
        }
        if (bd.getEnd() == null) {
            throw new IllegalArgumentException("batchDownload.end is required (YYYYMMDD)");
        }
        if (bd.getEnd() < bd.getStart()) {
            throw new IllegalArgumentException("batchDownload.end must be >= batchDownload.start");
        }
        if (bd.getDocumentType() == null || bd.getDocumentType() < 1 || bd.getDocumentType() > 13) {
            throw new IllegalArgumentException("batchDownload.documentType must be between 1 and 13");
        }
        if (bd.getFileType() == null || bd.getFileType() < 1 || bd.getFileType() > 3) {
            throw new IllegalArgumentException("batchDownload.fileType must be 1 (xml), 2 (pdf) or 3 (both)");
        }
        if (bd.getDocumentStatus() != null
                && (bd.getDocumentStatus() < 1 || bd.getDocumentStatus() > 3)) {
            throw new IllegalArgumentException("batchDownload.documentStatus must be between 1 and 3");
        }
        if (bd.getCnpj() == null || bd.getCnpj().trim().isEmpty()) {
            throw new IllegalArgumentException("batchDownload.cnpj is required");
        }
    }

    public static final class Builder {

        private FbsBatchDownload batchDownload;

        /** Required: the tax document download task parameters. */
        public Builder batchDownload(FbsBatchDownload batchDownload) {
            this.batchDownload = batchDownload;
            return this;
        }

        public GenerateFbsInvoicesRequest build() {
            GenerateFbsInvoicesRequest request = new GenerateFbsInvoicesRequest(this);
            request.validate();
            return request;
        }
    }
}