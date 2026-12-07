package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.add_model}
 * ({@code POST /api/v2/product/add_model}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class AddModelRequest {

    private final long itemId;
    private final List<AddModelEntry> modelList;

    private AddModelRequest(Builder b) {
        this.itemId = b.itemId;
        this.modelList = b.modelList;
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
        if (modelList == null || modelList.isEmpty() || modelList.size() > 50) {
            throw new IllegalArgumentException("modelList length must be between 1 and 50");
        }
        for (AddModelEntry entry : modelList) {
            if (entry == null) {
                throw new IllegalArgumentException("modelList must not contain null entries");
            }
            entry.validate();
        }
    }

    public static final class Builder {

        private long itemId;
        private List<AddModelEntry> modelList;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: 1-50 models to add. */
        public Builder modelList(List<AddModelEntry> modelList) {
            this.modelList = modelList;
            return this;
        }

        public AddModelRequest build() {
            AddModelRequest request = new AddModelRequest(this);
            request.validate();
            return request;
        }
    }
}