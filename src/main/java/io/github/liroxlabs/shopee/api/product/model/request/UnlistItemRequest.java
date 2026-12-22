package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.unlist_item}
 * ({@code POST /api/v2/product/unlist_item}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code item_list} length
 * 1-50.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UnlistItemRequest {

    private final List<UnlistItemEntry> itemList;

    private UnlistItemRequest(final List<UnlistItemEntry> itemList) {
        this.itemList = itemList;
        validate();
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
}