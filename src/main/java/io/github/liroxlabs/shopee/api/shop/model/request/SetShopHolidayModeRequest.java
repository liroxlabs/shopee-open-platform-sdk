package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.set_shop_holiday_mode}
 * ({@code POST /api/v2/shop/set_shop_holiday_mode}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetShopHolidayModeRequest {

    /** Whether to enable holiday mode: true = ON, false = OFF. */
    private Boolean holidayModeOn;

    /**
     * Holiday type: 0 = Full holiday (buyers cannot place new orders),
     * 1 = Partial holiday.
     */
    private Integer holidayModeType;

    /** Holiday start time (Unix seconds, whole hour). */
    private Long holidayModeStartTime;

    /**
     * Holiday end time (Unix seconds); the value plus one second must be a
     * whole hour.
     */
    private Long holidayModeEndTime;

    /** Description of the holiday. */
    private String holidayModeDescription;

    private SetShopHolidayModeRequest(Builder b) {
        this.holidayModeOn = b.holidayModeOn;
        this.holidayModeType = b.holidayModeType;
        this.holidayModeStartTime = b.holidayModeStartTime;
        this.holidayModeEndTime = b.holidayModeEndTime;
        this.holidayModeDescription = b.holidayModeDescription;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing or
     *         the time range is invalid
     */
    public void validate() {
        if (holidayModeOn == null) {
            throw new IllegalArgumentException("holidayModeOn is required");
        }
        if (holidayModeType == null
                || (holidayModeType != 0 && holidayModeType != 1)) {
            throw new IllegalArgumentException(
                    "holidayModeType must be 0 (full) or 1 (partial)");
        }
        if (holidayModeStartTime == null) {
            throw new IllegalArgumentException("holidayModeStartTime is required");
        }
        if (holidayModeEndTime == null) {
            throw new IllegalArgumentException("holidayModeEndTime is required");
        }
        if (holidayModeEndTime <= holidayModeStartTime) {
            throw new IllegalArgumentException(
                    "holidayModeEndTime must be after holidayModeStartTime");
        }
        if (holidayModeDescription == null || holidayModeDescription.isEmpty()) {
            throw new IllegalArgumentException("holidayModeDescription is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean holidayModeOn;
        private Integer holidayModeType;
        private Long holidayModeStartTime;
        private Long holidayModeEndTime;
        private String holidayModeDescription;

        public Builder holidayModeOn(Boolean holidayModeOn) {
            this.holidayModeOn = holidayModeOn;
            return this;
        }

        public Builder holidayModeType(Integer holidayModeType) {
            this.holidayModeType = holidayModeType;
            return this;
        }

        public Builder holidayModeStartTime(Long holidayModeStartTime) {
            this.holidayModeStartTime = holidayModeStartTime;
            return this;
        }

        public Builder holidayModeEndTime(Long holidayModeEndTime) {
            this.holidayModeEndTime = holidayModeEndTime;
            return this;
        }

        public Builder holidayModeDescription(String holidayModeDescription) {
            this.holidayModeDescription = holidayModeDescription;
            return this;
        }

        public SetShopHolidayModeRequest build() {
            SetShopHolidayModeRequest request = new SetShopHolidayModeRequest(this);
            request.validate();
            return request;
        }
    }
}