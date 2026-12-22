package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.set_order_count_limit_outside_instant_operating_time}
 * ({@code POST /api/v2/logistics/set_order_count_limit_outside_instant_operating_time}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetOrderCountLimitOutsideInstantOperatingTimeRequest {

    /**
     * Whether a daily order count limit is applied to orders outside
     * Instant OPT (false = accept all without restriction).
     */
    private Boolean isOrderLimitEnabled;

    /**
     * Maximum orders accepted outside Instant OPT per day (0 = accept
     * none).
     */
    private Long orderCountLimit;

    private SetOrderCountLimitOutsideInstantOperatingTimeRequest(
            Boolean isOrderLimitEnabled,
            Long orderCountLimit) {
        this.isOrderLimitEnabled = isOrderLimitEnabled;
        this.orderCountLimit = orderCountLimit;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (isOrderLimitEnabled == null) {
            throw new IllegalArgumentException("isOrderLimitEnabled is required");
        }
        if (orderCountLimit == null || orderCountLimit < 0) {
            throw new IllegalArgumentException("orderCountLimit is required and must be >= 0");
        }
    }
}