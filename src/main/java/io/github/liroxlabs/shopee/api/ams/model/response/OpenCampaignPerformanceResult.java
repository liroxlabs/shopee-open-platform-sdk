package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of
 * {@code v2.ams.get_open_campaign_performance}: the open campaign
 * performance of one product over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenCampaignPerformanceResult {

    /** The performance rows of the open campaign items. */
    private List<PerformanceEntry> list;

    /** The whole number of items. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** One performance row of an open campaign item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PerformanceEntry {

        /** The item id. */
        private Long itemId;

        /** The item name. */
        private String itemName;

        /** Affiliates participating in the campaign for this item. */
        private Long affiliates;

        /** Total sales from the campaign, in the market's currency. */
        private String sales;

        /** Total quantity of the item sold through the campaign. */
        private Long itemSold;

        /** Estimated commission payable to affiliates for the item. */
        private String estCommission;
    }
}