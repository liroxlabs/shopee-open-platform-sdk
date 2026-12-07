package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_booking_shipping_parameter}
 * ({@code GET /api/v2/logistics/get_booking_shipping_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingParameterResult {

    /**
     * The parameters required based on the specific booking to Init
     * (use only the fields listed under info_needed).
     */
    private InfoNeededEntry infoNeeded;

    /** Logistics information for pickup mode bookings. */
    private PickupInfoEntry pickup;
}