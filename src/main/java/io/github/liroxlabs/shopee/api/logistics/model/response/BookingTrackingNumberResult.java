package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Flat (no {@code response} envelope) result of
 * {@code v2.logistics.get_booking_tracking_number}: the tracking number
 * sits at the top level next to error/message/request_id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingTrackingNumberResult {

    /** The tracking number of the booking. */
    private String trackingNumber;
}