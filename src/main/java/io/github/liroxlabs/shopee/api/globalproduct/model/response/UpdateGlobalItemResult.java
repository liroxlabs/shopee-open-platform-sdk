package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.update_global_item}: the id of the
 * updated global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateGlobalItemResult {

    /** Id of updated global item. */
    private Long globalItemId;
}