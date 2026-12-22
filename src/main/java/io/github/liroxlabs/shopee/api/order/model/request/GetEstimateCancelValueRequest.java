package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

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
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetEstimateCancelValueRequest {

    private final String orderSn;
    private final List<PartialCancelItem> partialCancelItemList;

    private GetEstimateCancelValueRequest(
            final String orderSn,
            final List<PartialCancelItem> partialCancelItemList) {
        this.orderSn = orderSn;
        this.partialCancelItemList = partialCancelItemList;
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
}