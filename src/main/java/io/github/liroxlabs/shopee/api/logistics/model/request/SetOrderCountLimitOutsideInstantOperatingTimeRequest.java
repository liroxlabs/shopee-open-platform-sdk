package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.set_order_count_limit_outside_instant_operating_time}
 * ({@code POST /api/v2/logistics/set_order_count_limit_outside_instant_operating_time}).
 */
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

    private SetOrderCountLimitOutsideInstantOperatingTimeRequest(Builder b) {
        this.isOrderLimitEnabled = b.isOrderLimitEnabled;
        this.orderCountLimit = b.orderCountLimit;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean isOrderLimitEnabled;
        private Long orderCountLimit;

        public Builder isOrderLimitEnabled(Boolean isOrderLimitEnabled) {
            this.isOrderLimitEnabled = isOrderLimitEnabled;
            return this;
        }

        public Builder orderCountLimit(Long orderCountLimit) {
            this.orderCountLimit = orderCountLimit;
            return this;
        }

        public SetOrderCountLimitOutsideInstantOperatingTimeRequest build() {
            SetOrderCountLimitOutsideInstantOperatingTimeRequest request =
                    new SetOrderCountLimitOutsideInstantOperatingTimeRequest(this);
            request.validate();
            return request;
        }
    }
}