package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.get_shop_category_list}
 * ({@code GET /api/v2/shop_category/get_shop_category_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopCategoryListRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 100;

    /** Starts from 1. */
    private Integer pageNo;

    /** 1..100. */
    private Integer pageSize;

    private GetShopCategoryListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetShopCategoryListRequest build() {
            GetShopCategoryListRequest request = new GetShopCategoryListRequest(this);
            request.validate();
            return request;
        }
    }
}