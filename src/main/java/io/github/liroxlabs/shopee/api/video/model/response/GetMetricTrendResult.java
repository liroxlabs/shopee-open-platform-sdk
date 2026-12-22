package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.get_metric_trend}: one total-metric point
 * per day of the selected period.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMetricTrendResult {

    /** The total metric points of the period (one per day). */
    private List<MetricEntry> videoTotalMetricList;

    /** The total video metrics of one day. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MetricEntry {

        /** The placed value of orders from all videos in the period selected. */
        private Double placedSales;

        /** The confirmed value of orders from all videos in the period selected. */
        private Double confirmedSales;

        /** The number of placed orders from all videos in the period selected. */
        private Long placedOrders;

        /** The number of confirmed orders from all videos in the period selected. */
        private Long confirmedOrders;

        /** The number of items sold from placed orders. */
        private Long placedItemSold;

        /** The number of items sold from confirmed orders. */
        private Long confirmedItemSold;

        /** The number of viewers of the videos. */
        private Long totalViewers;

        /** The number of views that lasted for more than 3 seconds. */
        private Long effectiveViews;

        /** The total watch duration per video. */
        private Long avgViewDuration;

        /** The number of unique buyers who placed an order. */
        private Long placedBuyers;

        /** The number of unique buyers who confirmed an order. */
        private Long confirmedBuyers;

        /** The number of "Add To Cart" clicks for all products. */
        private Long totalAtc;

        /** Product clicks divided by video views. */
        private Double ctr;

        /** Placed product orders divided by product clicks. */
        private Double placedCoRate;

        /** Confirmed product orders divided by product clicks. */
        private Double confirmedCoRate;

        /** Total placed sales divided by total placed orders. */
        private Double placedAbs;

        /** Total confirmed sales divided by total confirmed orders. */
        private Double confirmedAbs;

        /** The placed sales generated for every 1,000 views. */
        private Double placedGpm;

        /** The confirmed sales generated for every 1,000 views. */
        private Double confirmedGpm;

        /** The number of videos with at least one product in the orange bag. */
        private Long videoWithProducts;

        /** The number of videos that generated placed revenues. */
        private Long placedRevenueGeneratingVideos;

        /** The number of videos that generated confirmed revenues. */
        private Long confirmedRevenueGeneratingVideos;

        /** The number of views from all videos. */
        private Long totalViews;

        /** The number of likes from all videos. */
        private Long totalLikes;

        /** The number of shares from all videos. */
        private Long totalShares;

        /** The number of comments from all videos. */
        private Long totalComments;

        /** The number of new followers from all videos. */
        private Long videoNewFollowers;

        /** The data offline computation time. */
        private String dataPeriod;

        public MetricEntry() {
        }
    }
}