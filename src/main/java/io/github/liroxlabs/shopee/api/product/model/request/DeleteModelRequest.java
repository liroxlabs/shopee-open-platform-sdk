package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.delete_model}
 * ({@code POST /api/v2/product/delete_model}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class DeleteModelRequest {

    private final long itemId;
    private final long modelId;

    private DeleteModelRequest(Builder b) {
        this.itemId = b.itemId;
        this.modelId = b.modelId;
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
        if (modelId <= 0) {
            throw new IllegalArgumentException("modelId is required");
        }
    }

    public static final class Builder {

        private long itemId;
        private long modelId;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: id of the model. */
        public Builder modelId(long modelId) {
            this.modelId = modelId;
            return this;
        }

        public DeleteModelRequest build() {
            DeleteModelRequest request = new DeleteModelRequest(this);
            request.validate();
            return request;
        }
    }
}