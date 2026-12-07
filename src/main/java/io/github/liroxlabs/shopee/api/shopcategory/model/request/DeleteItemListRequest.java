package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.delete_item_list}
 * ({@code POST /api/v2/shop_category/delete_item_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteItemListRequest {

    /** Maximum number of items per request. */
    public static final int MAX_ITEM_COUNT = 100;

    private Long shopCategoryId;

    /** Shopee's unique identifiers of the items to delete. */
    private List<Long> itemList;

    private DeleteItemListRequest(Builder b) {
        this.shopCategoryId = b.shopCategoryId;
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_category_id", shopCategoryId);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        if (itemList.size() > MAX_ITEM_COUNT) {
            throw new IllegalArgumentException(
                    "itemList supports at most " + MAX_ITEM_COUNT + " items");
        }
        for (Long itemId : itemList) {
            if (itemId == null || itemId <= 0L) {
                throw new IllegalArgumentException("itemList entries must be item ids > 0");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopCategoryId;
        private List<Long> itemList;

        public Builder shopCategoryId(Long shopCategoryId) {
            this.shopCategoryId = shopCategoryId;
            return this;
        }

        public Builder itemList(List<Long> itemList) {
            this.itemList = itemList;
            return this;
        }

        public DeleteItemListRequest build() {
            DeleteItemListRequest request = new DeleteItemListRequest(this);
            request.validate();
            return request;
        }
    }
}