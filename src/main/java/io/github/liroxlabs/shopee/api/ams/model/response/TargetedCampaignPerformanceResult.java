package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of
 * {@code v2.ams.get_targeted_campaign_performance}: the targeted campaign
 * performance of one campaign over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TargetedCampaignPerformanceResult {

    /** The performance rows of the targeted campaign. */
    private List<PerformanceEntry> list;

    /** The whole number of targeted campaigns. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** One performance row of the targeted campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PerformanceEntry {

        /** The campaign id. */
        private Long campaignId;

        /** Affiliates that ever brought sales for the campaign. */
        private Long affiliates;

        /** Total sales from the campaign, in the market's currency. */
        private String sales;

        /** Total quantity sold through the campaign. */
        private Long itemSold;

        /** Estimated commission payable from the campaign. */
        private String estCommission;

        /** The campaign name. */
        private String campaignName;
    }
}