package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: AddItemResult, GetItemBaseInfoResult, GetModelListResult, UpdateItemResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DimensionEntry {

    /** Package width. */
    private Integer packageWidth;

    /** Package length. */
    private Integer packageLength;

    /** Package height. */
    private Integer packageHeight;

}
