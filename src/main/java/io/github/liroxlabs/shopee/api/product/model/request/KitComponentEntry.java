package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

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