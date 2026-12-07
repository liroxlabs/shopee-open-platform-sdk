package io.github.liroxlabs.shopee.api.video.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.post_video}: the posting result per video.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PostVideoResult {

    /** The videos that were posted successfully. */
    private List<SuccessEntry> successList;

    /** The videos that failed to post, with the reason. */
    private List<FailureEntry> failureList;

    public PostVideoResult() {
    }

    /** One successfully posted video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {

        /** The video_upload_id that was posted. */
        private String successVideoUploadId;

        /** The post id of the posted video. */
        private String postId;

        public SuccessEntry() {
        }
    }

    /** One video that failed to post. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {

        /** The failed video_upload_id. */
        private String failVideoUploadId;

        /** The failure reason. */
        private String failedReason;

        public FailureEntry() {
        }
    }
}