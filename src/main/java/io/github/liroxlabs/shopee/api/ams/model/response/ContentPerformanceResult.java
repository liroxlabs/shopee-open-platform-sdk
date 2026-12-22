package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_content_performance}: the AMS performance
 * of the contents (videos / livestreams) of an affiliate over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ContentPerformanceResult {

    /** The performance rows of the contents. */
    private List<PerformanceEntry> list;

    /** The whole number of contents. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** One performance row of a content. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PerformanceEntry {

        /** Unique identifier of the content. */
        private String contentId;

        /** Title of the content (video, livestream). */
        private String contentTitle;

        /**
         * Livestream: the start time; video: the post time; in seconds.
         */
        private Long postTime;

        /** Display name of the affiliate who posted the content. */
        private String affiliateName;

        /** Login username of the affiliate. */
        private String affiliateUsername;

        /** Number of products associated with the content. */
        private Long products;

        /** Total viewed PV of the content in the selected range. */
        private Integer views;

        /** Total number of likes of the content in the selected range. */
        private Integer likes;

        /** Total number of comments of the content in the selected range. */
        private Integer comments;

        /** Total sales of the shop orders of the content in the range. */
        private String sales;

        /** Total number of shop orders of the content in the range. */
        private Long orders;

        /** Total items sold via the content in the range. */
        private Long itemsSold;

        /** Channel: ShopeeVideo or LiveStreaming. */
        private String channel;
    }
}