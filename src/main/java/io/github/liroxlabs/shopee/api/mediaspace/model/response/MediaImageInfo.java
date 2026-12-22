package io.github.liroxlabs.shopee.api.mediaspace.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * The info of one uploaded image of the
 * {@code v2.media_space.upload_image} response (shared by the single-image
 * and the multi-image result shapes).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MediaImageInfo {

    /** Id of the image. */
    private String imageId;

    /** Image URL of each region. */
    private List<ImageUrlEntry> imageUrlList;

    /** One image URL of a region. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageUrlEntry {

        private String imageUrlRegion;

        private String imageUrl;
    }
}