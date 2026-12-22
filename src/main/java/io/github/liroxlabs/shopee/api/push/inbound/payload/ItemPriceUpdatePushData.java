package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code item_price_update_push}
 * (mechanism code {@code 22}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/25">push-mechanism/25</a>.
 * Notifies that a price field of an item/model changed, with old/new values.
 * The doc sample is truncated in the source documentation; fields follow the
 * Push Parameters table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ItemPriceUpdatePushData {

    /** Item id. */
    private Long itemId;

    /** Model id (0 for item-level price changes). */
    private Long modelId;

    /** Changed field, e.g. "original_price", "special_price". */
    private String updateField;

    /** Previous value. */
    private Double oldValue;

    /** New value. */
    private Double newValue;

    /** Change time in epoch seconds. */
    private Long updateTime;
}