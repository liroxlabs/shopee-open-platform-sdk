package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_size_chart_list}
 * ({@code GET /api/v2/product/get_size_chart_list}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetSizeChartListRequest {

    private final long categoryId;
    private final int pageSize;
    private final String cursor;

    private GetSizeChartListRequest(Builder b) {
        this.categoryId = b.categoryId;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor == null ? "" : b.cursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("category_id", String.valueOf(categoryId));
        m.put("page_size", String.valueOf(pageSize));
        m.put("cursor", cursor);
        return m;
    }

    public void validate() {
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (pageSize < 1 || pageSize > 50) {
            throw new IllegalArgumentException("pageSize must be between 1 and 50");
        }
    }

    public static final class Builder {

        private long categoryId;
        private int pageSize;
        private String cursor;

        /** Required: category id under this shop. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /** Required: page size, max 50. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Optional: pagination cursor (default empty). */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetSizeChartListRequest build() {
            GetSizeChartListRequest request = new GetSizeChartListRequest(this);
            request.validate();
            return request;
        }
    }
}