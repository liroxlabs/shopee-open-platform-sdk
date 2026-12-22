package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_income_report}
 * ({@code GET /api/v2/payment/get_income_report}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeReportRequest {

    /** The identifier for the income report file request. */
    private Long incomeReportId;

    private GetIncomeReportRequest(Long incomeReportId) {
        this.incomeReportId = incomeReportId;
        validate();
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
}