package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_recommend_attribute}
 * ({@code GET /api/v2/product/get_recommend_attribute}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetRecommendAttributeRequest {

    private final String itemName;
    private final String coverImageId;
    private final long categoryId;

    private GetRecommendAttributeRequest(Builder b) {
        this.itemName = b.itemName;
        this.coverImageId = b.coverImageId;
        this.categoryId = b.categoryId;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String itemName;
        private String coverImageId;
        private long categoryId;

        /** Required: name of the item. */
        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        /** Optional: cover image id of the item. */
        public Builder coverImageId(String coverImageId) {
            this.coverImageId = coverImageId;
            return this;
        }

        /** Required: id of the category. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public GetRecommendAttributeRequest build() {
            GetRecommendAttributeRequest request = new GetRecommendAttributeRequest(this);
            request.validate();
            return request;
        }
    }
}