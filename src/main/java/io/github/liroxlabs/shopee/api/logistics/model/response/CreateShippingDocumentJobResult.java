package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.create_shipping_document_job}
 * ({@code POST /api/v2/logistics/create_shipping_document_job}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateShippingDocumentJobResult {

    /** The job id used for status tracking and download. */
    private String jobId;

    /** The ids (package numbers / unpackaged SKU ids / booking SNs)
     * that succeeded in generating the shipping document. */
    private List<String> successIdList;

    /** The ids that failed, with reasons. */
    private List<JobFailEntry> failList;

    /** One failed id of the job. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class JobFailEntry {

        /** The package number or unpackaged SKU id that failed. */
        private String id;

        private String failError;

        private String failMessage;
    }
}