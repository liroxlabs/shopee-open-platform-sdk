package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_income_overview}
 * ({@code GET /api/v2/payment/get_income_overview}).
 */
@Builder(builderClassName = "Builder")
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

    private GetIncomeOverviewRequest(Integer incomeStatus) {
        this.incomeStatus = incomeStatus;
        validate();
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
}