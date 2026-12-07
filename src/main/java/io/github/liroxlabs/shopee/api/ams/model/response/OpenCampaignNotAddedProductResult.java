package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_open_campaign_not_added_product}: the
 * products of the shop that are not added to open campaigns yet.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenCampaignNotAddedProductResult {

    /** The products not added to open campaigns yet. */
    private List<ItemEntry> itemList;

    /** Total number of items that match the condition. */
    private Integer totalCount;

    /** Pass as {@code cursor} in the next request to page forward. */
    private String cursor;

    /** Whether there is another page. */
    private Boolean hasMore;

    /** One product candidate for the open campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** Item id. */
        private Long itemId;

        /** Item name. */
        private String itemName;

        /** Item sales. */
        private Long sales;

        /** Item display price. */
        private String displayPrice;

        /** Item stock. */
        private Long stock;

        /** If the item is in blacklist, it cannot set up an open campaign. */
        private Boolean isInBlacklist;

        /**
         * If the item already has an open campaign, it cannot set up
         * another one.
         */
        private Boolean withOpenCampaign;
    }
}