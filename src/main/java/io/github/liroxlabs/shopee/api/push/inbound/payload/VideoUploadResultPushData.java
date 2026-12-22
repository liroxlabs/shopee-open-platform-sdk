package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code video_upload_result_push}
 * (mechanism code {@code 38}, Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/43">push-mechanism/43</a>.
 * Reports the final result of a shop video upload. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoUploadResultPushData {

    /** Video upload id. */
    private String videoUploadId;

    /** Final status, e.g. "SUCCEEDED", "FAILED". */
    private String status;

    /** Failure reason when status is FAILED. */
    private String reason;

    /** Video info present on success. */
    private VideoInfo videoInfo;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** Uploaded video info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfo {

        public VideoInfo() {
        }

        /** Playable video url. */
        private String videoUrl;

        /** Video thumbnail url. */
        private String videoThumbnailUrl;

        /** Thumbnail width in pixels. */
        private Integer thumbnailWidth;

        /** Thumbnail height in pixels. */
        private Integer thumbnailHeight;

        /** Duration in seconds. */
        private Integer duration;

        /** Resolution, e.g. "960x540". */
        private String resolution;
    }
}