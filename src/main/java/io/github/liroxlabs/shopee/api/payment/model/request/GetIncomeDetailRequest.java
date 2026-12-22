package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_income_detail}
 * ({@code GET /api/v2/payment/get_income_detail}).
 */
@Builder(builderClassName = "Builder")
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

    private GetIncomeDetailRequest(
            String dateFrom,
            String dateTo,
            Integer incomeStatus,
            String cursor,
            Long pageSize) {
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.incomeStatus = incomeStatus;
        this.cursor = cursor;
        this.pageSize = pageSize;
        validate();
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
}