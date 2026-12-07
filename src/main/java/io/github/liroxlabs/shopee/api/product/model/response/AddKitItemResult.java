package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.add_kit_item}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddKitItemResult {

    /** Id of the created kit item. */
    private Long itemId;
}