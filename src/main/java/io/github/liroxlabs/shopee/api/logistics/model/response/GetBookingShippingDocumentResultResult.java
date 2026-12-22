package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.get_booking_shipping_document_result}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentResultResult {

    /** The list of the result data. */
    private List<BookingDocumentStatusEntry> resultList;

    /** The document task status for one booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingDocumentStatusEntry {

        /** Shopee's unique identifier for the booking. */
        private String bookingSn;

        /**
         * The status of the shipping document task: READY, FAILED or
         * PROCESSING.
         */
        private String status;

        /** The error type if this element hit an error. */
        private String failError;

        /** The error details if this element hit an error. */
        private String failMessage;
    }
}