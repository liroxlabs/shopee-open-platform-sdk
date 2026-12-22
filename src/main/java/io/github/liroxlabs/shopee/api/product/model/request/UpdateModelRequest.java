package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.update_model}
 * ({@code POST /api/v2/product/update_model}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateModelRequest {

    private final long itemId;
    private final List<UpdateModelEntry> model;

    private UpdateModelRequest(final long itemId, final List<UpdateModelEntry> model) {
        this.itemId = itemId;
        this.model = model;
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
        if (model == null || model.isEmpty() || model.size() > 50) {
            throw new IllegalArgumentException("model length must be between 1 and 50");
        }
        for (UpdateModelEntry entry : model) {
            if (entry == null) {
                throw new IllegalArgumentException("model must not contain null entries");
            }
            entry.validate();
        }
    }
}