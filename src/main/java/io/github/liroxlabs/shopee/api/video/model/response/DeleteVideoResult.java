package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.delete_video}: the delete result per video.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteVideoResult {

    /** The videos that were deleted successfully. */
    private List<SuccessEntry> successList;

    /** The videos that failed to delete, with the reason. */
    private List<FailureEntry> failureList;

    /** One successfully deleted video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {

        /** The video_upload_id that was deleted. */
        private String successVideoUploadId;

        /** The post_id that was deleted. */
        private String successPostId;

        public SuccessEntry() {
        }
    }

    /** One video that failed to delete. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {

        /** The failed video_upload_id. */
        private String failVideoUploadId;

        /** The failed post_id. */
        private String failPostId;

        /** The failure reason. */
        private String failedReason;

        public FailureEntry() {
        }
    }
}