package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_all_cpc_ads_daily_performance}: the
 * shop-wide CPC ads performance per day over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAllCpcAdsDailyPerformanceRequest {

    /** Start date in DD-MM-YYYY. Required. */
    private String startDate;

    /** End date in DD-MM-YYYY. Required. */
    private String endDate;

    private GetAllCpcAdsDailyPerformanceRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("startDate", startDate);
        AdsDateUtils.validate("endDate", endDate);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String startDate;
        private String endDate;

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public GetAllCpcAdsDailyPerformanceRequest build() {
            GetAllCpcAdsDailyPerformanceRequest request =
                    new GetAllCpcAdsDailyPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}