package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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
public class PreOrderEntry {

    /** Days to ship for pre-order items. */
    private Integer daysToShip;

    /** Whether the item is a pre-order item. */
    private Boolean isPreOrder;

}
