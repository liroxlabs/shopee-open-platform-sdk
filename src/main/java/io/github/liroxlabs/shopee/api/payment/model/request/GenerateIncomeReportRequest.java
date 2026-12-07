package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.generate_income_report}
 * ({@code GET /api/v2/payment/generate_income_report}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateIncomeReportRequest {

    /** Start time in epoch. */
    private Long releaseTimeFrom;

    /** End time in epoch. */
    private Long releaseTimeTo;

    private GenerateIncomeReportRequest(Builder b) {
        this.releaseTimeFrom = b.releaseTimeFrom;
        this.releaseTimeTo = b.releaseTimeTo;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long releaseTimeFrom;
        private Long releaseTimeTo;

        public Builder releaseTimeFrom(Long releaseTimeFrom) {
            this.releaseTimeFrom = releaseTimeFrom;
            return this;
        }

        public Builder releaseTimeTo(Long releaseTimeTo) {
            this.releaseTimeTo = releaseTimeTo;
            return this;
        }

        public GenerateIncomeReportRequest build() {
            GenerateIncomeReportRequest request = new GenerateIncomeReportRequest(this);
            request.validate();
            return request;
        }
    }
}