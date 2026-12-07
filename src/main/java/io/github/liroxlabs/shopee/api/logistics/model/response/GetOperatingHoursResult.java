package io.github.liroxlabs.shopee.api.logistics.model.response;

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
 * Result of {@code v2.logistics.get_operating_hours}
 * ({@code GET /api/v2/logistics/get_operating_hours}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOperatingHoursResult {

    /** Pickup Operating Hours / Preferred Pickup Hours. */
    private WeeklyOperatingHoursEntry regularOperatingHour;

    /** Instant Operating Hours. */
    private WeeklyOperatingHoursEntry instantOperatingHour;

    /** Special Operating Hours. */
    private SpecialOperatingHoursEntry specialOperatingHour;

    /** Shop Collection Operating Hours. */
    private WeeklyOperatingHoursEntry shopCollectionOperatingHour;

    /** The instant order cutoff time buffer list. */
    private List<CutoffTimeBufferEntry> instantOrderCutoffTimeBufferList;

    /** The operating hours of one day. */

    /** The weekly operating hours of one hour category. */

    /** The special operating hours. */

    /** The operating hours of one special date. */

    /** One instant order cutoff time buffer. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CutoffTimeBufferEntry {

        /** The service id, e.g. instant_prio, instant. */
        private String id;

        private String displayName;

        /** The buffer in minutes. */
        private Integer buffer;
    }
}
