package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.update_operating_hours}
 * ({@code POST /api/v2/logistics/update_operating_hours}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateOperatingHoursResult {

    /** The per-category update result. */
    private ResultListEntry resultList;

    /** The create/update result of one hour category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ResultListEntry {

        private HourUpdateResultEntry regularOperatingHour;

        private HourUpdateResultEntry specialOperatingHour;

        private HourUpdateResultEntry instantOperatingHour;

        private HourUpdateResultEntry shopCollectionOperatingHour;
    }

    /** The result of one category update. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class HourUpdateResultEntry {

        /** "Failed" on validation errors, blank otherwise. */
        private String status;

        /** The fail reason. */
        private String failMessage;
    }
}