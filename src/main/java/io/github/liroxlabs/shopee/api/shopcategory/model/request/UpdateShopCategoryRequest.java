package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.update_shop_category}
 * ({@code POST /api/v2/shop_category/update_shop_category}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopCategoryRequest {

    private Long shopCategoryId;

    /** ShopCategory's name. */
    private String name;

    /** ShopCategory's sort weight. */
    private Integer sortWeight;

    /** NORMAL / INACTIVE / DELETED. */
    private String status;

    private UpdateShopCategoryRequest(Builder b) {
        this.shopCategoryId = b.shopCategoryId;
        this.name = b.name;
        this.sortWeight = b.sortWeight;
        this.status = b.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_category_id", shopCategoryId);
        m.put("name", name);
        m.put("sort_weight", sortWeight);
        m.put("status", status);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (sortWeight == null) {
            throw new IllegalArgumentException("sortWeight is required");
        }
        if (status == null
                || !status.matches("NORMAL|INACTIVE|DELETED")) {
            throw new IllegalArgumentException(
                    "status is required (NORMAL/INACTIVE/DELETED)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopCategoryId;
        private String name;
        private Integer sortWeight;
        private String status;

        public Builder shopCategoryId(Long shopCategoryId) {
            this.shopCategoryId = shopCategoryId;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder sortWeight(Integer sortWeight) {
            this.sortWeight = sortWeight;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public UpdateShopCategoryRequest build() {
            UpdateShopCategoryRequest request = new UpdateShopCategoryRequest(this);
            request.validate();
            return request;
        }
    }
}