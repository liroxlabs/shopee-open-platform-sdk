package io.github.liroxlabs.shopee.api.order.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How a seller handles a buyer's cancellation application
 * ({@code v2.order.handle_buyer_cancellation}, parameter {@code operation}).
 */
public enum CancellationOperation {

    /** Accept the buyer's cancellation. */
    @JsonProperty("ACCEPT")
    ACCEPT("ACCEPT"),

    /** Reject the buyer's cancellation. */
    @JsonProperty("REJECT")
    REJECT("REJECT");

    private final String value;

    CancellationOperation(String value) {
        this.value = value;
    }

    /** Wire value sent to the API. */
    public String value() {
        return value;
    }
}