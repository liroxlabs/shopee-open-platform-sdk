package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_shipping_document_job_status}
 * ({@code POST /api/v2/logistics/get_shipping_document_job_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentJobStatusResult {

    /** The job id. */
    private String jobId;

    /** The generated shipping document file name. */
    private String jobName;

    /** The job status: PROCESSING, READY or FAILED. */
    private String jobStatus;
}