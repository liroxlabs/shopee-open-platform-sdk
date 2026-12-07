package io.github.liroxlabs.shopee.api.order.model.request;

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
@Getter
@ToString
@EqualsAndHashCode
public final class UnsplitOrderRequest {

    private final String orderSn;

    private UnsplitOrderRequest(Builder b) {
        this.orderSn = b.orderSn;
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
    }

    public static final class Builder {

        private String orderSn;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public UnsplitOrderRequest build() {
            UnsplitOrderRequest request = new UnsplitOrderRequest(this);
            request.validate();
            return request;
        }
    }
}