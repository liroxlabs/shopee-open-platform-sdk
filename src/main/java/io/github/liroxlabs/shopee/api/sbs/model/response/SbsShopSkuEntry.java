package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shop-level SKU mapped to a warehouse SKU. Shared by the SBS report
 * responses (key shape: shop_sku_id / shop_item_id / shop_model_id).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SbsShopSkuEntry {

    /** The shop-level sku id (item_id _ model_id). */
    private String shopSkuId;

    /** The shop item id (item_id in the Product module). */
    private String shopItemId;

    /** The shop item-level model id. */
    private String shopModelId;

}