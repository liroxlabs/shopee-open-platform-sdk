package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.ship_booking}
 * ({@code POST /api/v2/logistics/ship_booking}).
 *
 * <p>{@code pickup} / {@code dropoff} are only required when
 * get_booking_shipping_parameter returns the matching type under
 * {@code info_needed}; the fields should still be included in the call.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShipBookingRequest {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    /** The pickup info (only for pickup bookings). */
    private PickupShippingInfo pickup;

    /** The dropoff info (only for dropoff bookings). */
    private DropoffShippingInfo dropoff;

    private ShipBookingRequest(String bookingSn, PickupShippingInfo pickup, DropoffShippingInfo dropoff) {
        this.bookingSn = bookingSn;
        this.pickup = pickup;
        this.dropoff = dropoff;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the booking sn is missing
     */
    public void validate() {
        if (bookingSn == null || bookingSn.isEmpty()) {
            throw new IllegalArgumentException("bookingSn is required");
        }
    }
}