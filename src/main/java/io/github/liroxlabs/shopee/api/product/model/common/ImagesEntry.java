package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: AddItemResult, UpdateItemResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ImagesEntry {

    /** List of image IDs. */
    private List<String> imageIdList;

    /** List of image URLs. */
    private List<String> imageUrlList;

}
