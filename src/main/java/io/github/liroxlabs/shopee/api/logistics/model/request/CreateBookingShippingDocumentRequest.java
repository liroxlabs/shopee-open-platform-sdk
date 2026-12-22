package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.create_booking_shipping_document}
 * ({@code POST /api/v2/logistics/create_booking_shipping_document}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateBookingShippingDocumentRequest {

    private static final int MAX_BOOKINGS = 50;

    /**
     * The bookings to create the document for (1-50); each needs
     * bookingSn + shippingDocumentType
     * (+ trackingNumber for channels that do not print before shipment).
     */
    private List<BookingEntry> bookingList;

    private CreateBookingShippingDocumentRequest(List<BookingEntry> bookingList) {
        this.bookingList = bookingList;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the booking list is invalid
     */
    public void validate() {
        if (bookingList == null || bookingList.isEmpty()
                || bookingList.size() > MAX_BOOKINGS) {
            throw new IllegalArgumentException("bookingList must contain 1-50 bookings");
        }
        for (BookingEntry e : bookingList) {
            if (e == null || e.getBookingSn() == null || e.getBookingSn().isEmpty()
                    || e.getShippingDocumentType() == null
                    || e.getShippingDocumentType().isEmpty()) {
                throw new IllegalArgumentException(
                        "bookingList[].bookingSn and shippingDocumentType are required");
            }
        }
    }
}