package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.logistics.model.common.DayOperatingHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpecialDayHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpecialOperatingHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.WeeklyOperatingHoursEntry;

/**
 * Request of {@code v2.logistics.update_operating_hours}
 * ({@code POST /api/v2/logistics/update_operating_hours}).
 *
 * <p>All four hour blocks are technically skippable (skip a block to
 * leave it unchanged); no field is strictly required.
 *
 * <p>NOTE: the doc's request tree spells the Thursday key of
 * {@code instant_operating_hour} as {@code thrusday} (typo); this SDK
 * uses {@code thursday}, consistent with the response wire format.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateOperatingHoursRequest {

    /** Pickup Operating Hours / Preferred Pickup Hours. */
    private WeeklyOperatingHoursEntry regularOperatingHour;

    /** Special Operating Hours (create/update). */
    private SpecialOperatingHoursEntry specialOperatingHour;

    /** Instant Operating Hours. */
    private WeeklyOperatingHoursEntry instantOperatingHour;

    /** Shop Collection Operating Hours. */
    private WeeklyOperatingHoursEntry shopCollectionOperatingHour;

    private UpdateOperatingHoursRequest(Builder b) {
        this.regularOperatingHour = b.regularOperatingHour;
        this.specialOperatingHour = b.specialOperatingHour;
        this.instantOperatingHour = b.instantOperatingHour;
        this.shopCollectionOperatingHour = b.shopCollectionOperatingHour;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /** The operating hours of one day (or public holiday). */

    /** The weekly operating hours of one hour category. */

    /** The special operating hours to create/update. */

    /** The operating hours of one special date. */

    /** Fluent builder. */
    public static final class Builder {

        private WeeklyOperatingHoursEntry regularOperatingHour;
        private SpecialOperatingHoursEntry specialOperatingHour;
        private WeeklyOperatingHoursEntry instantOperatingHour;
        private WeeklyOperatingHoursEntry shopCollectionOperatingHour;

        public Builder regularOperatingHour(WeeklyOperatingHoursEntry regularOperatingHour) {
            this.regularOperatingHour = regularOperatingHour;
            return this;
        }

        public Builder specialOperatingHour(SpecialOperatingHoursEntry specialOperatingHour) {
            this.specialOperatingHour = specialOperatingHour;
            return this;
        }

        public Builder instantOperatingHour(WeeklyOperatingHoursEntry instantOperatingHour) {
            this.instantOperatingHour = instantOperatingHour;
            return this;
        }

        public Builder shopCollectionOperatingHour(
                WeeklyOperatingHoursEntry shopCollectionOperatingHour) {
            this.shopCollectionOperatingHour = shopCollectionOperatingHour;
            return this;
        }

        public UpdateOperatingHoursRequest build() {
            return new UpdateOperatingHoursRequest(this);
        }
    }
}
