package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code booking_trackingno_push}
 * (mechanism code {@code 24}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/27">push-mechanism/27</a>.
 * Notifies that a tracking number was assigned to a booking. The doc sample
 * is truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingTrackingnoPushData {

    /** Booking number. */
    private String bookingSn;

    /** Courier tracking number. */
    private String trackingNumber;
}