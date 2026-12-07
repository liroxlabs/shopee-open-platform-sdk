package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.get_add_on_deal_list}
 * ({@code GET /api/v2/add_on_deal/get_add_on_deal_list}).
 */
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

    private GetAddOnDealListRequest(Builder b) {
        this.promotionStatus = b.promotionStatus;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String promotionStatus;
        private Integer pageNo;
        private Integer pageSize;

        public Builder promotionStatus(String promotionStatus) {
            this.promotionStatus = promotionStatus;
            return this;
        }

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetAddOnDealListRequest build() {
            GetAddOnDealListRequest request = new GetAddOnDealListRequest(this);
            request.validate();
            return request;
        }
    }
}