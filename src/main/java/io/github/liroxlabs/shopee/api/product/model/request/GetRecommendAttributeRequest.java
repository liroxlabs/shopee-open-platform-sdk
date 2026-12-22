package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_recommend_attribute}
 * ({@code GET /api/v2/product/get_recommend_attribute}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetRecommendAttributeRequest {

    private final String itemName;
    private final String coverImageId;
    private final long categoryId;

    private GetRecommendAttributeRequest(
            final String itemName,
            final String coverImageId,
            final long categoryId) {
        this.itemName = itemName;
        this.coverImageId = coverImageId;
        this.categoryId = categoryId;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("item_name", itemName);
        if (coverImageId != null && !coverImageId.isEmpty()) {
            m.put("cover_image_id", coverImageId);
        }
        m.put("category_id", String.valueOf(categoryId));
        return m;
    }

    public void validate() {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
    }
}