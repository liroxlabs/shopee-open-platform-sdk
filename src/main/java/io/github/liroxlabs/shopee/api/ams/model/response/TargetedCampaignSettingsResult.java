package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_targeted_campaign_settings}: the details of
 * one targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TargetedCampaignSettingsResult {

    /** The name of the campaign. */
    private String campaignName;

    /**
     * Campaign status: Upcoming, Ongoing, Ended, Cancelled, Draft,
     * Terminating or Terminated.
     */
    private String commissionStatus;

    /** The start time of the campaign, in seconds. */
    private Long periodStartTime;

    /** The end time of the campaign; 32503651199 means no limit. */
    private Long periodEndTime;

    /** Whether the campaign set a budget (not supported in TH). */
    private Boolean isSetBudget;

    /** The budget of the campaign (not supported in TH). */
    private Float budget;

    /** The budget already spent on the campaign (not supported in TH). */
    private Float budgetCost;

    /** The message displayed to the affiliates. */
    private String sellerMessage;

    /** Pending terminated time, in seconds. */
    private Long pendingTerminatedTime;

    /** The affiliates associated with the campaign. */
    private List<AffiliateEntry> affiliateList;

    /** The items associated with the campaign. */
    private List<ItemEntry> itemList;

    /** One affiliate of the campaign (id only). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AffiliateEntry {

        /**
         * The affiliate id; call {@code v2.ams.query_affiliate_list} to
         * get the details.
         */
        private Long affiliateId;
    }

    /** One item of the campaign with its commission setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** The item id. */
        private Long itemId;

        /** The item name. */
        private String itemName;

        /**
         * Commission rate of the item; 1.1 means 1.1%, two decimal places
         * supported.
         */
        private Float rate;

        /**
         * Max commission rate of the current day; 1.1 means 1.1%, two
         * decimal places supported.
         */
        private Float maxCommissionRateCurrentDay;

        /** Commission protection periods of the item. */
        private List<CommissionProtectionEntry> commissionProtectionList;
    }
}