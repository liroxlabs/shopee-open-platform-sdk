package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.generate_income_statement}
 * ({@code GET /api/v2/payment/generate_income_statement}).
 */
@Builder(builderClassName = "Builder")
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

    private GenerateIncomeStatementRequest(
            Long releaseTimeFrom,
            Long releaseTimeTo,
            Integer statementType) {
        this.releaseTimeFrom = releaseTimeFrom;
        this.releaseTimeTo = releaseTimeTo;
        this.statementType = statementType;
        validate();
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
}