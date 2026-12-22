package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.create_shipping_document}
 * ({@code POST /api/v2/logistics/create_shipping_document}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateShippingDocumentResult {

    /** Per-order result data. */
    private List<CreateResultEntry> resultList;

    /** The creation result for one order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CreateResultEntry {

        private String orderSn;

        private String packageNumber;

        /** Error type if this element hit an error. */
        private String failError;

        /** Error details if this element hit an error. */
        private String failMessage;
    }
}