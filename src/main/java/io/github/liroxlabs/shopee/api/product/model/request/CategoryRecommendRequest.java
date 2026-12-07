package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.category_recommend}
 * ({@code GET /api/v2/product/category_recommend}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class CategoryRecommendRequest {

    private final String itemName;
    private final String productCoverImage;

    private CategoryRecommendRequest(Builder b) {
        this.itemName = b.itemName;
        this.productCoverImage = b.productCoverImage;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("item_name", itemName);
        if (productCoverImage != null && !productCoverImage.isEmpty()) {
            m.put("product_cover_image", productCoverImage);
        }
        return m;
    }

    public void validate() {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
    }

    public static final class Builder {

        private String itemName;
        private String productCoverImage;

        /** Required: the item name to recommend categories for. */
        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        /** Optional: id of the product cover image. */
        public Builder productCoverImage(String productCoverImage) {
            this.productCoverImage = productCoverImage;
            return this;
        }

        public CategoryRecommendRequest build() {
            CategoryRecommendRequest request = new CategoryRecommendRequest(this);
            request.validate();
            return request;
        }
    }
}