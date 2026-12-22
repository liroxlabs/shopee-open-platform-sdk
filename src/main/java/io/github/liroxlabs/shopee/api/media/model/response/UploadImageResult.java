package io.github.liroxlabs.shopee.api.media.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.media.upload_image}: the uploaded image(s) with
 * their Shopee-hosted URLs.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadImageResult {

    /** The list of uploaded images. */
    private List<ImageEntry> imageList;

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