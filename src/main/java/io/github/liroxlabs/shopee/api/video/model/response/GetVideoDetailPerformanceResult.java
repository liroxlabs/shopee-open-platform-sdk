package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.get_video_detail_performance}: the overall
 * performance data of one posted video.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailPerformanceResult {

    /** The post info of the video. */
    private VideoInfoEntry videoInfo;

    /** The overall performance of the video. */
    private VideoPerformanceEntry videoPerformance;

    public GetVideoDetailPerformanceResult() {
    }

    /** The post info of the video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfoEntry {

        /** The post id of the video. */
        private String postId;

        /** The time when the video was posted (millisecond timestamp). */
        private Long postTime;

        /** The video play url. */
        private String videoUrl;

        /** The cover image url of the video. */
        private String coverImageUrl;

        /** The caption of the video. */
        private String caption;

        /** The video duration in milliseconds. */
        private Long duration;

        /** The number of products linked with the video. */
        private Long relatedItemCount;

        public VideoInfoEntry() {
        }
    }

    /** The overall performance of the video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoPerformanceEntry {

        /** The number of views from the video. */
        private Long views;

        /** The total likes from the video. */
        private Long likes;

        /** The total comments from the video. */
        private Long comments;

        /** The total shares from the video. */
        private Long shares;

        /** The number of new followers from the video. */
        private Long followersGrowth;

        /** The number of product orders from the video. */
        private Long placedOrders;

        /** The value of product sales from the video. */
        private Double placedSales;

        /** The number of buyers of the products in the video. */
        private Long uniqueBuyers;

        /** Products sold divided by views. */
        private Double conversionRate;

        /** The number of products sold from the video. */
        private Long soldItems;

        /** The number of product clicks from the video. */
        private Long productClicks;

        /** The product click rate of the video. */
        private Double productClickRate;

        /** Product sales divided by product orders. */
        private Double salesPerOrder;

        /** Product sales divided by buyers. */
        private Double salesPerBuyer;

        public VideoPerformanceEntry() {
        }
    }
}