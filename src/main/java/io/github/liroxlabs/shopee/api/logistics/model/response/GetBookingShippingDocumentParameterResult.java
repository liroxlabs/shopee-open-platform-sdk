package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_booking_shipping_document_parameter}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentParameterResult {

    /** The list of the result data. */
    private List<BookingDocumentParameterEntry> resultList;

    /** The document suggestion for one booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingDocumentParameterEntry {

        /** Shopee's unique identifier for the booking. */
        private String bookingSn;

        /** The shipping document type Shopee suggests (used as default). */
        private String suggestShippingDocumentType;

        /** The shipping document types selectable for this booking. */
        private List<String> selectableShippingDocumentType;

        /** The error type if this element hit an error. */
        private String failError;

        /** The error details if this element hit an error. */
        private String failMessage;
    }
}