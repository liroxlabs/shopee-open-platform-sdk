package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_recommend_attribute}:
 * recommend attribute values for an item.
 */
@Builder(builderClassName = "Builder")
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

    private GetRecommendAttributeRequest(String globalItemName, Long categoryId, String coverImageId) {
        this.globalItemName = globalItemName;
        this.categoryId = categoryId;
        this.coverImageId = coverImageId;
        validate();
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
}