package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.create_booking_shipping_document}
 * ({@code POST /api/v2/logistics/create_booking_shipping_document}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateBookingShippingDocumentResult {

    /** The list of the result data. */
    private List<BookingDocumentCreateEntry> resultList;

    /** The creation result for one booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingDocumentCreateEntry {

        /** Shopee's unique identifier for the booking. */
        private String bookingSn;

        /** The error type if this element hit an error. */
        private String failError;

        /** The error details if this element hit an error. */
        private String failMessage;
    }
}