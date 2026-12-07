package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_income_overview}
 * ({@code GET /api/v2/payment/get_income_overview}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeOverviewRequest {

    /**
     * Status of the seller income payout. Local: 1 = Released, 2 = Pending.
     * Cross-border: 0 = To Release, 1 = Released, 2 = Pending.
     */
    private Integer incomeStatus;

    private GetIncomeOverviewRequest(Builder b) {
        this.incomeStatus = b.incomeStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("income_status", String.valueOf(incomeStatus));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (incomeStatus == null) {
            throw new IllegalArgumentException("incomeStatus is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer incomeStatus;

        public Builder incomeStatus(Integer incomeStatus) {
            this.incomeStatus = incomeStatus;
            return this;
        }

        public GetIncomeOverviewRequest build() {
            GetIncomeOverviewRequest request = new GetIncomeOverviewRequest(this);
            request.validate();
            return request;
        }
    }
}