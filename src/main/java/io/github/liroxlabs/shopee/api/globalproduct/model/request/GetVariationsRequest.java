package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_variations}: get the
 * standardise variations of a leaf category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVariationsRequest {

    /** Leaf category id (required). */
    private Long categoryId;

    private GetVariationsRequest(Builder b) {
        this.categoryId = b.categoryId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long categoryId;

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public GetVariationsRequest build() {
            GetVariationsRequest request = new GetVariationsRequest(this);
            request.validate();
            return request;
        }
    }
}