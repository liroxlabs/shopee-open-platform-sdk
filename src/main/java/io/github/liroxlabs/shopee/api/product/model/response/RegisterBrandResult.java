package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.register_brand}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RegisterBrandResult {

    /** The identity of the registered brand. */
    private Long brandId;

    /** Brand name. */
    private String originalBrandName;
}