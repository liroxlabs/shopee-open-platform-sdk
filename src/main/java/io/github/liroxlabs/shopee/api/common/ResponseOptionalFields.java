package io.github.liroxlabs.shopee.api.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Optional response fields of list-type APIs (e.g.
 * {@code v2.order.get_order_list}). Request {@code order_status} to have
 * the status returned per order.
 * @author lizhibao
 */
public enum ResponseOptionalFields {

    @JsonProperty("order_status")
    ORDER_STATUS("order_status");

    private final String value;

    ResponseOptionalFields(String value) {
        this.value = value;
    }

    /** Wire value sent to the API. */
    public String value() {
        return value;
    }
}