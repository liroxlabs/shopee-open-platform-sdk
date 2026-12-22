package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.get_video_performance_list}: the performance
 * list of the posted videos of a period (paged).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoPerformanceListResult {

    /** The total count of videos matching the condition. */
    private Integer totalCount;

    /** Whether more pages exist. */
    private Boolean hasMore;

    /** The videos of the current page. */
    private List<VideoEntry> list;

    /** The performance of one posted video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoEntry {

        /** The ID of the uploaded video. */
        private String videoUploadId;

        /** The post id of the video. */
        private String postId;

        /** The time when the video was posted (millisecond timestamp). */
        private Long postTime;

        /** The video play url. */
        private String videoUrl;

        /** The video status (300 = POSTED, 400 = DELETED). */
        private Long status;

        /** The cover image url of the video. */
        private String coverImageUrl;

        /** The caption of the video. */
        private String caption;

        /** The video duration in milliseconds (the official sample returns a string). */
        private String duration;

        /** The view count of the video. */
        private Long views;

        /** The like count of the video. */
        private Long likes;

        /** The comment count of the video. */
        private Long comments;

        /** The share count of the video. */
        private Long shares;

        /** The total watch duration per video. */
        private Long avgViewsDuration;

        /** The video completion rate. */
        private Double completionRate;

        /** The number of placed orders for the video. */
        private Long placedOrders;

        /** The number of confirmed orders for the video. */
        private Long confirmedOrders;

        /** The placed value of orders for the video. */
        private Double placedSales;

        /** The confirmed value of orders for the video. */
        private Double confirmedSales;

        /** The number of items sold from placed orders. */
        private Long placedItemSold;

        /** The number of items sold from confirmed orders. */
        private Long confirmedItemSold;

        /** The data date range. */
        private String fetchedDateRange;

        public VideoEntry() {
        }
    }
}