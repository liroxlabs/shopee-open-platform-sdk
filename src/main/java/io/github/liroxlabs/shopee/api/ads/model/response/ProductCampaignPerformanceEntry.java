package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One entry of the response arrays of
 * {@code v2.ads.get_product_campaign_daily_performance} and
 * {@code v2.ads.get_product_campaign_hourly_performance}: the performance
 * of one shop's product campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ProductCampaignPerformanceEntry {

    /** Shopee's unique identifier for a shop. */
    private Long shopId;

    /** The region the shop is under. */
    private String region;

    /** The list of campaigns. */
    private List<CampaignEntry> campaignList;

    /** One campaign and its metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class CampaignEntry {

        /** The unique id per campaign. */
        private Long campaignId;

        /** Ad type: auto or manual. */
        private String adType;

        /** Campaign placement: search, discovery or all. */
        private String campaignPlacement;

        /** The name of the campaign. */
        private String adName;

        /** The performance metric records (per day or per hour). */
        private List<MetricsEntry> metricsList;
    }

    /**
     * One daily/hourly performance record. {@code hour} is only populated
     * by the hourly endpoint; {@code date} is populated by both.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class MetricsEntry {

        /** The hour the record belongs to (hourly endpoint only). */
        private Integer hour;

        /** The date the record belongs to (DD-MM-YYYY). */
        private String date;

        /** Number of times shoppers saw the ad. */
        private Long impression;

        /** Number of times shoppers clicked on the ad. */
        private Long clicks;

        /** Click-through rate. */
        private Double ctr;

        /** The amount spent on the ad. */
        private Double expense;

        /** Sales revenue within 7 days of an ad click (shop item). */
        private Double broadGmv;

        /** Purchases of any shop product within 7 days of an ad click. */
        private Long broadOrder;

        /** Total quantity purchased within 7 days of an ad click. */
        private Long broadOrderAmount;

        /** Return on ad spend (broad). */
        private Double broadRoi;

        /** Broad advertising cost of sales (ACOS). */
        private Double broadCir;

        /** Shop-wide conversion rate. */
        private Double cr;

        /** Cost per conversion. */
        private Double cpc;

        /** Purchases of the advertised product within 7 days of a click. */
        private Long directOrder;

        /** Total quantity of the advertised product purchased. */
        private Long directOrderAmount;

        /** Sales revenue of the advertised product within 7 days. */
        private Double directGmv;

        /** Direct return on ad spend. */
        private Double directRoi;

        /** Direct advertising cost of sales (ACOS). */
        private Double directCir;

        /** Direct conversion rate. */
        private Double directCr;

        /** Cost per direct conversion. */
        private Double cpdc;
    }
}