package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_all_cpc_ads_hourly_performance}: the
 * shop-wide CPC ads performance per hour of a single date.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAllCpcAdsHourlyPerformanceRequest {

    /** The single date (DD-MM-YYYY) to inspect. Required. */
    private String performanceDate;

    private GetAllCpcAdsHourlyPerformanceRequest(String performanceDate) {
        this.performanceDate = performanceDate;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("performance_date", performanceDate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("performanceDate", performanceDate);
    }
}