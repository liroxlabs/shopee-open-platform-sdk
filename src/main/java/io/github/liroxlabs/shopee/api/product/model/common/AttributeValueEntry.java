package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: AddItemResult, GetItemBaseInfoResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AttributeValueEntry {

    /** Original name of the attribute value. */
    private String originalValueName;

    /** Attribute value ID. */
    private Long valueId;

    /** Unit of the attribute value. */
    private String valueUnit;

    public AttributeValueEntry() {
    }
}
