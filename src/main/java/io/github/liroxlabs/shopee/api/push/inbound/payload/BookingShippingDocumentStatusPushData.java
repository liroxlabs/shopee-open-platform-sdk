package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code booking_shipping_document_status_push}
 * (mechanism code {@code 25}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/28">push-mechanism/28</a>.
 * Notifies that a booking's shipping document status changed (e.g. "READY").
 * The doc sample is truncated in the source documentation; fields follow the
 * Push Parameters table (test fixtures are synthetic).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingShippingDocumentStatusPushData {

    public BookingShippingDocumentStatusPushData() {
    }

    /** Booking number. */
    private String bookingSn;

    /** Shipping document status, e.g. "READY". */
    private String status;
}