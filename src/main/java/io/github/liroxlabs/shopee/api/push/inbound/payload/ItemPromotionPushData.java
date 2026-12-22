package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code item_promotion_push}
 * (mechanism code {@code 7}, Marketing Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/6">push-mechanism/6</a>.
 * Notifies promotion state changes (create / update / lock stock / finish …) of
 * an item or its variation.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ItemPromotionPushData {

    /** Shop id. */
    private Long shopId;

    /** Item id. */
    private Long itemId;

    /** Variation id (0 for item-level promotions). */
    private Long variationId;

    /** Promotion type, e.g. "flash_sale", "seller_discount", "bundle_discount". */
    private String promotionType;

    /** Promotion id. */
    private Long promotionId;

    /** Change action, e.g. "promo_lock_stock", "promo_create", "promo_update". */
    private String action;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** Promotion start time in epoch seconds. */
    private Long startTime;

    /** Promotion end time in epoch seconds. */
    private Long endTime;

    /** Reserved stock when the action concerns stock locking. */
    private Long reservedStock;
}