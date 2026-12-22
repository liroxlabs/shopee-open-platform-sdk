package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code fbs_br_block_shop_push}
 * (mechanism code {@code 34}, Fulfillment by Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/39">push-mechanism/39</a>.
 * Notifies that an FBS (Brazil) shop was blocked. The doc sample is truncated
 * in the source documentation; fields follow the Push Parameters table (test
 * fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FbsBrBlockShopPushData {

    /** Blocked shop id. */
    private Long shopId;
}