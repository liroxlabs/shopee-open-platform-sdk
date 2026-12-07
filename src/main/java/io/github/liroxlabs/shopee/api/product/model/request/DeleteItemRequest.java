package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.delete_item}
 * ({@code POST /api/v2/product/delete_item}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class DeleteItemRequest {

    private final long itemId;

    private DeleteItemRequest(Builder b) {
        this.itemId = b.itemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
    }

    public static final class Builder {

        private long itemId;

        /** Required: the identity of the product item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        public DeleteItemRequest build() {
            DeleteItemRequest request = new DeleteItemRequest(this);
            request.validate();
            return request;
        }
    }
}