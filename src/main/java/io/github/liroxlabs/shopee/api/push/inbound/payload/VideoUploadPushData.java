package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code video_upload_push}
 * (mechanism code {@code 11}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/11">push-mechanism/11</a>.
 * Reports the progress/result of a shop video upload. Fields follow the Push
 * Parameters table; the doc's success sample is truncated, so the {@code videoInfo}
 * shape (per-region URLs) is built from the parameter list.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoUploadPushData {

    /** Video upload id. */
    private String videoUploadId;

    /** Upload status, e.g. "PENDING", "SUCCEEDED", "FAILED". */
    private String status;

    /** Result message (failure reason when status is FAILED). */
    private String message;

    /** Video info present on success. */
    private VideoInfo videoInfo;

    /** Uploaded video info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfo {

        public VideoInfo() {
        }

        /** Playable video id. */
        private String videoId;

        /** Per-region video urls. */
        private List<VideoUrl> videoUrl;

        /** Per-region thumbnail urls. */
        private List<ThumbnailUrl> thumbnailUrl;
    }

    /** A per-region video url entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoUrl {

        public VideoUrl() {
        }

        /** Region the url is optimised for. */
        private String videoUrlRegion;

        /** Video url. */
        private String videoUrl;
    }

    /** A per-region thumbnail url entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ThumbnailUrl {

        public ThumbnailUrl() {
        }

        /** Region the url is optimised for. */
        private String imageUrlRegion;

        /** Thumbnail url. */
        private String imageUrl;
    }
}