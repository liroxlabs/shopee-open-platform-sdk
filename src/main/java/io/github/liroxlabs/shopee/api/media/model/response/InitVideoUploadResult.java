package io.github.liroxlabs.shopee.api.media.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.media.init_video_upload}: the created upload task.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitVideoUploadResult {

    /** The unique upload session ID. */
    private String videoUploadId;

    /**
     * The size of each part: the video must be split into parts of exactly
     * this size for {@code v2.media.upload_video_part}, except the last
     * part of the file.
     */
    private Long partSize;

    public InitVideoUploadResult(String videoUploadId, Long partSize) {
        this.videoUploadId = videoUploadId;
        this.partSize = partSize;
    }
}