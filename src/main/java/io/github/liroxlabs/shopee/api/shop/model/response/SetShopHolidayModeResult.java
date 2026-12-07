package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.set_shop_holiday_mode}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetShopHolidayModeResult {

    /** Debug message. */
    private String debugMsg;
}