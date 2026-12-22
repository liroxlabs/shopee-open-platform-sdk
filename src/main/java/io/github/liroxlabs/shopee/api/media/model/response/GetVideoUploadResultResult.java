package io.github.liroxlabs.shopee.api.media.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.media.get_video_upload_result}: the current status
 * of a video upload task and, once succeeded, the transcoded video info.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResultResult {

    /**
     * The current status of the upload task (INITIATED, UPLOADED,
     * SUCCEEDED, FAILED, CANCELLED, ...).
     */
    private String status;

    /**
     * The detailed fail or cancel reason; only returned when the status is
     * FAILED or CANCELLED.
     */
    private String reason;

    /** The time of the video status update (unix seconds). */
    private Long updateTime;

    /** The transcoded video info; only returned when the status is SUCCEEDED. */
    private VideoInfoEntry videoInfo;

    /** The transcoded video info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfoEntry {

        /** The video playback url. */
        private String videoUrl;

        /** The video thumbnail image url. */
        private String videoThumbnailUrl;

        /** The video thumbnail image width. */
        private Integer thumbnailWidth;

        /** The video thumbnail image height. */
        private Integer thumbnailHeight;

        /** The video duration in seconds. */
        private Integer duration;

        /** The video resolution, e.g. {@code 1280x1280}. */
        private String resolution;

        public VideoInfoEntry() {
        }
    }
}