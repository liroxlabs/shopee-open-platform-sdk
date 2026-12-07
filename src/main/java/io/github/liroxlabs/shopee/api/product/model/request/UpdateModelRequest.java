package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_model}
 * ({@code POST /api/v2/product/update_model}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateModelRequest {

    private final long itemId;
    private final List<UpdateModelEntry> model;

    private UpdateModelRequest(Builder b) {
        this.itemId = b.itemId;
        this.model = b.model;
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

    public static final class Builder {

        private long itemId;
        private List<UpdateModelEntry> model;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: 1-50 models to update. */
        public Builder model(List<UpdateModelEntry> model) {
            this.model = model;
            return this;
        }

        public UpdateModelRequest build() {
            UpdateModelRequest request = new UpdateModelRequest(this);
            request.validate();
            return request;
        }
    }
}