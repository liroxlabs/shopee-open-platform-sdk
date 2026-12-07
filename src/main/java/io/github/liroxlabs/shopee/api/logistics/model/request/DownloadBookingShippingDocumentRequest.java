package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.download_booking_shipping_document}
 * ({@code POST /api/v2/logistics/download_booking_shipping_document}),
 * a binary waybill download.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadBookingShippingDocumentRequest {

    private static final int MAX_BOOKINGS = 50;

    /** The shipping document type, e.g. NORMAL_AIR_WAYBILL. */
    private String shippingDocumentType;

    /** The bookings to download the waybill for (1-50). */
    private List<BookingEntry> bookingList;

    private DownloadBookingShippingDocumentRequest(Builder b) {
        this.shippingDocumentType = b.shippingDocumentType;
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
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (shippingDocumentType == null || shippingDocumentType.isEmpty()) {
            throw new IllegalArgumentException("shippingDocumentType is required");
        }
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String shippingDocumentType;
        private List<BookingEntry> bookingList;

        public Builder shippingDocumentType(String shippingDocumentType) {
            this.shippingDocumentType = shippingDocumentType;
            return this;
        }

        public Builder bookingList(List<BookingEntry> bookingList) {
            this.bookingList = bookingList;
            return this;
        }

        public DownloadBookingShippingDocumentRequest build() {
            DownloadBookingShippingDocumentRequest request =
                    new DownloadBookingShippingDocumentRequest(this);
            request.validate();
            return request;
        }
    }
}