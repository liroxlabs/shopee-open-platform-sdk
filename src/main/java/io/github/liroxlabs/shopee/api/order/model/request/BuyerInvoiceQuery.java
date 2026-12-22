package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.*;

/**
 * One query entry of {@code v2.order.get_buyer_invoice_info}
 * (parameter {@code queries}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuyerInvoiceQuery {

    /** Required: Shopee's unique identifier for an order. */
    private String orderSn;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when the order sn is missing
     */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
    }
}