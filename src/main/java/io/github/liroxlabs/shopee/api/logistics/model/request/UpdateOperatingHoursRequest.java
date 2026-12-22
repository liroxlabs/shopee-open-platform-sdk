package io.github.liroxlabs.shopee.api.logistics.model.request;

import io.github.liroxlabs.shopee.api.logistics.model.common.SpecialOperatingHoursEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.WeeklyOperatingHoursEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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
@Builder(builderClassName = "Builder")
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

    private UpdateOperatingHoursRequest(
            WeeklyOperatingHoursEntry regularOperatingHour,
            SpecialOperatingHoursEntry specialOperatingHour,
            WeeklyOperatingHoursEntry instantOperatingHour,
            WeeklyOperatingHoursEntry shopCollectionOperatingHour) {
        this.regularOperatingHour = regularOperatingHour;
        this.specialOperatingHour = specialOperatingHour;
        this.instantOperatingHour = instantOperatingHour;
        this.shopCollectionOperatingHour = shopCollectionOperatingHour;
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /** The operating hours of one day (or public holiday). */

    /** The weekly operating hours of one hour category. */

    /** The special operating hours to create/update. */

    /** The operating hours of one special date. */
}
