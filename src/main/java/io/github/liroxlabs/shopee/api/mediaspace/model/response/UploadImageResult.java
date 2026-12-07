package io.github.liroxlabs.shopee.api.mediaspace.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.media_space.upload_image}
 * ({@code POST /api/v2/media_space/upload_image}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadImageResult {

    /** The info of the single uploaded image. */
    private MediaImageInfo imageInfo;

    /** The per-index results (multi-image uploads). */
    private List<ImageInfoListEntry> imageInfoList;

    /** One per-index image result. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageInfoListEntry {

        /** The index of the image. */
        private Integer id;

        /** Error type when this image's upload processing hit an error. */
        private String error;

        /** Detailed error message for this image. */
        private String message;

        /** The info of this image. */
        private MediaImageInfo imageInfo;
    }
}