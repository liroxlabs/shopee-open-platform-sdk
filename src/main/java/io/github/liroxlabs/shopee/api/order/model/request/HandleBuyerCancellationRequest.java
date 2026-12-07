package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.order.enums.CancellationOperation;

/**
 * Request of {@code v2.order.handle_buyer_cancellation}
 * ({@code POST /api/v2/order/handle_buyer_cancellation}).
 * Accepts or rejects a buyer's cancellation application.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class HandleBuyerCancellationRequest {

    private final String orderSn;
    private final CancellationOperation operation;

    private HandleBuyerCancellationRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.operation = b.operation;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String orderSn;
        private CancellationOperation operation;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        /** Required: ACCEPT or REJECT. */
        public Builder operation(CancellationOperation operation) {
            this.operation = operation;
            return this;
        }

        public HandleBuyerCancellationRequest build() {
            HandleBuyerCancellationRequest request = new HandleBuyerCancellationRequest(this);
            request.validate();
            return request;
        }
    }
}