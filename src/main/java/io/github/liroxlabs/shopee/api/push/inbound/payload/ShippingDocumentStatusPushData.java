package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code shipping_document_status_push}
 * (mechanism code {@code 15}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/17">push-mechanism/17</a>.
 * Notifies that an order's shipping document status changed (e.g. "READY").
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShippingDocumentStatusPushData {

    public ShippingDocumentStatusPushData() {
    }

    /** Order number. */
    private String ordersn;

    /** Shipping document status, e.g. "READY". */
    private String status;
}