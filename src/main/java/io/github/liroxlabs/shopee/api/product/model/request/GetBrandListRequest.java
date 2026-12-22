package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_brand_list}
 * ({@code GET /api/v2/product/get_brand_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetBrandListRequest {

    private final long offset;
    private final int pageSize;
    private final long categoryId;
    private final int status;
    private final String language;

    private GetBrandListRequest(
            final long offset,
            final int pageSize,
            final long categoryId,
            final int status,
            final String language) {
        this.offset = offset;
        this.pageSize = pageSize;
        this.categoryId = categoryId;
        this.status = status;
        this.language = language;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("offset", String.valueOf(offset));
        m.put("page_size", String.valueOf(pageSize));
        m.put("category_id", String.valueOf(categoryId));
        m.put("status", String.valueOf(status));
        m.put("language", language);
        return m;
    }

    public void validate() {
        if (offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (status != 1 && status != 2) {
            throw new IllegalArgumentException("status must be 1 (normal) or 2 (pending)");
        }
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("language is required");
        }
    }
}