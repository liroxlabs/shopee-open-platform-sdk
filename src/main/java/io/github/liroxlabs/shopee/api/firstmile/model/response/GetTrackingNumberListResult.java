package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_tracking_number_list}: the
 * first-mile tracking numbers of a declare date range (paged by cursor).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingNumberListResult {

    /** Whether more entries exist beyond this page. */
    private Boolean more;

    /** The cursor for the next page when {@link #more} is true. */
    private String nextCursor;

    /** The tracking numbers of the current page. */
    private List<TrackingNumberEntry> firstMileTrackingNumberList;

    /** One first-mile tracking number. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TrackingNumberEntry {

        /** The first-mile tracking number. */
        private String firstMileTrackingNumber;

        /**
         * The logistics status of the bound orders (NOT_AVAILABLE,
         * INIT, ORDER_CREATED, PICKED_UP, DELIVERED, ...).
         */
        private String status;

        /** The declare date (YYYY-MM-DD). */
        private String declareDate;

        public TrackingNumberEntry() {
        }
    }
}