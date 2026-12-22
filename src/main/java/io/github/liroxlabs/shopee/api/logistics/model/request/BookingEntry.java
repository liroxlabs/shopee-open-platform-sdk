package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code booking_list[]} entry shared by the booking shipping
 * document APIs (get_booking_shipping_document_parameter /
 * create_booking_shipping_document / get_booking_shipping_document_result
 * / download_booking_shipping_document).
 *
 * <p>Not every API needs every field; only set the fields the specific
 * API documents (null fields are omitted from the wire payload).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingEntry {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    /**
     * The tracking number of the booking (create_booking_shipping_document;
     * required except for channels that allow print before shipment).
     */
    private String trackingNumber;

    /**
     * The shipping document type, e.g. NORMAL_AIR_WAYBILL,
     * THERMAL_AIR_WAYBILL.
     */
    private String shippingDocumentType;

    public BookingEntry(String bookingSn) {
        this.bookingSn = bookingSn;
    }
}