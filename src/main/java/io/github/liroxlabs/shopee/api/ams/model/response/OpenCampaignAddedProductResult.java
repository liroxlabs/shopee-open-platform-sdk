package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_open_campaign_added_product}: the products
 * of the shop that are already added to open campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenCampaignAddedProductResult {

    /** The added products. */
    private List<ItemEntry> itemList;

    /** Total number of items that match the condition. */
    private Integer totalCount;

    /** Pass as {@code cursor} in the next request to page forward. */
    private String cursor;

    /** Whether there is another page. */
    private Boolean hasMore;

    /** One added product with its open campaign setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** Item id. */
        private Long itemId;

        /** Item name. */
        private String itemName;

        /** Open campaign id of the item. */
        private Long campaignId;

        /** Campaign status: Upcoming, Ongoing or Terminating. */
        private String campaignStatus;

        /** Commission rate; 1.1 means 1.1%. */
        private Float commissionRate;

        /** Period start time, in seconds. */
        private Long periodStartTime;

        /** Period end time, in seconds; 32503651199 means no limit. */
        private Long periodEndTime;

        /** Pending terminated time, in seconds. */
        private Long pendingTerminatedTime;

        /** Commission protection periods of the item. */
        private List<CommissionProtectionEntry> commissionProtectionList;

        /** Max commission rate of the current day; 1.1 means 1.1%. */
        private Float maxCommissionRateCurrentDay;
    }
}