package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.category_recommend}: recommend
 * categories for an item by name and cover image.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CategoryRecommendRequest {

    /** Name of item (required). */
    private String globalItemName;

    /**
     * Cover image id returned by {@code v2.media_space.upload_image}
     * (ignored when empty).
     */
    private String globalProductCoverImage;

    private CategoryRecommendRequest(Builder b) {
        this.globalItemName = b.globalItemName;
        this.globalProductCoverImage = b.globalProductCoverImage;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_name", globalItemName);
        if (globalProductCoverImage != null) {
            m.put("global_product_cover_image", globalProductCoverImage);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemName == null || globalItemName.trim().isEmpty()) {
            throw new IllegalArgumentException("globalItemName is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String globalItemName;
        private String globalProductCoverImage;

        public Builder globalItemName(String globalItemName) {
            this.globalItemName = globalItemName;
            return this;
        }

        public Builder globalProductCoverImage(String globalProductCoverImage) {
            this.globalProductCoverImage = globalProductCoverImage;
            return this;
        }

        public CategoryRecommendRequest build() {
            CategoryRecommendRequest request =
                    new CategoryRecommendRequest(this);
            request.validate();
            return request;
        }
    }
}