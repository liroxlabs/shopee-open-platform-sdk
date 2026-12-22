package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.download_booking_shipping_document}
 * ({@code POST /api/v2/logistics/download_booking_shipping_document}),
 * a binary waybill download.
 */
@Builder(builderClassName = "Builder")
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

    private DownloadBookingShippingDocumentRequest(
            String shippingDocumentType,
            List<BookingEntry> bookingList) {
        this.shippingDocumentType = shippingDocumentType;
        this.bookingList = bookingList;
        validate();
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
}