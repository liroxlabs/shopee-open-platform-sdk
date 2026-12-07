package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_variations}
 * ({@code GET /api/v2/product/get_variation_tree}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetVariationsRequest {

    private final long categoryId;

    private GetVariationsRequest(Builder b) {
        this.categoryId = b.categoryId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("category_id", String.valueOf(categoryId));
        return m;
    }

    public void validate() {
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
    }

    public static final class Builder {

        private long categoryId;

        /** Required: leaf category id. */
        public Builder categoryId(long categoryId) {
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