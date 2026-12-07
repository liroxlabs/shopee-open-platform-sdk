package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_payout_detail}
 * ({@code GET /api/v2/payment/get_payout_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPayoutDetailRequest {

    /** Max page size. */
    public static final long MAX_PAGE_SIZE = 100L;

    /** Number of entries returned (max 100). */
    private Long pageSize;

    /** The page number (min 1, default 1). */
    private Long pageNo;

    /** Start time (maximum range 15 days). */
    private Long payoutTimeFrom;

    /** End time. */
    private Long payoutTimeTo;

    private GetPayoutDetailRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.pageNo = b.pageNo;
        this.payoutTimeFrom = b.payoutTimeFrom;
        this.payoutTimeTo = b.payoutTimeTo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_size", String.valueOf(pageSize));
        m.put("page_no", String.valueOf(pageNo));
        m.put("payout_time_from", String.valueOf(payoutTimeFrom));
        m.put("payout_time_to", String.valueOf(payoutTimeTo));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1");
        }
        if (payoutTimeFrom == null) {
            throw new IllegalArgumentException("payoutTimeFrom is required");
        }
        if (payoutTimeTo == null) {
            throw new IllegalArgumentException("payoutTimeTo is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long pageSize;
        private Long pageNo;
        private Long payoutTimeFrom;
        private Long payoutTimeTo;

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder payoutTimeFrom(Long payoutTimeFrom) {
            this.payoutTimeFrom = payoutTimeFrom;
            return this;
        }

        public Builder payoutTimeTo(Long payoutTimeTo) {
            this.payoutTimeTo = payoutTimeTo;
            return this;
        }

        public GetPayoutDetailRequest build() {
            GetPayoutDetailRequest request = new GetPayoutDetailRequest(this);
            request.validate();
            return request;
        }
    }
}