package io.github.liroxlabs.shopee.api.fbs.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.fbs.query_br_shop_invoice_error}: lists the failed
 * FBS invoice requests of the shop (BR), paginated.
 */
@Builder(builderClassName = "Builder")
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

    private QueryBrShopInvoiceErrorRequest(Integer pageNo, Integer pageSize) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        validate();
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
}