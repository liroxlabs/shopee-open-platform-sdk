package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_operating_hour_restrictions}
 * ({@code GET /api/v2/logistics/get_operating_hour_restrictions}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOperatingHourRestrictionsResult {

    /** Restrictions of Pickup Operating Hours / Preferred Pickup Hours. */
    private WeeklyRestrictionsEntry regularOperatingHourRestrictions;

    /** Restrictions of Instant Operating Hours. */
    private WeeklyRestrictionsEntry instantOperatingHourRestrictions;

    /** Restrictions of Special Operating Hours. */
    private SpecialRestrictionsEntry specialOperatingHourRestrictions;

    /** Restrictions of Shop Collection Operating Hours. */
    private WeeklyRestrictionsEntry shopCollectionOperatingHourRestrictions;

    /** The restrictions of a single day. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DayRestrictionEntry {

        /** If true, this day must be marked as open. */
        private Boolean mandatory;

        /** The minimum required operating hours on that day. */
        private Long minimumOperatingHour;

        /** The earliest allowed start time. */
        private String minimumStartTime;

        /** The latest allowed start time. */
        private String maximumStartTime;

        /** The earliest allowed end time. */
        private String minimumEndTime;

        /** The latest allowed end time. */
        private String maximumEndTime;

        /**
         * If true, the seller may set start_time 00:00 and end_time
         * 23:59 (24-hour operation).
         */
        private Boolean operating24HourToggle;
    }

    /** The weekly restrictions of one hour category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WeeklyRestrictionsEntry {

        /**
         * Minimum working days per week (Mon-Sun, excluding public
         * holiday).
         */
        private Long minimumWorkingDaysInWeek;

        /** The per-day restrictions. */
        private WorkingDayConfigEntry workingDayConfig;

        /** The per-day restrictions container. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class WorkingDayConfigEntry {

            private DayRestrictionEntry monday;

            private DayRestrictionEntry tuesday;

            private DayRestrictionEntry wednesday;

            private DayRestrictionEntry thursday;

            private DayRestrictionEntry friday;

            private DayRestrictionEntry saturday;

            private DayRestrictionEntry sunday;

            private DayRestrictionEntry publicHoliday;
        }
    }

    /** The special-day restrictions. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SpecialRestrictionsEntry {

        /** The restrictions for a special day. */
        private DayRestrictionEntry specialDay;
    }
}