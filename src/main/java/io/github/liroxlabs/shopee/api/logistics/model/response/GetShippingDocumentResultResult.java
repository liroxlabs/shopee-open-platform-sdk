package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.get_shipping_document_result}
 * ({@code POST /api/v2/logistics/get_shipping_document_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentResultResult {

    /** Per-order result data. */
    private List<DocumentStatusEntry> resultList;

    /** The document task status for one order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DocumentStatusEntry {

        private String orderSn;

        private String packageNumber;

        /**
         * The status of the shipping document task: READY, FAILED or
         * PROCESSING.
         */
        private String status;

        /** Error type if this element hit an error. */
        private String failError;

        /** Error details if this element hit an error. */
        private String failMessage;
    }
}