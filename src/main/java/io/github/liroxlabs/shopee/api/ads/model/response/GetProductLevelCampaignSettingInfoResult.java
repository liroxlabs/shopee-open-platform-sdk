package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ads.get_product_level_campaign_setting_info}: the
 * full settings of a set of product campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductLevelCampaignSettingInfoResult {

    /** Shopee's unique identifier for a shop. */
    private Long shopId;

    /** Region the shop belongs to. */
    private String region;

    /** The campaigns with their requested info sections. */
    private List<CampaignSettingEntry> campaignList;

    /** One campaign and its setting sections. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class CampaignSettingEntry {

        /** The unique id per campaign. */
        private Long campaignId;

        /** Common info (info type 1). */
        private CommonInfoEntry commonInfo;

        /** Manual bidding info (info type 2). */
        private ManualBiddingInfoEntry manualBiddingInfo;

        /** Auto bidding info (info type 3). */
        private AutoBiddingInfoEntry autoBiddingInfo;

        /** Selected products info (info type 4). */
        private List<AutoProductAdsInfoEntry> autoProductAdsInfo;
    }

    /** Common campaign info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class CommonInfoEntry {

        /** Ad type: auto or manual. */
        private String adType;

        /** The name of the ad. */
        private String adName;

        /** Campaign status: ongoing, scheduled, ended, paused, deleted, closed. */
        private String campaignStatus;

        /** Bidding method: auto or manual. */
        private String biddingMethod;

        /** Campaign placement: search, discovery or all. */
        private String campaignPlacement;

        /**
         * Budget per campaign; 0 means the budget is unlimited.
         */
        private Double campaignBudget;

        /** The duration of the campaign. */
        private CampaignDurationEntry campaignDuration;

        /**
         * Item ids under the campaign; empty for auto product selection.
         */
        private List<Long> itemIdList;
    }

    /** Campaign duration. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class CampaignDurationEntry {

        /**
         * Start date; today's date when the campaign has no start limit.
         */
        private Long startTime;

        /** End date; 0 when the campaign has no end date. */
        private Long endTime;
    }

    /** Manual bidding settings. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class ManualBiddingInfoEntry {

        /** Enhanced CPC functionality. */
        private Boolean enhancedCpc;

        /** The selected keywords. */
        private List<SelectedKeywordEntry> selectedKeywords;

        /** The discovery ads location settings. */
        private List<DiscoveryAdsLocationEntry> discoveryAdsLocations;
    }

    /** One selected keyword of a manual bidding campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class SelectedKeywordEntry {

        /** The bid keyword. */
        private String keyword;

        /** Keyword status: deleted, normal, reserved or blacklist. */
        private String status;

        /** Match type: exact or broad. */
        private String matchType;

        /** The bid price. */
        private Double bidPricePerClick;
    }

    /** One discovery ads location setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class DiscoveryAdsLocationEntry {

        /** Location: daily_discover or you_may_also_like. */
        private String location;

        /** Toggle state: active or inactive. */
        private String status;

        /** Bid price. */
        private Double bidPrice;
    }

    /** Auto bidding settings. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class AutoBiddingInfoEntry {

        /** The ROAS target for auto bidding. */
        private Double roasTarget;
    }

    /** One selected product of an auto product ads campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class AutoProductAdsInfoEntry {

        /** The product name. */
        private String productName;

        /** Product status: learning, ongoing, paused, ended, unavailable. */
        private String status;

        /** Unique identifier for the product. */
        private Long itemId;
    }
}