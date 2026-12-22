package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_targeted_campaign_list}: the targeted
 * campaigns matching the query.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TargetedCampaignListResult {

    /** The total count of targeted campaigns that meet the query criteria. */
    private Integer totalCount;

    /** The targeted campaigns. */
    private List<CampaignEntry> campaignList;

    /** One targeted campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CampaignEntry {

        /** The unique key of the campaign. */
        private Long campaignId;

        /** The name of the campaign. */
        private String campaignName;

        /**
         * Campaign status: Upcoming, Ongoing, Ended, Cancelled, Draft,
         * Terminating or Terminated.
         */
        private String campaignStatus;

        /**
         * Source of campaign setup: ShopeeManaged or Seller.
         */
        private String campaignSource;

        /** The start time of the campaign, in seconds. */
        private Long periodStartTime;

        /** The end time of the campaign; 32503651199 means no limit. */
        private Long periodEndTime;

        /** The last editor of the campaign. */
        private String lastEditor;

        /** The last edit time, in seconds. */
        private Long lastEditTime;

        /** The total count of affiliates of the campaign. */
        private Integer affiliateCount;

        /** The total count of items of the campaign. */
        private Integer itemCount;

        /** The min commission rate of the campaign. */
        private Float minRate;

        /** The max commission rate of the campaign. */
        private Float maxRate;
    }
}