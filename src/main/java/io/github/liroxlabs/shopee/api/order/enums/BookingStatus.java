package io.github.liroxlabs.shopee.api.order.enums;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Status of a booking (advance fulfilment order).
 * Used as the {@code booking_status} filter of
 * {@code v2.order.get_booking_list} and returned by the booking APIs.
 */
public enum BookingStatus {

    @JsonProperty("READY_TO_SHIP")
    READY_TO_SHIP("READY_TO_SHIP"),

    @JsonProperty("PROCESSED")
    PROCESSED("PROCESSED"),

    @JsonProperty("SHIPPED")
    SHIPPED("SHIPPED"),

    @JsonProperty("CANCELLED")
    CANCELLED("CANCELLED"),

    @JsonProperty("MATCHED")
    MATCHED("MATCHED"),

    @JsonEnumDefaultValue
    UNKNOWN(null);

    private final String value;

    BookingStatus(String value) {
        this.value = value;
    }

    /** Wire value; null for {@link #UNKNOWN}. */
    public String value() {
        return value;
    }
}