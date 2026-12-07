package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.generate_income_statement}
 * ({@code GET /api/v2/payment/generate_income_statement}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateIncomeStatementRequest {

    /** The release_time_from must be Monday (weekly) or the 1st of a month. */
    private Long releaseTimeFrom;

    /**
     * The release_time_to must be Sunday (weekly) or the last day of a
     * month (monthly).
     */
    private Long releaseTimeTo;

    /**
     * STATEMENT_TYPE_WEEKLY = 1, STATEMENT_TYPE_MONTHLY = 2. Required for
     * local seller income statements.
     */
    private Integer statementType;

    private GenerateIncomeStatementRequest(Builder b) {
        this.releaseTimeFrom = b.releaseTimeFrom;
        this.releaseTimeTo = b.releaseTimeTo;
        this.statementType = b.statementType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("release_time_from", String.valueOf(releaseTimeFrom));
        m.put("release_time_to", String.valueOf(releaseTimeTo));
        m.put("statement_type", String.valueOf(statementType));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (releaseTimeFrom == null) {
            throw new IllegalArgumentException("releaseTimeFrom is required");
        }
        if (releaseTimeTo == null) {
            throw new IllegalArgumentException("releaseTimeTo is required");
        }
        if (statementType == null) {
            throw new IllegalArgumentException("statementType is required (1=weekly, 2=monthly)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long releaseTimeFrom;
        private Long releaseTimeTo;
        private Integer statementType;

        public Builder releaseTimeFrom(Long releaseTimeFrom) {
            this.releaseTimeFrom = releaseTimeFrom;
            return this;
        }

        public Builder releaseTimeTo(Long releaseTimeTo) {
            this.releaseTimeTo = releaseTimeTo;
            return this;
        }

        public Builder statementType(Integer statementType) {
            this.statementType = statementType;
            return this;
        }

        public GenerateIncomeStatementRequest build() {
            GenerateIncomeStatementRequest request =
                    new GenerateIncomeStatementRequest(this);
            request.validate();
            return request;
        }
    }
}