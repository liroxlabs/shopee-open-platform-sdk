package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.get_campaign_key_metrics_performance}: the key metrics of
 * open and targeted campaigns over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCampaignKeyMetricsPerformanceRequest {

    /** Period type: Day, Week, Month, Last7d or Last30d. */
    private String periodType;

    /** Start date in YYYYMMDD. */
    private String startDate;

    /** End date in YYYYMMDD. */
    private String endDate;

    private GetCampaignKeyMetricsPerformanceRequest(Builder b) {
        this.periodType = b.periodType;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("period_type", periodType);
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (periodType == null
                || !GetShopPerformanceRequest.PERIOD_TYPES.contains(periodType)) {
            throw new IllegalArgumentException("periodType is required ("
                    + GetShopPerformanceRequest.PERIOD_TYPES + "): " + periodType);
        }
        GetShopPerformanceRequest.validateDate("startDate", startDate);
        GetShopPerformanceRequest.validateDate("endDate", endDate);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String periodType;
        private String startDate;
        private String endDate;

        public Builder periodType(String periodType) {
            this.periodType = periodType;
            return this;
        }

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public GetCampaignKeyMetricsPerformanceRequest build() {
            GetCampaignKeyMetricsPerformanceRequest request =
                    new GetCampaignKeyMetricsPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}