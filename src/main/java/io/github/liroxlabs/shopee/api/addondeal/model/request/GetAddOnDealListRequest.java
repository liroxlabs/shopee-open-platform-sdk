package io.github.liroxlabs.shopee.api.addondeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.get_add_on_deal_list}
 * ({@code GET /api/v2/add_on_deal/get_add_on_deal_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddOnDealListRequest {

    /** Maximum allowed page number. */
    public static final int MAX_PAGE_NO = 1000;

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 100;

    /** all / upcoming / ongoing / expired. */
    private String promotionStatus;

    private Integer pageNo;

    private Integer pageSize;

    private GetAddOnDealListRequest(String promotionStatus, Integer pageNo, Integer pageSize) {
        this.promotionStatus = promotionStatus;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("promotion_status", promotionStatus);
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (promotionStatus == null
                || !promotionStatus.matches("all|upcoming|ongoing|expired")) {
            throw new IllegalArgumentException(
                    "promotionStatus is required (all/upcoming/ongoing/expired)");
        }
        if (pageNo == null || pageNo < 1 || pageNo > MAX_PAGE_NO) {
            throw new IllegalArgumentException(
                    "pageNo is required (1.." + MAX_PAGE_NO + ")");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
    }
}