package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.bundle_deal.delete_bundle_deal_item}
 * ({@code POST /api/v2/bundle_deal/delete_bundle_deal_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteBundleDealItemRequest {

    private Long bundleDealId;

    /** The items deleted from the bundle deal. */
    private List<ItemRefEntry> itemList;

    private DeleteBundleDealItemRequest(Builder b) {
        this.bundleDealId = b.bundleDealId;
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("bundle_deal_id", bundleDealId);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bundleDealId == null || bundleDealId < 1L) {
            throw new IllegalArgumentException("bundleDealId is required");
        }
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        for (ItemRefEntry item : itemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("itemList[].itemId is required");
            }
        }
    }

    /** Reference of one item to delete. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemRefEntry {

        private Long itemId;
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long bundleDealId;
        private List<ItemRefEntry> itemList;

        public Builder bundleDealId(Long bundleDealId) {
            this.bundleDealId = bundleDealId;
            return this;
        }

        public Builder itemList(List<ItemRefEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public DeleteBundleDealItemRequest build() {
            DeleteBundleDealItemRequest request = new DeleteBundleDealItemRequest(this);
            request.validate();
            return request;
        }
    }
}