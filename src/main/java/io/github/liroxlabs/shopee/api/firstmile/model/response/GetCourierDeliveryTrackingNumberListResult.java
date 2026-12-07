package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.get_courier_delivery_tracking_number_list}:
 * the courier delivery tracking numbers of a time range (paged by cursor).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryTrackingNumberListResult {

    /** Whether more entries exist beyond this page. */
    private Boolean more;

    /** The cursor for the next page when {@link #more} is true. */
    private String nextCursor;

    /** The tracking numbers of the current page. */
    private List<TrackingNumberEntry> trackingNumberList;

    public GetCourierDeliveryTrackingNumberListResult() {
    }

    /** One courier delivery tracking number. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TrackingNumberEntry {

        /** The binding id. */
        private String bindingId;

        /** The first-mile tracking number. */
        private String firstMileTrackingNumber;

        /**
         * The logistics status (CANCELED, CANCELING, DELIVERED, ...).
         */
        private String status;

        /** The reason when the status is CANCELED. */
        private String reason;

        /** The declare date (YYYY-MM-DD). */
        private String declareDate;

        public TrackingNumberEntry() {
        }
    }
}