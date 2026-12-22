package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.generate_income_report}
 * ({@code GET /api/v2/payment/generate_income_report}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateIncomeReportRequest {

    /** Start time in epoch. */
    private Long releaseTimeFrom;

    /** End time in epoch. */
    private Long releaseTimeTo;

    private GenerateIncomeReportRequest(Long releaseTimeFrom, Long releaseTimeTo) {
        this.releaseTimeFrom = releaseTimeFrom;
        this.releaseTimeTo = releaseTimeTo;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("release_time_from", String.valueOf(releaseTimeFrom));
        m.put("release_time_to", String.valueOf(releaseTimeTo));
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
    }
}