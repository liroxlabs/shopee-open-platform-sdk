package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.unsplit_order}
 * ({@code POST /api/v2/order/unsplit_order}).
 *
 * <p>Undoes a previous split: after the call the order has only one package.
 * Only usable while the order status is still READY_TO_SHIP.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UnsplitOrderRequest {

    private final String orderSn;

    private UnsplitOrderRequest(final String orderSn) {
        this.orderSn = orderSn;
        validate();
    }

    /** The request as its JSON payload. */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
    }
}