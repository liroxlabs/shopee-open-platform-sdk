package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code promotion_update_push}
 * (mechanism code {@code 9}, Marketing Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/7">push-mechanism/7</a>.
 * Notifies that a promotion's detail (time, stock, status …) changed.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PromotionUpdatePushData {

    /** Shop id. */
    private Long shopId;

    /** Promotion id. */
    private Long promotionId;

    /** Promotion type, e.g. "seller_discount". */
    private String promotionType;

    /** Promotion start time in epoch seconds. */
    private Long startTime;

    /** Promotion end time in epoch seconds. */
    private Long endTime;

    /** Change action, e.g. "promo_time_updated", "promo_stock_updated". */
    private String action;

    /** Item id the promotion applies to (0 for shop-level promotions). */
    private Long itemId;

    /** Variation id the promotion applies to (0 for item-level promotions). */
    private Long variationId;
}