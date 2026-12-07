package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.get_order_list} (the {@code response} object).
 * Cursor-based pagination: when {@code more} is true, pass
 * {@code nextCursor} as {@code cursor} in the next call.
 * @author lizhibao
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOrderListResult {

    /** Whether there are more orders beyond this page. */
    private boolean more;

    /** Cursor for the next page (empty when no more pages). */
    private String nextCursor;

    /** Orders of this page. */
    private List<OrderListItem> orderList;
}