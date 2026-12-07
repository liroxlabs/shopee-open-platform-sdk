package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_booking_shipping_document_result}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentResultRequest {

    private static final int MAX_BOOKINGS = 50;

    /** The bookings to poll (1-50), each needs bookingSn + shippingDocumentType. */
    private List<BookingEntry> bookingList;

    private GetBookingShippingDocumentResultRequest(Builder b) {
        this.bookingList = b.bookingList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<BookingEntry> bookingList;

        public Builder bookingList(List<BookingEntry> bookingList) {
            this.bookingList = bookingList;
            return this;
        }

        public GetBookingShippingDocumentResultRequest build() {
            GetBookingShippingDocumentResultRequest request =
                    new GetBookingShippingDocumentResultRequest(this);
            request.validate();
            return request;
        }
    }
}