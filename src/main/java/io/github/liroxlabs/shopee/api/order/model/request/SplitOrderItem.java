package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One item entry of a {@code split_order} package.
 *
 * <p>{@code modelId} may be 0 for a single item without variation.
 * {@code orderItemId} / {@code promotionGroupId}: for items in one same
 * (add-on / bundle) deal promotion they should share the same id; for items
 * not in such a promotion both should be 0 / equal to {@code itemId}.
 * {@code modelQuantity} is only eligible for shops whitelisted to the
 * unit-level split in SG/TH/TW/MY; the quantity sum of the same item across
 * parcels must be the full item quantity of the whole order.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SplitOrderItem {

    /** Required: Shopee's unique identifier for an item. */
    private Long itemId;

    /** Required: model id (0 for a single item without variation). */
    private Long modelId;

    /** Optional: the identity of the order item. */
    private Integer orderItemId;

    /** Optional: the identity of the product promotion. */
    private Integer promotionGroupId;

    /** Optional: the number of identical items put in the package (unit-level split). */
    private Integer modelQuantity;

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
            throw new IllegalArgumentException("modelId is required (use 0 for single items)");
        }
        if (modelQuantity != null && modelQuantity < 1) {
            throw new IllegalArgumentException("modelQuantity must be >= 1 when set");
        }
    }
}