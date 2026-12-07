package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_shop_livestream_performance}:
 * the summary and per-shop livestream performance of a principal's shops.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopLivestreamPerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-shop detail records. */
    private List<ShopDetailEntry> details;

    public GetShopLivestreamPerformanceResult() {
    }

    /** Aggregated livestream summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics (USD in the summary). */
        private String currency;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The number of unique buyers. */
        private Long buyers;

        /** The total number of likes. */
        private Long likes;

        /** The total number of comments. */
        private Long comments;

        /** The value of placed orders (gross). */
        private Double salesGross;

        /** The number of units sold. */
        private Long unitsSold;

        /** The total views. */
        private Long totalViews;

        /** The total duration of the livestreams. */
        private Long totalLiveDuration;

        /** The total unique viewers. */
        private Long uniqueViewers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The total count of livestream sessions. */
        private Long totalLivestreams;

        /** The average duration of a livestream session. */
        private Double averageLiveDuration;

        /** The average time viewers watch the livestreams. */
        private Double averageViewsDuration;

        /** The total followers gained. */
        private Long newFollowers;

        /** The buyers without livestream orders in the past 365 days. */
        private Long newBuyers;

        /** The buyers with livestream orders in the past 365 days. */
        private Long existingBuyers;

        /** The value of placed orders (net). */
        private Double salesNet;

        /** Conversion rate = Livestream orders / Livestream views. */
        private Double conversionRate;

        public SummaryEntry() {
        }
    }

    /** A per-shop livestream detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopDetailEntry {

        /** The region code of the shop. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The shop identifier. */
        private Long shopId;

        /** The shop name. */
        private String shopName;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The number of unique buyers. */
        private Long buyers;

        /** The total number of likes. */
        private Long likes;

        /** The total number of comments. */
        private Long comments;

        /** The value of placed orders (gross). */
        private Double salesGross;

        /** The number of units sold. */
        private Long unitsSold;

        /** The total views. */
        private Long totalViews;

        /** The total duration of the livestreams. */
        private Long totalLiveDuration;

        /** The total unique viewers. */
        private Long uniqueViewers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The total count of livestream sessions. */
        private Long totalLivestreams;

        /** The average duration of a livestream session. */
        private Double averageLiveDuration;

        /** The average time viewers watch the livestreams. */
        private Double averageViewsDuration;

        /** The total followers gained. */
        private Long newFollowers;

        /** The buyers without livestream orders in the past 365 days. */
        private Long newBuyers;

        /** The buyers with livestream orders in the past 365 days. */
        private Long existingBuyers;

        /** The value of placed orders (net). */
        private Double salesNet;

        /** Conversion rate = Livestream orders / Livestream views. */
        private Double conversionRate;

        public ShopDetailEntry() {
        }
    }
}