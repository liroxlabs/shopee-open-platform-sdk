package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_booking_tracking_info}
 * ({@code GET /api/v2/logistics/get_booking_tracking_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingTrackingInfoResult {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    /** The Shopee logistics status of the booking. */
    private String logisticsStatus;

    /** The tracking info of the booking. */
    private List<BookingTrackingInfoEntry> trackingInfo;

    /** One tracking info item of the booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingTrackingInfoEntry {

        /** The update time (unix timestamp). */
        private Long updateTime;

        /** The description of the booking logistics tracking info. */
        private String description;

        /** The logistics status at this update. */
        private String logisticsStatus;
    }
}