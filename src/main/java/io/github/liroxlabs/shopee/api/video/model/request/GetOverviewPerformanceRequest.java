package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_overview_performance}: the overall
 * performance (key metrics, conversion, engagement) of all videos for a
 * period.
 */
@Builder(builderClassName = "Builder")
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

    private GetOverviewPerformanceRequest(String periodType, String endDate) {
        this.periodType = periodType;
        this.endDate = endDate;
        validate();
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
}