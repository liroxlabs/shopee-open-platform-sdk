package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_income_report}
 * ({@code GET /api/v2/payment/get_income_report}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeReportRequest {

    /** The identifier for the income report file request. */
    private Long incomeReportId;

    private GetIncomeReportRequest(Builder b) {
        this.incomeReportId = b.incomeReportId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("income_report_id", String.valueOf(incomeReportId));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (incomeReportId == null) {
            throw new IllegalArgumentException("incomeReportId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long incomeReportId;

        public Builder incomeReportId(Long incomeReportId) {
            this.incomeReportId = incomeReportId;
            return this;
        }

        public GetIncomeReportRequest build() {
            GetIncomeReportRequest request = new GetIncomeReportRequest(this);
            request.validate();
            return request;
        }
    }
}