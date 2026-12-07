package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.download_shipping_document_job_filelink}
 * ({@code POST /api/v2/logistics/download_shipping_document_job_filelink}):
 * get the download link of the job file instead of the binary itself.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadShippingDocumentJobFilelinkRequest {

    /** The job id returned by create_shipping_document_job. */
    private String jobId;

    private DownloadShippingDocumentJobFilelinkRequest(Builder b) {
        this.jobId = b.jobId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the job id is missing
     */
    public void validate() {
        if (jobId == null || jobId.isEmpty()) {
            throw new IllegalArgumentException("jobId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String jobId;

        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        public DownloadShippingDocumentJobFilelinkRequest build() {
            DownloadShippingDocumentJobFilelinkRequest request =
                    new DownloadShippingDocumentJobFilelinkRequest(this);
            request.validate();
            return request;
        }
    }
}