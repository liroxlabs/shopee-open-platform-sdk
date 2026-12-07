package io.github.liroxlabs.shopee.api.mediaspace.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.media_space.init_video_upload}
 * ({@code POST /api/v2/media_space/init_video_upload}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitVideoUploadResult {

    /**
     * The identifier of this upload session, used in the following video
     * upload requests and item creating and/or updating.
     */
    private String videoUploadId;
}