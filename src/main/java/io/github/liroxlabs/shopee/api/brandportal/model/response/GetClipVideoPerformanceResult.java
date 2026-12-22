package io.github.liroxlabs.shopee.api.brandportal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.principal.get_clip_video_performance}:
 * the summary and per-video-clip performance, with cursor-based
 * pagination of the details.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetClipVideoPerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-video detail records. */
    private List<VideoDetailEntry> details;

    /** The offset for fetching the next page of details (when present). */
    private Long nextCursor;

    /** Aggregated video summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The total views from the selected videos. */
        private Long totalViews;

        /** The number of video viewers in the selected period. */
        private Long uniqueViewers;

        /** The video duration in minutes. */
        private Double videoDuration;

        /** The average viewing duration per video in minutes. */
        private Double averageViewsDuration;

        /** The number of like clicks from the selected videos. */
        private Long likes;

        /** The number of comments from the selected videos. */
        private Long comments;

        /** The number of shares from the selected videos. */
        private Long share;

        /** The unique buyers from the selected videos. */
        private Long totalUniqueBuyers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The number of units sold. */
        private Long unitsSold;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The value of placed orders from the selected videos. */
        private Double sales;

        /** Conversion rate = Video orders / total video views. */
        private Double conversionRate;

        public SummaryEntry() {
        }
    }

    /** A per-video detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoDetailEntry {

        /** The region code of the shop that owns the video. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The shop identifier that owns the video. */
        private Long shopId;

        /** The shop name that owns the video. */
        private String shopName;

        /** The video identifier. */
        private Long videoId;

        /** The video name. */
        private String videoName;

        /** The total views from this video. */
        private Long totalViews;

        /** The number of video viewers in the selected period. */
        private Long uniqueViewers;

        /** The video duration in minutes. */
        private Double videoDuration;

        /** The average viewing duration per video in minutes. */
        private Double averageViewsDuration;

        /** The number of like clicks from this video. */
        private Long likes;

        /** The number of comments from this video. */
        private Long comments;

        /** The number of shares from this video. */
        private Long share;

        /** The unique buyers from this video. */
        private Long totalUniqueBuyers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The number of units sold. */
        private Long unitsSold;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The value of placed orders from this video. */
        private Double sales;

        /** Conversion rate = Video orders / total video views. */
        private Double conversionRate;

        public VideoDetailEntry() {
        }
    }
}