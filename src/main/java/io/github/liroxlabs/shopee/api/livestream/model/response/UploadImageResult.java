package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.upload_image}: the Shopee-hosted url
 * of the uploaded image.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadImageResult {

    /** The image url. */
    private String imageUrl;

    public UploadImageResult(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}