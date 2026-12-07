package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.add_shop_category}
 * ({@code POST /api/v2/shop_category/add_shop_category}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddShopCategoryRequest {

    /** Maximum allowed sort weight. */
    public static final long MAX_SORT_WEIGHT = 2147483546L;

    /** ShopCategory's name. */
    private String name;

    /** ShopCategory's sort weight. */
    private Integer sortWeight;

    private AddShopCategoryRequest(Builder b) {
        this.name = b.name;
        this.sortWeight = b.sortWeight;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("name", name);
        m.put("sort_weight", sortWeight);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (sortWeight == null || sortWeight > MAX_SORT_WEIGHT) {
            throw new IllegalArgumentException(
                    "sortWeight is required (max " + MAX_SORT_WEIGHT + ")");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String name;
        private Integer sortWeight;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder sortWeight(Integer sortWeight) {
            this.sortWeight = sortWeight;
            return this;
        }

        public AddShopCategoryRequest build() {
            AddShopCategoryRequest request = new AddShopCategoryRequest(this);
            request.validate();
            return request;
        }
    }
}