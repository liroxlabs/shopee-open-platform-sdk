package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.add_model}
 * ({@code POST /api/v2/product/add_model}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class AddModelRequest {

    private final long itemId;
    private final List<AddModelEntry> modelList;

    private AddModelRequest(final long itemId, final List<AddModelEntry> modelList) {
        this.itemId = itemId;
        this.modelList = modelList;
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
}