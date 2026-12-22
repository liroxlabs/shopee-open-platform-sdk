package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_income_statement}
 * ({@code GET /api/v2/payment/get_income_statement}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeStatementRequest {

    /**
     * The identifier for the income statement file request (returned by
     * {@code v2.payment.generate_income_statement}).
     */
    private Long incomeStatementId;

    private GetIncomeStatementRequest(Long incomeStatementId) {
        this.incomeStatementId = incomeStatementId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("income_statement_id", String.valueOf(incomeStatementId));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (incomeStatementId == null) {
            throw new IllegalArgumentException("incomeStatementId is required");
        }
    }
}