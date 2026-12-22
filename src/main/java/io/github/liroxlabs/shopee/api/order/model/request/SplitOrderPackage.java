package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.*;

import java.util.List;

/**
 * One target package of {@code v2.order.split_order}: the items that belong
 * to the same new package.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SplitOrderPackage {

    /** Required: the list of items under this package (non-empty). */
    private List<SplitOrderItem> itemList;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when the item list is missing
     */
    public void validate() {
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required (non-empty)");
        }
        for (SplitOrderItem item : itemList) {
            item.validate();
        }
    }
}