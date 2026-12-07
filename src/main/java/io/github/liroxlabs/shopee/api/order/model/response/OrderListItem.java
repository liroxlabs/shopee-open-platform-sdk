package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.order.enums.OrderStatus;

/**
 * One order entry returned by {@code v2.order.get_order_list}.
 *
 * <p>The list API only returns light fields; use
 * {@code v2.order.get_order_detail} (P1) for the full order content.
 * @author lizhibao
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderListItem {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** Only returned when {@code response_optional_fields=order_status} was requested. */
    private OrderStatus orderStatus;

    /** Only returned for advance-fulfilment matched orders (added 2024-07). */
    private String bookingSn;
}