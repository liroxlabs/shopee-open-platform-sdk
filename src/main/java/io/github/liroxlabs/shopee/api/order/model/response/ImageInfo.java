package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Image info of a product (order / booking item lists).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ImageInfo {

    /**
     * The image url of the product. Defaults to the variation image; if the
     * model has no variation image, the item main image is used instead.
     */
    private String imageUrl;
}