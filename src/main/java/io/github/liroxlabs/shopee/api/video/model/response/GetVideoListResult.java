package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.get_video_list}: the list of uploaded videos
 * in draft or posted status (paged).
 *
 * <p>The official doc sample renders {@code list} (and the nested
 * {@code item_list}) as a single object instead of an array; the SDK
 * mapper accepts both shapes.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoListResult {

    /** The total count of videos matching the condition. */
    private Long totalCount;

    /** Whether more pages exist. */
    private Boolean hasMore;

    /** The videos of the current page. */
    private List<VideoEntry> list;

    /** One uploaded video (draft or posted). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoEntry {

        /** The ID of the uploaded video. */
        private String videoUploadId;

        /** The post id; only set when the status is 300 (POSTED). */
        private String postId;

        /** The time when the video was posted (millisecond timestamp). */
        private Long postTime;

        /** The video play url. */
        private String videoUrl;

        /** The video status (200 = DRAFT, 300 = POSTED, 400 = DELETED, 500 = SCHEDULED, ...). */
        private Integer status;

        /** The cover image url of the video. */
        private String coverImageUrl;

        /** The caption of the video. */
        private String caption;

        /** The video duration in milliseconds. */
        private Long duration;

        /** The view count (only when posted). */
        private Long views;

        /** The like count (only when posted). */
        private Long likes;

        /** The comment count (only when posted). */
        private Long comments;

        /** Whether the video has metric data. */
        private Boolean hasPerformance;

        /** The products linked with the video. */
        private List<VideoItemEntry> itemList;

        /** Whether the video allows stitch and duet. */
        private VideoAllowInfoEntry allowInfo;

        /** The scheduled posting info. */
        private VideoScheduledInfoEntry scheduledInfo;

        /** The last update time of the video (millisecond timestamp). */
        private Long updateTime;

        public VideoEntry() {
        }
    }
}