package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of
 * {@code v2.logistics.set_order_count_limit_outside_instant_operating_time}
 * ({@code POST /api/v2/logistics/set_order_count_limit_outside_instant_operating_time}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetOrderCountLimitOutsideInstantOperatingTimeResult {

    /** The update result: "succeed" or "failed". */
    private String updateResult;

    /**
     * Whether a daily order count limit is currently applied to orders
     * outside Instant OPT.
     */
    private Boolean isOrderLimitEnabled;

    /**
     * The configured daily order count limit (only when
     * isOrderLimitEnabled = true).
     */
    private Long orderCountLimit;
}