package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_category.get_item_list}
 * ({@code GET /api/v2/shop_category/get_item_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 1000;

    private Long shopCategoryId;

    /** 0..1000, default 20 on the server side. */
    private Integer pageSize;

    /** Starts from 0. */
    private Integer pageNo;

    private GetItemListRequest(Builder b) {
        this.shopCategoryId = b.shopCategoryId;
        this.pageSize = b.pageSize;
        this.pageNo = b.pageNo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("shop_category_id", String.valueOf(shopCategoryId));
        m.put("page_size", String.valueOf(pageSize));
        m.put("page_no", String.valueOf(pageNo));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
        if (pageSize == null || pageSize < 0 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (0.." + MAX_PAGE_SIZE + ")");
        }
        if (pageNo == null || pageNo < 0) {
            throw new IllegalArgumentException("pageNo is required (starts from 0)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopCategoryId;
        private Integer pageSize;
        private Integer pageNo;

        public Builder shopCategoryId(Long shopCategoryId) {
            this.shopCategoryId = shopCategoryId;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public GetItemListRequest build() {
            GetItemListRequest request = new GetItemListRequest(this);
            request.validate();
            return request;
        }
    }
}