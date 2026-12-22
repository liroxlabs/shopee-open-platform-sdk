package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.download_shipping_document_job_filelink}
 * ({@code POST /api/v2/logistics/download_shipping_document_job_filelink}):
 * get the download link of the job file instead of the binary itself.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadShippingDocumentJobFilelinkRequest {

    /** The job id returned by create_shipping_document_job. */
    private String jobId;

    private DownloadShippingDocumentJobFilelinkRequest(String jobId) {
        this.jobId = jobId;
        validate();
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
}