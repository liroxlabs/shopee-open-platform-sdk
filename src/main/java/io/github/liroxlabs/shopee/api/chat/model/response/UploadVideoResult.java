package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.upload_video}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadVideoResult {

    /** Unique id of the uploaded video (poll it with get_video_upload_result). */
    private String vid;
}