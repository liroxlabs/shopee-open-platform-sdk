package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.get_estimate_cancel_value}
 * ({@code POST /api/v2/order/get_estimate_cancel_value}).
 *
 * <p>Returns the estimated refund value for a partial order cancellation for
 * the given items, before the actual cancellation is submitted.
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn} required</li>
 *   <li>{@code partial_cancel_item_list} required, non-empty</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetEstimateCancelValueRequest {

    private final String orderSn;
    private final List<PartialCancelItem> partialCancelItemList;

    private GetEstimateCancelValueRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.partialCancelItemList = b.partialCancelItemList;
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
        if (partialCancelItemList == null || partialCancelItemList.isEmpty()) {
            throw new IllegalArgumentException("partialCancelItemList is required (non-empty)");
        }
        for (PartialCancelItem item : partialCancelItemList) {
            if (item == null) {
                throw new IllegalArgumentException("partialCancelItemList must not contain null entries");
            }
            item.validate();
        }
    }

    public static final class Builder {

        private String orderSn;
        private List<PartialCancelItem> partialCancelItemList;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        /** Required: the item models + quantities to estimate. */
        public Builder partialCancelItemList(List<PartialCancelItem> partialCancelItemList) {
            this.partialCancelItemList = partialCancelItemList;
            return this;
        }

        public GetEstimateCancelValueRequest build() {
            GetEstimateCancelValueRequest request = new GetEstimateCancelValueRequest(this);
            request.validate();
            return request;
        }
    }
}