package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.category_recommend}: recommend
 * categories for an item by name and cover image.
 */
@Builder(builderClassName = "Builder")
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

    private CategoryRecommendRequest(String globalItemName, String globalProductCoverImage) {
        this.globalItemName = globalItemName;
        this.globalProductCoverImage = globalProductCoverImage;
        validate();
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
}