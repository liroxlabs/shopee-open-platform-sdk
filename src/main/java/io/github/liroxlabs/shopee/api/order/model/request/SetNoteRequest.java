package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.set_note}
 * ({@code POST /api/v2/order/set_note}).
 * Sets the seller's note for an order (an empty string clears it).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class SetNoteRequest {

    private final String orderSn;
    private final String note;

    private SetNoteRequest(final String orderSn, final String note) {
        this.orderSn = orderSn;
        this.note = note;
        validate();
    }

    /** The request as its JSON payload. */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (note == null) {
            throw new IllegalArgumentException("note is required (empty string clears it)");
        }
    }
}