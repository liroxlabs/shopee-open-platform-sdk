package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result shared by {@code v2.shop_flash_sale.add_shop_flash_sale_items},
 * {@code update_shop_flash_sale_items} and
 * {@code delete_shop_flash_sale_items}: the items that failed, with the
 * reason per item/model.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FlashSaleFailedItemsResult {

    /** The failed items/models; empty or absent when everything succeeded. */
    private List<FailedItemEntry> failedItems;

    /**
     * One failed item/model entry of the
     * {@code add_shop_flash_sale_items} / {@code update_shop_flash_sale_items}
     * / {@code delete_shop_flash_sale_items} responses.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailedItemEntry {

        private Long itemId;

        /** Empty when the item has no variation. */
        private Long modelId;

        private Integer errCode;

        /** The reason why the model could not be added/updated/deleted. */
        private String errMsg;

        /** Details when the model or item does not meet a criteria. */
        private List<UnqualifiedConditionEntry> unqualifiedConditions;
    }
}