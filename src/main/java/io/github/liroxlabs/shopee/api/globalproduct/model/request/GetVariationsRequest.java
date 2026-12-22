package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_variations}: get the
 * standardise variations of a leaf category.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVariationsRequest {

    /** Leaf category id (required). */
    private Long categoryId;

    private GetVariationsRequest(Long categoryId) {
        this.categoryId = categoryId;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("category_id", String.valueOf(categoryId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
    }
}