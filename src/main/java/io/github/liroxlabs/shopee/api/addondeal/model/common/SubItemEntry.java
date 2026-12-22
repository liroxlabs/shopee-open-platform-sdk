package io.github.liroxlabs.shopee.api.addondeal.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the addondeal module.

 * <p>Extracted from identical nested definitions: AddAddOnDealSubItemRequest, UpdateAddOnDealSubItemRequest.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SubItemEntry {

    /** Item ID. */
    private Long itemId;

    /** Model ID. */
    private Long modelId;

    /** Item status. */
    private Integer status;

    /** Input price of the sub item. */
    private Double subItemInputPrice;

    /** Purchase limit of the sub item. */
    private Integer subItemLimit;

}
