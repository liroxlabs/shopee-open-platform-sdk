package io.github.liroxlabs.shopee.api.media.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.media.upload_image}: the uploaded image(s) with
 * their Shopee-hosted URLs.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadImageResult {

    /** The list of uploaded images. */
    private List<ImageEntry> imageList;

    public UploadImageResult() {
    }

    /** One uploaded image. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageEntry {

        /** The unique ID of the uploaded image. */
        private String imageId;

        /** The URL of the uploaded image. */
        private String imageUrl;

        public ImageEntry() {
        }
    }
}