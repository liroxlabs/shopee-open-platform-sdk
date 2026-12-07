package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code item_list} of {@code v2.product.unlist_item}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnlistItemEntry {

    /** Required: Shopee's unique identifier for an item. */
    private Long itemId;

    /** Required: whether to unlist the item. */
    private Boolean unlist;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (itemId == null || itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (unlist == null) {
            throw new IllegalArgumentException("unlist is required");
        }
    }
}