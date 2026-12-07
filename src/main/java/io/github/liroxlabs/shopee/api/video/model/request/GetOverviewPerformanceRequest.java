package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_overview_performance}: the overall
 * performance (key metrics, conversion, engagement) of all videos for a
 * period.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOverviewPerformanceRequest {

    /**
     * The period type (Day / Week / Month / Last7d / Last15d / Last30d).
     * Required.
     */
    private String periodType;

    /** The end of the period (YYYY-MM-DD). Required. */
    private String endDate;

    private GetOverviewPerformanceRequest(Builder b) {
        this.periodType = b.periodType;
        this.endDate = b.endDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("period_type", periodType);
        m.put("end_date", endDate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        VideoValidate.periodType("periodType", periodType);
        VideoValidate.date("endDate", endDate);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String periodType;
        private String endDate;

        public Builder periodType(String periodType) {
            this.periodType = periodType;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public GetOverviewPerformanceRequest build() {
            GetOverviewPerformanceRequest request =
                    new GetOverviewPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}