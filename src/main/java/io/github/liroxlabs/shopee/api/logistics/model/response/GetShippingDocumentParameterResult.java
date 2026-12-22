package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.get_shipping_document_parameter}
 * ({@code POST /api/v2/logistics/get_shipping_document_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentParameterResult {

    /** Per-order result data. */
    private List<ShippingDocumentParameterEntry> resultList;

    /** The document suggestion for one order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShippingDocumentParameterEntry {

        private String orderSn;

        private String packageNumber;

        /** The shipping document type Shopee suggests (used as default). */
        private String suggestShippingDocumentType;

        /** The shipping document types selectable for this order. */
        private List<String> selectableShippingDocumentType;

        /** Error type if this element hit an error. */
        private String failError;

        /** Error details if this element hit an error. */
        private String failMessage;
    }
}