package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.generate_kit_image}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateKitImageResult {

    /** Generated kit image. */
    private String kitImage;
}