package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.unlist_item}
 * ({@code POST /api/v2/product/unlist_item}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code item_list} length
 * 1-50.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UnlistItemRequest {

    private final List<UnlistItemEntry> itemList;

    private UnlistItemRequest(Builder b) {
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemList == null || itemList.isEmpty() || itemList.size() > 50) {
            throw new IllegalArgumentException("itemList length must be between 1 and 50");
        }
        for (UnlistItemEntry entry : itemList) {
            if (entry == null) {
                throw new IllegalArgumentException("itemList must not contain null entries");
            }
            entry.validate();
        }
    }

    public static final class Builder {

        private List<UnlistItemEntry> itemList;

        /** Required: 1-50 items to list / unlist. */
        public Builder itemList(List<UnlistItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public UnlistItemRequest build() {
            UnlistItemRequest request = new UnlistItemRequest(this);
            request.validate();
            return request;
        }
    }
}