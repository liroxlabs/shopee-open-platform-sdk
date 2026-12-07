package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One component (item / model) of a kit model.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitComponentEntry {

    /** Required: id of the item that composes this kit model. */
    private Long componentItemId;

    /** Required: id of the model that composes this kit model. */
    private Long componentModelId;

    /** Required: amount of the item/model in this kit model. */
    private Integer quantity;

    /** Required: one kit item can only have one main component. */
    private Boolean mainComponent;
}