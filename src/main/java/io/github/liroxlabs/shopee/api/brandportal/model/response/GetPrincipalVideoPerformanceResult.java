package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_principal_video_performance}:
 * the summary and per-region video performance of a principal.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPrincipalVideoPerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-region detail records. */
    private List<RegionDetailEntry> details;

    public GetPrincipalVideoPerformanceResult() {
    }

    /** Aggregated video summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics (USD in the summary). */
        private String currency;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The number of like clicks from all videos. */
        private Long likes;

        /** The number of comments from all videos. */
        private Long comments;

        /** The number of shares from all videos. */
        private Long share;

        /** The value of placed orders from all videos. */
        private Double sales;

        /** The number of units sold. */
        private Long unitsSold;

        /** The views that lasted for more than 3 seconds. */
        private Long effectiveViews;

        /** The number of video viewers in the selected period. */
        private Long uniqueViewers;

        /** The total video duration in minutes (summary only). */
        private Double totalVideoDuration;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The average video duration in minutes. */
        private Double averageVideoDuration;

        /** The average viewing duration per video in minutes. */
        private Double averageViewsDuration;

        /** The number of unique buyers from the videos. */
        private Long totalUniqueBuyers;

        /** Conversion rate = Video orders / effective video views. */
        private Double conversionRate;

        public SummaryEntry() {
        }
    }

    /** A per-region video detail record. */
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

        /** The number of like clicks from all videos. */
        private Long likes;

        /** The number of comments from all videos. */
        private Long comments;

        /** The number of shares from all videos. */
        private Long share;

        /** The value of placed orders from all videos. */
        private Double sales;

        /** The number of units sold. */
        private Long unitsSold;

        /** The views that lasted for more than 3 seconds. */
        private Long effectiveViews;

        /** The number of video viewers in the selected period. */
        private Long uniqueViewers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The average video duration in minutes. */
        private Double averageVideoDuration;

        /** The average viewing duration per video in minutes. */
        private Double averageViewsDuration;

        /** The number of unique buyers from the videos. */
        private Long totalUniqueBuyers;

        /** Conversion rate = Video orders / effective video views. */
        private Double conversionRate;

        public RegionDetailEntry() {
        }
    }
}