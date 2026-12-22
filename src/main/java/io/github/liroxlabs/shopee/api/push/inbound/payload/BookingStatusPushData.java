package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code booking_status_push}
 * (mechanism code {@code 23}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/26">push-mechanism/26</a>.
 * Notifies that a booking's status changed. The doc sample is truncated in
 * the source documentation; fields follow the Push Parameters table (test
 * fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingStatusPushData {

    /** Booking number. */
    private String bookingSn;

    /** New booking status, e.g. "PROCESSED". */
    private String bookingStatus;

    /** Change time in epoch seconds. */
    private Long updateTime;
}