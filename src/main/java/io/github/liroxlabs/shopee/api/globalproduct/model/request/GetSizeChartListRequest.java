package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_size_chart_list}: list the
 * template size charts of a category.
 */
@Builder(builderClassName = "Builder")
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

    private GetSizeChartListRequest(Long categoryId, Integer pageSize, String cursor) {
        this.categoryId = categoryId;
        this.pageSize = pageSize;
        this.cursor = cursor;
        validate();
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
}