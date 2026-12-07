package io.github.liroxlabs.shopee.api.addondeal.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the addondeal module.

 * <p>Extracted from identical nested definitions: AddAddOnDealMainItemRequest, UpdateAddOnDealMainItemRequest, AddOnDealMainItemResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MainItemEntry {

    /** Item ID. */
    private Long itemId;

    /** Item status. */
    private Integer status;

    public MainItemEntry() {
    }
}
