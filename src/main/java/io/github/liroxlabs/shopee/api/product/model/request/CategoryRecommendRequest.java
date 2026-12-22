package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.category_recommend}
 * ({@code GET /api/v2/product/category_recommend}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class CategoryRecommendRequest {

    private final String itemName;
    private final String productCoverImage;

    private CategoryRecommendRequest(final String itemName, final String productCoverImage) {
        this.itemName = itemName;
        this.productCoverImage = productCoverImage;
        validate();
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
}