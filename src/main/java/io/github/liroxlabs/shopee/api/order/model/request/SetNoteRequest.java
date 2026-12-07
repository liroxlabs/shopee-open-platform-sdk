package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.set_note}
 * ({@code POST /api/v2/order/set_note}).
 * Sets the seller's note for an order (an empty string clears it).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class SetNoteRequest {

    private final String orderSn;
    private final String note;

    private SetNoteRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.note = b.note;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String orderSn;
        private String note;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        /** Required: the note for the seller's own reference (empty string clears it). */
        public Builder note(String note) {
            this.note = note;
            return this;
        }

        public SetNoteRequest build() {
            SetNoteRequest request = new SetNoteRequest(this);
            request.validate();
            return request;
        }
    }
}