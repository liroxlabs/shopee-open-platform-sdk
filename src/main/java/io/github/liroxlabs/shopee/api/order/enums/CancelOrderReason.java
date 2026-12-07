package io.github.liroxlabs.shopee.api.order.enums;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Reason a seller wants to cancel an order
 * ({@code v2.order.cancel_order}, parameter {@code cancel_reason}).
 */
public enum CancelOrderReason {

    @JsonProperty("OUT_OF_STOCK")
    OUT_OF_STOCK("OUT_OF_STOCK"),

    @JsonProperty("CUSTOMER_REQUEST")
    CUSTOMER_REQUEST("CUSTOMER_REQUEST"),

    /** Note: only applies for TW and MY. */
    @JsonProperty("UNDELIVERABLE_AREA")
    UNDELIVERABLE_AREA("UNDELIVERABLE_AREA"),

    @JsonProperty("COD_NOT_SUPPORTED")
    COD_NOT_SUPPORTED("COD_NOT_SUPPORTED"),

    @JsonEnumDefaultValue
    UNKNOWN(null);

    private final String value;

    CancelOrderReason(String value) {
        this.value = value;
    }

    /** Wire value; null for {@link #UNKNOWN}. */
    public String value() {
        return value;
    }
}