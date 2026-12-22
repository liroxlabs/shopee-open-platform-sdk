package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_kit_item_limit}
 * ({@code GET /api/v2/product/get_kit_item_limit}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetKitItemLimitRequest {

    private final long categoryId;

    private GetKitItemLimitRequest(final long categoryId) {
        this.categoryId = categoryId;
        validate();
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
}