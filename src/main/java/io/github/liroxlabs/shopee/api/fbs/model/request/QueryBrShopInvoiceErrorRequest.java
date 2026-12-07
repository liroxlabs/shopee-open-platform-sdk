package io.github.liroxlabs.shopee.api.fbs.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.fbs.query_br_shop_invoice_error}: lists the failed
 * FBS invoice requests of the shop (BR), paginated.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrShopInvoiceErrorRequest {

    /** Maximum page size. */
    public static final int MAX_PAGE_SIZE = 100;

    /** The page number, starting from 1. */
    private Integer pageNo;

    /** The page size (max 100). */
    private Integer pageSize;

    private QueryBrShopInvoiceErrorRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /** @throws IllegalArgumentException when fields are out of range */
    public void validate() {
        if (pageNo != null && pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1: " + pageNo);
        }
        if (pageSize != null && (pageSize < 1 || pageSize > MAX_PAGE_SIZE)) {
            throw new IllegalArgumentException(
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE + ": " + pageSize);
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

        public QueryBrShopInvoiceErrorRequest build() {
            QueryBrShopInvoiceErrorRequest request = new QueryBrShopInvoiceErrorRequest(this);
            request.validate();
            return request;
        }
    }
}