package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.cancel_order} (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelOrderResult {

    /** The time when the order is updated (unix seconds). */
    private Long updateTime;
}