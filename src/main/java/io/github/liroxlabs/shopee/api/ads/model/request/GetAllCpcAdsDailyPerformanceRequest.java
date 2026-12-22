package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_all_cpc_ads_daily_performance}: the
 * shop-wide CPC ads performance per day over a date range.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAllCpcAdsDailyPerformanceRequest {

    /** Start date in DD-MM-YYYY. Required. */
    private String startDate;

    /** End date in DD-MM-YYYY. Required. */
    private String endDate;

    private GetAllCpcAdsDailyPerformanceRequest(String startDate, String endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        validate();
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
}