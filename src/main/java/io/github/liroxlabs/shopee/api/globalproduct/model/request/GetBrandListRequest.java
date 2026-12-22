package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_brand_list}: list the brands
 * of a category (page size 1..100).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBrandListRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 100;

    /** Allowed brand status values: 1 = normal, 2 = pending. */
    public static final List<Integer> STATUSES = Arrays.asList(1, 2);

    /** Starting entry of the page (required, default 0). */
    private Integer offset;

    /** Page size (required, 1..100). */
    private Integer pageSize;

    /** ID of category (required). */
    private Long categoryId;

    /** Brand status: 1 = normal, 2 = pending (required). */
    private Integer status;

    private GetBrandListRequest(Integer offset, Integer pageSize, Long categoryId, Integer status) {
        this.offset = offset;
        this.pageSize = pageSize;
        this.categoryId = categoryId;
        this.status = status;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("offset", String.valueOf(offset));
        m.put("page_size", String.valueOf(pageSize));
        m.put("category_id", String.valueOf(categoryId));
        m.put("status", String.valueOf(status));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (offset == null || offset < 0) {
            throw new IllegalArgumentException("offset is required (>= 0)");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be at most " + MAX_PAGE_SIZE);
        }
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (status == null || !STATUSES.contains(status)) {
            throw new IllegalArgumentException(
                    "status must be one of " + STATUSES);
        }
    }
}