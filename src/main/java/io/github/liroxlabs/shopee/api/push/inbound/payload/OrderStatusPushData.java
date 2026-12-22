package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code order_status_push} (mechanism code {@code 3},
 * Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/1">push-mechanism/1</a>.
 * The push only notifies that the status changed — call
 * {@code v2.order.get_detail} for the fresh order state.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderStatusPushData {

    /** Order number. */
    private String ordersn;

    /** New order status, e.g. "PROCESSED", "SHIPPED", "COMPLETE". */
    private String status;

    /** Completed scenario when the order completed, e.g. "NORMAL". */
    private String completedScenario;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** Order item summaries when the platform includes them (empty in the doc sample). */
    private List<Object> items;
}