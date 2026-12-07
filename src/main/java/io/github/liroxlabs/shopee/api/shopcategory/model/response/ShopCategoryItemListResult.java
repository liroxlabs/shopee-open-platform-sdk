package io.github.liroxlabs.shopee.api.shopcategory.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.shop_category.add_item_list} and
 * {@code delete_item_list}: the category id, the invalid items and the
 * item count under the category after the operation.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopCategoryItemListResult {

    /** ShopCategory's unique identifier. */
    private Long shopCategoryId;

    /** The item ids that could not be processed. */
    private List<InvalidItemEntry> invalidItemIdList;

    /** Count of items under this shop category after the operation. */
    private Integer currentCount;

    /**
     * One invalid item id of the {@code v2.shop_category.add_item_list}
     * and {@code delete_item_list} responses.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class InvalidItemEntry {

        /** The invalid item id. */
        private Long itemId;

        /** The reason of the failure. */
        private String failError;

        /** The detailed reason and hints of error fixing. */
        private String failMessage;
    }
}