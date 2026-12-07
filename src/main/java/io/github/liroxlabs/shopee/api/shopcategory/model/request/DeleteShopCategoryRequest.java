package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.delete_shop_category}
 * ({@code POST /api/v2/shop_category/delete_shop_category}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShopCategoryRequest {

    private Long shopCategoryId;

    private DeleteShopCategoryRequest(Builder b) {
        this.shopCategoryId = b.shopCategoryId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_category_id", shopCategoryId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopCategoryId;

        public Builder shopCategoryId(Long shopCategoryId) {
            this.shopCategoryId = shopCategoryId;
            return this;
        }

        public DeleteShopCategoryRequest build() {
            DeleteShopCategoryRequest request = new DeleteShopCategoryRequest(this);
            request.validate();
            return request;
        }
    }
}