package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_limit}
 * ({@code GET /api/v2/product/get_item_limit}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetItemLimitRequest {

    private final long categoryId;

    private GetItemLimitRequest(Builder b) {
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

        /** Required: the category whose limits are requested. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public GetItemLimitRequest build() {
            GetItemLimitRequest request = new GetItemLimitRequest(this);
            request.validate();
            return request;
        }
    }
}