package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_principal_livestream_performance}:
 * the summary and per-region livestream performance of a principal.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPrincipalLivestreamPerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-region detail records. */
    private List<RegionDetailEntry> details;

    public GetPrincipalLivestreamPerformanceResult() {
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

    /** A per-region livestream detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RegionDetailEntry {

        /** The region code. */
        private String region;

        /** The currency code of all monetary metrics. */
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

        public RegionDetailEntry() {
        }
    }
}