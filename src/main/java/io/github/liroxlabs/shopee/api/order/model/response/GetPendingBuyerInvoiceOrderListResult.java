package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.get_pending_buyer_invoice_order_list}
 * (the {@code response} object).
 * PH and BR local sellers only.
 * Cursor-based pagination: when {@code more} is true, pass
 * {@code nextCursor} as {@code cursor} in the next call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPendingBuyerInvoiceOrderListResult {

    /** Whether the order list spans more than one page. */
    private boolean more;

    /** Cursor for the next call (empty string when no more pages). */
    private String nextCursor;

    /** Orders pending invoice upload. */
    private List<PendingInvoiceOrder> orderList;

    /** One order pending invoice upload. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PendingInvoiceOrder {

        /** Shopee's unique identifier for the order. */
        private String orderSn;
    }
}