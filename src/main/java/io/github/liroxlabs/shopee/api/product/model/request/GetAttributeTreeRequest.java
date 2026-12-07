package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_attribute_tree}
 * ({@code GET /api/v2/product/get_attribute_tree}).
 *
 * <p>{@code category_ids} is sent comma-separated
 * ({@code category_ids=1234,5678}), as in the official sample; max 20
 * categories per call.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetAttributeTreeRequest {

    private final List<Long> categoryIdList;
    private final String language;

    private GetAttributeTreeRequest(Builder b) {
        this.categoryIdList = b.categoryIdList;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < categoryIdList.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(categoryIdList.get(i));
        }
        m.put("category_ids", sb.toString());
        m.put("language", language);
        return m;
    }

    public void validate() {
        if (categoryIdList == null || categoryIdList.isEmpty() || categoryIdList.size() > 20) {
            throw new IllegalArgumentException("categoryIdList must contain 1-20 entries");
        }
        for (Long id : categoryIdList) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("categoryIdList entries must be positive");
            }
        }
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("language is required");
        }
    }

    public static final class Builder {

        private List<Long> categoryIdList;
        private String language;

        /** Required: 1-20 category ids. */
        public Builder categoryIdList(List<Long> categoryIdList) {
            this.categoryIdList = categoryIdList;
            return this;
        }

        public Builder categoryIdList(Long... categoryIdList) {
            return categoryIdList(categoryIdList == null ? null : java.util.Arrays.asList(categoryIdList));
        }

        /** Required, e.g. {@code en} / {@code zh-Hans}. */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetAttributeTreeRequest build() {
            GetAttributeTreeRequest request = new GetAttributeTreeRequest(this);
            request.validate();
            return request;
        }
    }
}