package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.get_discount}
 * ({@code GET /api/v2/discount/get_discount}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDiscountRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 100;

    private Long discountId;

    /** Starts from 1. */
    private Integer pageNo;

    /** 1..100. */
    private Integer pageSize;

    private GetDiscountRequest(Long discountId, Integer pageNo, Integer pageSize) {
        this.discountId = discountId;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("discount_id", String.valueOf(discountId));
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountId == null || discountId <= 0L) {
            throw new IllegalArgumentException("discountId is required");
        }
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
    }
}