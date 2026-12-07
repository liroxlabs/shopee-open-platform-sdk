package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.handle_buyer_cancellation}
 * (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class HandleBuyerCancellationResult {

    /** The time when the order is updated (unix seconds). */
    private Long updateTime;
}