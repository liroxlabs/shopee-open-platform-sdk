package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code fbs_br_block_sku_push}
 * (mechanism code {@code 35}, Fulfillment by Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/40">push-mechanism/40</a>.
 * Notifies that an FBS (Brazil) SKU was blocked. The doc sample is truncated
 * in the source documentation; fields follow the Push Parameters table (test
 * fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FbsBrBlockSkuPushData {

    /** Blocked shop SKU id. */
    private String shopSkuId;

    /** Shop item id of the blocked SKU. */
    private Long shopItemId;

    /** Shop model id of the blocked SKU. */
    private Long shopModelId;

    /** Shop item name. */
    private String shopItemName;

    /** Shop model name. */
    private String shopModelName;
}