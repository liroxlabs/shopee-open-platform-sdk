package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.order.enums.CancelOrderReason;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.order.cancel_order}
 * ({@code POST /api/v2/order/cancel_order}).
 *
 * <p>Can only be performed before the order has been shipped.
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn} / {@code cancel_reason} required</li>
 *   <li>{@code item_list} required when {@code cancel_reason} is OUT_OF_STOCK</li>
 * </ul>
 *
 * <p>Use {@code partialCancelItemList} to cancel only part of the order
 * (unavailable item quantities) while continuing to fulfill the rest.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class CancelOrderRequest {

    private final String orderSn;
    private final CancelOrderReason cancelReason;
    private final List<CancelOrderItem> itemList;
    private final List<PartialCancelItem> partialCancelItemList;

    private CancelOrderRequest(
            final String orderSn,
            final CancelOrderReason cancelReason,
            final List<CancelOrderItem> itemList,
            final List<PartialCancelItem> partialCancelItemList) {
        this.orderSn = orderSn;
        this.cancelReason = cancelReason;
        this.itemList = itemList;
        this.partialCancelItemList = partialCancelItemList;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (cancelReason == null || cancelReason == CancelOrderReason.UNKNOWN) {
            throw new IllegalArgumentException("cancelReason is required");
        }
        if (cancelReason == CancelOrderReason.OUT_OF_STOCK
                && (itemList == null || itemList.isEmpty())) {
            throw new IllegalArgumentException(
                    "itemList is required when cancelReason is OUT_OF_STOCK (Shopee rule)");
        }
        if (itemList != null) {
            for (CancelOrderItem item : itemList) {
                if (item == null) {
                    throw new IllegalArgumentException("itemList must not contain null entries");
                }
                item.validate();
            }
        }
        if (partialCancelItemList != null) {
            for (PartialCancelItem item : partialCancelItemList) {
                if (item == null) {
                    throw new IllegalArgumentException("partialCancelItemList must not contain null entries");
                }
                item.validate();
            }
        }
    }
}