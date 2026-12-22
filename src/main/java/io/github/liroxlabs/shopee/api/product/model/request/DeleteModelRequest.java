package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.delete_model}
 * ({@code POST /api/v2/product/delete_model}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class DeleteModelRequest {

    private final long itemId;
    private final long modelId;

    private DeleteModelRequest(final long itemId, final long modelId) {
        this.itemId = itemId;
        this.modelId = modelId;
        validate();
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
}