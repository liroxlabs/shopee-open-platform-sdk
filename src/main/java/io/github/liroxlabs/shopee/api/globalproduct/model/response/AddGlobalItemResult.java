package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.add_global_item}: the id of the
 * added global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddGlobalItemResult {

    /** Id of added global item. */
    private Long globalItemId;
}