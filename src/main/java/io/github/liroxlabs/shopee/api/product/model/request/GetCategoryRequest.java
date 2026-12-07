package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_category}
 * ({@code GET /api/v2/product/get_category}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetCategoryRequest {

    private final String language;

    private GetCategoryRequest(Builder b) {
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("language", language);
        return m;
    }

    public void validate() {
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("language is required");
        }
    }

    public static final class Builder {

        private String language;

        /** Required, e.g. {@code zh-hans}; defaults to {@code en} per market if omitted server-side. */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetCategoryRequest build() {
            GetCategoryRequest request = new GetCategoryRequest(this);
            request.validate();
            return request;
        }
    }
}