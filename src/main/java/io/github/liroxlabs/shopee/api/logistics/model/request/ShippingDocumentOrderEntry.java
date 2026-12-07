package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code order_list[]} entry shared by the shipping document APIs
 * (get_shipping_document_parameter / create_shipping_document /
 * get_shipping_document_result / download_shipping_document).
 *
 * <p>Not every API needs every field: only set the fields the specific
 * API documents (null fields are omitted from the wire payload).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShippingDocumentOrderEntry {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number.
     */
    private String packageNumber;

    /**
     * The tracking number of the order (create_shipping_document;
     * required except for channels that allow print before shipment).
     */
    private String trackingNumber;

    /**
     * The shipping document type (create_shipping_document /
     * get_shipping_document_result), e.g. NORMAL_AIR_WAYBILL.
     */
    private String shippingDocumentType;
}