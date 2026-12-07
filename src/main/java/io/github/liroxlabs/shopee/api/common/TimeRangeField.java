package io.github.liroxlabs.shopee.api.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Which timestamp field the {@code time_from} / {@code time_to} range filters on.
 *
 * <p>Shared across list-type APIs of different modules (e.g.
 * {@code v2.order.get_order_list}, {@code v2.order.get_booking_list}).
 * @author lizhibao
 */
public enum TimeRangeField {

    @JsonProperty("create_time")
    CREATE_TIME("create_time"),

    @JsonProperty("update_time")
    UPDATE_TIME("update_time");

    private final String value;

    TimeRangeField(String value) {
        this.value = value;
    }

    /** Wire value sent to the API. */
    public String value() {
        return value;
    }
}