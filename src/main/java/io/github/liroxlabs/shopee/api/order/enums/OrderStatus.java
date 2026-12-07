package io.github.liroxlabs.shopee.api.order.enums;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Order status of {@code v2.order.get_order_list} - used as a request filter
 * (one value per call) and returned in list items when
 * {@code response_optional_fields=order_status} is requested.
 *
 * <p>{@link #PENDING} only appears when {@code request_order_status_pending=true};
 * {@link #UNKNOWN} is the fallback for values added by future API versions
 * (deserialization never fails on unknown statuses).
 * @author lizhibao
 */
public enum OrderStatus {

    @JsonProperty("UNPAID")
    UNPAID("UNPAID"),

    @JsonProperty("READY_TO_SHIP")
    READY_TO_SHIP("READY_TO_SHIP"),

    @JsonProperty("PROCESSED")
    PROCESSED("PROCESSED"),

    @JsonProperty("SHIPPED")
    SHIPPED("SHIPPED"),

    @JsonProperty("COMPLETED")
    COMPLETED("COMPLETED"),

    @JsonProperty("IN_CANCEL")
    IN_CANCEL("IN_CANCEL"),

    @JsonProperty("CANCELLED")
    CANCELLED("CANCELLED"),

    @JsonProperty("INVOICE_PENDING")
    INVOICE_PENDING("INVOICE_PENDING"),

    @JsonProperty("PENDING")
    PENDING("PENDING"),

    @JsonEnumDefaultValue
    UNKNOWN(null);

    private final String value;

    OrderStatus(String value) {
        this.value = value;
    }

    /** Wire value; null for {@link #UNKNOWN}. */
    public String value() {
        return value;
    }
}