package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.set_item_tenure_info}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetItemTenureInfoResult {

    /** Item id that was updated successfully. */
    private Long itemId;
}