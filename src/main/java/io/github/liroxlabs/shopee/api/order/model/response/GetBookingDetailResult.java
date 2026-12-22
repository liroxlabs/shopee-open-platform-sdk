package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.order.get_booking_detail} (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingDetailResult {

    /** The list of bookings (one entry per requested booking_sn that was found). */
    private List<BookingDetail> bookingList;
}