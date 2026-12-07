package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_income_detail}
 * ({@code GET /api/v2/payment/get_income_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeDetailRequest {

    /** Start date (YYYY-MM-DD) of the income reference period. */
    private String dateFrom;

    /** End date (YYYY-MM-DD); must be later than dateFrom. */
    private String dateTo;

    /**
     * Status of the seller income payout. Local: 1 = Released, 2 = Pending.
     * Cross-border: 0 = To Release, 1 = Released, 2 = Pending.
     */
    private Integer incomeStatus;

    /**
     * Pagination token for the next set of results; use an empty string
     * for the first request.
     */
    private String cursor;

    /** Number of income detail records to retrieve per page. */
    private Long pageSize;

    private GetIncomeDetailRequest(Builder b) {
        this.dateFrom = b.dateFrom;
        this.dateTo = b.dateTo;
        this.incomeStatus = b.incomeStatus;
        this.cursor = b.cursor;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("date_from", dateFrom);
        m.put("date_to", dateTo);
        m.put("income_status", String.valueOf(incomeStatus));
        m.put("cursor", cursor);
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (dateFrom == null || dateFrom.isEmpty()) {
            throw new IllegalArgumentException("dateFrom is required");
        }
        if (dateTo == null || dateTo.isEmpty()) {
            throw new IllegalArgumentException("dateTo is required");
        }
        if (incomeStatus == null) {
            throw new IllegalArgumentException("incomeStatus is required");
        }
        if (cursor == null) {
            throw new IllegalArgumentException("cursor is required (use \"\" for the first request)");
        }
        if (pageSize == null || pageSize < 1) {
            throw new IllegalArgumentException("pageSize must be >= 1");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String dateFrom;
        private String dateTo;
        private Integer incomeStatus;
        private String cursor;
        private Long pageSize;

        public Builder dateFrom(String dateFrom) {
            this.dateFrom = dateFrom;
            return this;
        }

        public Builder dateTo(String dateTo) {
            this.dateTo = dateTo;
            return this;
        }

        public Builder incomeStatus(Integer incomeStatus) {
            this.incomeStatus = incomeStatus;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetIncomeDetailRequest build() {
            GetIncomeDetailRequest request = new GetIncomeDetailRequest(this);
            request.validate();
            return request;
        }
    }
}