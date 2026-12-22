package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.edit_video_info}: the edit result per video.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditVideoInfoResult {

    /** The video_upload_ids that were edited successfully. */
    private List<String> successList;

    /** The video_upload_ids that failed to edit, with the reason. */
    private List<FailureEntry> failureList;

    /** One video that failed to edit. */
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