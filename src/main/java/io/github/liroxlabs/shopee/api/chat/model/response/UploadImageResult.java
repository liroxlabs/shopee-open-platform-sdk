package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.upload_image}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadImageResult {

    /** Full url of the uploaded image. */
    private String url;

    /** Thumbnail url of the uploaded image. */
    private String thumbnail;

    /** Image file service id. */
    private Long fileServerId;

    /** Thumbnail height. */
    private Integer thumbHeight;

    /** Thumbnail width. */
    private Integer thumbWidth;

    /** Image url hash. */
    private String urlHash;
}