package io.github.liroxlabs.shopee.api.product.enums;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The lifecycle status of a product item (wire values as returned / accepted
 * by the {@code v2.product.*} APIs).
 *
 * <p>{@link #UNKNOWN} is the fallback for values added by future API versions
 * (deserialization never fails on unknown statuses).
 * @author lizhibao
 */
public enum ItemStatus {

    @JsonProperty("NORMAL")
    NORMAL("NORMAL"),

    @JsonProperty("BANNED")
    BANNED("BANNED"),

    @JsonProperty("UNLIST")
    UNLIST("UNLIST"),

    @JsonProperty("REVIEWING")
    REVIEWING("REVIEWING"),

    @JsonProperty("SELLER_DELETE")
    SELLER_DELETE("SELLER_DELETE"),

    @JsonProperty("SHOPEE_DELETE")
    SHOPEE_DELETE("SHOPEE_DELETE"),

    /** Fallback for unknown wire values (never sent). */
    @JsonEnumDefaultValue
    UNKNOWN(null);

    private final String value;

    ItemStatus(String value) {
        this.value = value;
    }

    /** Wire value sent to / received from the API (null for {@link #UNKNOWN}). */
    public String value() {
        return value;
    }
}