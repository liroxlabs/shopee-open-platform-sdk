package io.github.liroxlabs.shopee.api.fbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.fbs.query_br_sku_block_status}: whether a product
 * is blocked from selling its warehouse stock (BR).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrSkuBlockStatusResult {

    /** The shop sku id (itemID_modelID). */
    private String shopSkuId;

    /** Whether the product is blocked. */
    private Boolean isBlock;

    /** The item id. */
    private Long shopItemId;

    /** The model id. */
    private Long shopModelId;

    /** The item name. */
    private String shopItemName;

    /** The model name. */
    private String shopModelName;

}