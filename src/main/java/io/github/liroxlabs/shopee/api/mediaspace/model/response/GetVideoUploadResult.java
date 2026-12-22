package io.github.liroxlabs.shopee.api.mediaspace.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.media_space.get_video_upload_result}
 * ({@code GET /api/v2/media_space/get_video_upload_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResult {

    /**
     * Current status of the upload session: INITIATED (waiting for part
     * uploading and/or the complete request), PROCESSING (transcoding),
     * SUCCEEDED, FAILED.
     */
    private String status;

    /** Transcoded video info (present when the status is SUCCEEDED). */
    private VideoInfo videoInfo;

    /** Detailed error message when uploading/transcoding failed. */
    private String message;

    /** The transcoded video info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfo {

        /** Playback URLs of each region. */
        private List<VideoUrlEntry> videoUrlList;

        /** Thumbnail URLs of each region. */
        private List<ThumbnailUrlEntry> thumbnailUrlList;

        /** Duration of the video, in seconds. */
        private Long duration;
    }

    /** One playback URL of a region. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoUrlEntry {

        private String videoUrlRegion;

        private String videoUrl;
    }

    /** One thumbnail URL of a region. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ThumbnailUrlEntry {

        private String imageUrlRegion;

        private String imageUrl;
    }
}