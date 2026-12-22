package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.get_discount_list}
 * ({@code GET /api/v2/discount/get_discount_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDiscountListRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 100;

    /** Status filter: upcoming / ongoing / expired / all. */
    private String discountStatus;

    /** Starts from 1. */
    private Integer pageNo;

    /** 1..100. */
    private Integer pageSize;

    private Long updateTimeFrom;

    private Long updateTimeTo;

    private GetDiscountListRequest(
            String discountStatus,
            Integer pageNo,
            Integer pageSize,
            Long updateTimeFrom,
            Long updateTimeTo) {
        this.discountStatus = discountStatus;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.updateTimeFrom = updateTimeFrom;
        this.updateTimeTo = updateTimeTo;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("discount_status", discountStatus);
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("update_time_from", String.valueOf(updateTimeFrom));
        m.put("update_time_to", String.valueOf(updateTimeTo));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountStatus == null
                || !discountStatus.matches("upcoming|ongoing|expired|all")) {
            throw new IllegalArgumentException(
                    "discountStatus is required (upcoming/ongoing/expired/all)");
        }
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
        if (updateTimeFrom == null || updateTimeFrom <= 0L) {
            throw new IllegalArgumentException("updateTimeFrom is required");
        }
        if (updateTimeTo == null || updateTimeTo <= 0L) {
            throw new IllegalArgumentException("updateTimeTo is required");
        }
        if (updateTimeTo <= updateTimeFrom) {
            throw new IllegalArgumentException("updateTimeTo must be later than updateTimeFrom");
        }
    }
}