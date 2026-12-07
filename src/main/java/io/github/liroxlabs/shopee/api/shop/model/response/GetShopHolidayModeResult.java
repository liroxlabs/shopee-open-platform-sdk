package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.get_shop_holiday_mode}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopHolidayModeResult {

    /** Whether holiday mode is ON. */
    private Boolean holidayModeOn;

    /** Last modification time of the holiday mode. */
    private Long holidayModeMtime;

    /** 1 = Partial Holiday, 0 = Full Holiday. */
    private Integer holidayModeType;

    /** Holiday start time (Unix seconds). */
    private Long holidayModeStartTime;

    /** Holiday end time (Unix seconds). */
    private Long holidayModeEndTime;

    /** Description of the holiday. */
    private String holidayModeDescription;

    /** Debug message. */
    private String debugMsg;
}