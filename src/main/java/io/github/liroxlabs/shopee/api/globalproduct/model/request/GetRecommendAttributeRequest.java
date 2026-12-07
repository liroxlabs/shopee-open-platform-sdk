package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_recommend_attribute}:
 * recommend attribute values for an item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendAttributeRequest {

    /** Name of item (required). */
    private String globalItemName;

    /** ID of category (required). */
    private Long categoryId;

    /** ID of image. */
    private String coverImageId;

    private GetRecommendAttributeRequest(Builder b) {
        this.globalItemName = b.globalItemName;
        this.categoryId = b.categoryId;
        this.coverImageId = b.coverImageId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_name", globalItemName);
        m.put("category_id", String.valueOf(categoryId));
        if (coverImageId != null && !coverImageId.isEmpty()) {
            m.put("cover_image_id", coverImageId);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemName == null || globalItemName.trim().isEmpty()) {
            throw new IllegalArgumentException("globalItemName is required");
        }
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String globalItemName;
        private Long categoryId;
        private String coverImageId;

        public Builder globalItemName(String globalItemName) {
            this.globalItemName = globalItemName;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder coverImageId(String coverImageId) {
            this.coverImageId = coverImageId;
            return this;
        }

        public GetRecommendAttributeRequest build() {
            GetRecommendAttributeRequest request =
                    new GetRecommendAttributeRequest(this);
            request.validate();
            return request;
        }
    }
}