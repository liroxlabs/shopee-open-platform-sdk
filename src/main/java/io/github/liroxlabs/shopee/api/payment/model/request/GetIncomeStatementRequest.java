package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_income_statement}
 * ({@code GET /api/v2/payment/get_income_statement}).
 */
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

    private GetIncomeStatementRequest(Builder b) {
        this.incomeStatementId = b.incomeStatementId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long incomeStatementId;

        public Builder incomeStatementId(Long incomeStatementId) {
            this.incomeStatementId = incomeStatementId;
            return this;
        }

        public GetIncomeStatementRequest build() {
            GetIncomeStatementRequest request = new GetIncomeStatementRequest(this);
            request.validate();
            return request;
        }
    }
}