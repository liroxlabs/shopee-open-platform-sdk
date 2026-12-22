package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.get_booking_shipping_document_parameter}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_parameter}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentParameterRequest {

    private static final int MAX_BOOKINGS = 50;

    /** The bookings to query (1-50). */
    private List<BookingEntry> bookingList;

    private GetBookingShippingDocumentParameterRequest(List<BookingEntry> bookingList) {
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
            if (e == null || e.getBookingSn() == null || e.getBookingSn().isEmpty()) {
                throw new IllegalArgumentException("bookingList[].bookingSn is required");
            }
        }
    }
}