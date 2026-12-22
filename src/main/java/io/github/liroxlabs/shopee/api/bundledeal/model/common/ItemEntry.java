package io.github.liroxlabs.shopee.api.bundledeal.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the bundledeal module.

 * <p>Extracted from identical nested definitions: AddBundleDealItemRequest, UpdateBundleDealItemRequest.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ItemEntry {

    /** Item ID. */
    private Long itemId;

    /** Item status. */
    private Integer status;

}
