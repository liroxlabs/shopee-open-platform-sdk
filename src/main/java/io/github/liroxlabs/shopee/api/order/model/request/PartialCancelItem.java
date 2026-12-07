package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * One item model + quantity for a <b>partial</b> order cancellation.
 * Shared by {@code v2.order.cancel_order} ({@code partial_cancel_item_list})
 * and {@code v2.order.get_estimate_cancel_value}.
 *
 * <p>{@code orderItemId}: for items in one same bundle deal promotion the
 * {@code order_item_id} should share the same id (e.g. 1, 2); for items not in
 * a bundle deal promotion it should equal {@code itemId}.
 * {@code promotionGroupId} is required for add-on deal and bundle deal items
 * (same id within one promotion, otherwise 0); the values come from
 * {@code v2.order.get_order_detail}.
 */
@Getter
@ToString
@EqualsAndHashCode
public class PartialCancelItem {

    /** The unique identifier of the item. Required. */
    private final Long itemId;

    /** The unique identifier of the model. Required. */
    private final Long modelId;

    /** The identity of the order item (see class javadoc). Optional. */
    private final Long orderItemId;

    /** The identity of the product promotion (see class javadoc). Optional. */
    private final Long promotionGroupId;

    /** The quantity of the specified item model to be cancelled / estimated. Required. */
    private final Long modelQuantity;

    @Builder
    private PartialCancelItem(Long itemId, Long modelId, Long orderItemId,
                              Long promotionGroupId, Long modelQuantity) {
        this.itemId = itemId;
        this.modelId = modelId;
        this.orderItemId = orderItemId;
        this.promotionGroupId = promotionGroupId;
        this.modelQuantity = modelQuantity;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (modelId == null) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (modelQuantity == null || modelQuantity < 1) {
            throw new IllegalArgumentException("modelQuantity must be >= 1");
        }
    }
}