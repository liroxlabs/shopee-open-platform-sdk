package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_size_chart_list}
 * ({@code GET /api/v2/product/get_size_chart_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetSizeChartListRequest {

    private final long categoryId;
    private final int pageSize;
    private final String cursor;

    private GetSizeChartListRequest(final long categoryId, final int pageSize, final String cursor) {
        this.categoryId = categoryId;
        this.pageSize = pageSize;
        this.cursor = cursor == null ? "" : cursor;
        validate();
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
}