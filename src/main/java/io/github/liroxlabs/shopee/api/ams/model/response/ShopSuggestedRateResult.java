package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_shop_suggested_rate}: the suggested
 * commission rate range of the whole shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopSuggestedRateResult {

    /** Minimum suggested commission rate; 1.1 means 1.1%. */
    private Float minRate;

    /** Maximum suggested commission rate; 1.2 means 1.2%. */
    private Float maxRate;
}