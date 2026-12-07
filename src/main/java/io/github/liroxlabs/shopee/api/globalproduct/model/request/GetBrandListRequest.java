package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_brand_list}: list the brands
 * of a category (page size 1..100).
 */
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

    private GetBrandListRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.categoryId = b.categoryId;
        this.status = b.status;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer offset;
        private Integer pageSize;
        private Long categoryId;
        private Integer status;

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        public GetBrandListRequest build() {
            GetBrandListRequest request = new GetBrandListRequest(this);
            request.validate();
            return request;
        }
    }
}