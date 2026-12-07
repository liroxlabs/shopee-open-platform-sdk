package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_brand_list}
 * ({@code GET /api/v2/product/get_brand_list}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetBrandListRequest {

    private final long offset;
    private final int pageSize;
    private final long categoryId;
    private final int status;
    private final String language;

    private GetBrandListRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.categoryId = b.categoryId;
        this.status = b.status;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long offset;
        private int pageSize;
        private long categoryId;
        private int status;
        private String language;

        /** Starting entry of this call (default 0). */
        public Builder offset(long offset) {
            this.offset = offset;
            return this;
        }

        /** Entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Required: category to list brands for. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /** Required: 1 = normal brand, 2 = pending brand. */
        public Builder status(int status) {
            this.status = status;
            return this;
        }

        /** Required, e.g. {@code zh-hans}. */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetBrandListRequest build() {
            GetBrandListRequest request = new GetBrandListRequest(this);
            request.validate();
            return request;
        }
    }
}