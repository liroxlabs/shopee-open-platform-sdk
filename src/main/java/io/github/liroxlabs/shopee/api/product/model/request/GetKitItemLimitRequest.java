package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_kit_item_limit}
 * ({@code GET /api/v2/product/get_kit_item_limit}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetKitItemLimitRequest {

    private final long categoryId;

    private GetKitItemLimitRequest(Builder b) {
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

        /** Required: category id. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public GetKitItemLimitRequest build() {
            GetKitItemLimitRequest request = new GetKitItemLimitRequest(this);
            request.validate();
            return request;
        }
    }
}