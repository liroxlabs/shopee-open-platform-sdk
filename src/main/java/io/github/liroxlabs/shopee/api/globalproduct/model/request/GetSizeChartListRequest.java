package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_size_chart_list}: list the
 * template size charts of a category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartListRequest {

    /** Category id (required). */
    private Long categoryId;

    /** Page size (required). */
    private Integer pageSize;

    /** Pagination cursor (empty on the first page). */
    private String cursor;

    private GetSizeChartListRequest(Builder b) {
        this.categoryId = b.categoryId;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("category_id", String.valueOf(categoryId));
        m.put("page_size", String.valueOf(pageSize));
        if (cursor != null && !cursor.isEmpty()) {
            m.put("cursor", cursor);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long categoryId;
        private Integer pageSize;
        private String cursor;

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetSizeChartListRequest build() {
            GetSizeChartListRequest request =
                    new GetSizeChartListRequest(this);
            request.validate();
            return request;
        }
    }
}