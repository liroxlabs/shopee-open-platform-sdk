package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_all_cpc_ads_hourly_performance}: the
 * shop-wide CPC ads performance per hour of a single date.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAllCpcAdsHourlyPerformanceRequest {

    /** The single date (DD-MM-YYYY) to inspect. Required. */
    private String performanceDate;

    private GetAllCpcAdsHourlyPerformanceRequest(Builder b) {
        this.performanceDate = b.performanceDate;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String performanceDate;

        public Builder performanceDate(String performanceDate) {
            this.performanceDate = performanceDate;
            return this;
        }

        public GetAllCpcAdsHourlyPerformanceRequest build() {
            GetAllCpcAdsHourlyPerformanceRequest request =
                    new GetAllCpcAdsHourlyPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}