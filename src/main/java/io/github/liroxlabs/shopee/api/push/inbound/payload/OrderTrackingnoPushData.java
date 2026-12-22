package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code order_trackingno_push}
 * (mechanism code {@code 4}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/2">push-mechanism/2</a>.
 * Notifies that a tracking number was assigned to a package of an order.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderTrackingnoPushData {

    /** Order number. */
    private String ordersn;

    /** Fulfilment order id (platform spelling {@code forder_id}). */
    private String forderId;

    /** Shopee package number. */
    private String packageNumber;

    /** Courier tracking number. */
    private String trackingNo;
}