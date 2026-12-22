package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of
 * {@code v2.ams.get_targeted_campaign_addable_product_list}: the products
 * of the shop that can be added to a targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TargetedCampaignAddableProductListResult {

    /** The addable products. */
    private List<ItemEntry> itemList;

    /** The total count of items that meet the query criteria. */
    private Integer totalCount;

    /** Pass as {@code cursor} in the next request to page forward. */
    private String cursor;

    /** One product candidate for the targeted campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** The item id. */
        private Long itemId;

        /** The name of the item. */
        private String itemName;

        /** The sold count of the item. */
        private Long sales;

        /** The display price of the item. */
        private String displayPrice;

        /** The stock of the item. */
        private Long stock;

        /** Whether the item is in the blacklist. */
        private Boolean isInBlacklist;
    }
}