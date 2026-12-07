package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.get_video_upload_result}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResultResult {

    /** Upload status: reported, successful or failed. */
    private String status;

    /** Video size. */
    private Integer size;

    /** Video height. */
    private Integer height;

    /** Video width. */
    private Integer width;

    /** Thumbnail url. */
    private String thumbnail;

    /** Video url. */
    private String video;

    /** Duration in milliseconds. */
    private Integer duration;
}