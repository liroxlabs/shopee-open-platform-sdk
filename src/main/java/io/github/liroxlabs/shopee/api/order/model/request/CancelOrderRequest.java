package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.order.enums.CancelOrderReason;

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
@Getter
@ToString
@EqualsAndHashCode
public final class CancelOrderRequest {

    private final String orderSn;
    private final CancelOrderReason cancelReason;
    private final List<CancelOrderItem> itemList;
    private final List<PartialCancelItem> partialCancelItemList;

    private CancelOrderRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.cancelReason = b.cancelReason;
        this.itemList = b.itemList;
        this.partialCancelItemList = b.partialCancelItemList;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String orderSn;
        private CancelOrderReason cancelReason;
        private List<CancelOrderItem> itemList;
        private List<PartialCancelItem> partialCancelItemList;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        /** Required: OUT_OF_STOCK / CUSTOMER_REQUEST / UNDELIVERABLE_AREA (TW,MY) / COD_NOT_SUPPORTED. */
        public Builder cancelReason(CancelOrderReason cancelReason) {
            this.cancelReason = cancelReason;
            return this;
        }

        /** Required when cancelReason is OUT_OF_STOCK: the items being cancelled. */
        public Builder itemList(List<CancelOrderItem> itemList) {
            this.itemList = itemList;
            return this;
        }

        /** Optional: item models + quantities for a partial cancellation. */
        public Builder partialCancelItemList(List<PartialCancelItem> partialCancelItemList) {
            this.partialCancelItemList = partialCancelItemList;
            return this;
        }

        public CancelOrderRequest build() {
            CancelOrderRequest request = new CancelOrderRequest(this);
            request.validate();
            return request;
        }
    }
}