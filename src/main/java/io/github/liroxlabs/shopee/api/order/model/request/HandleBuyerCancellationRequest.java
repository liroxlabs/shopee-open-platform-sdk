package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.order.enums.CancellationOperation;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.handle_buyer_cancellation}
 * ({@code POST /api/v2/order/handle_buyer_cancellation}).
 * Accepts or rejects a buyer's cancellation application.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class HandleBuyerCancellationRequest {

    private final String orderSn;
    private final CancellationOperation operation;

    private HandleBuyerCancellationRequest(final String orderSn, final CancellationOperation operation) {
        this.orderSn = orderSn;
        this.operation = operation;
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
        if (operation == null) {
            throw new IllegalArgumentException("operation is required (ACCEPT / REJECT)");
        }
    }
}