package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_product_campaign_hourly_performance}: the
 * hourly performance of a set of product campaigns on a single date.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductCampaignHourlyPerformanceRequest {

    /** Maximum number of campaign ids per request. */
    public static final int MAX_CAMPAIGN_IDS = 100;

    /** The single date (DD-MM-YYYY) to inspect. Required. */
    private String performanceDate;

    /** Campaign ids, comma separated (max 100), e.g. "11111,22222". Required. */
    private String campaignIdList;

    private GetProductCampaignHourlyPerformanceRequest(Builder b) {
        this.performanceDate = b.performanceDate;
        this.campaignIdList = b.campaignIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("performance_date", performanceDate);
        m.put("campaign_id_list", campaignIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("performanceDate", performanceDate);
        AdsIdListUtils.validate("campaignIdList", campaignIdList,
                MAX_CAMPAIGN_IDS);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String performanceDate;
        private String campaignIdList;

        public Builder performanceDate(String performanceDate) {
            this.performanceDate = performanceDate;
            return this;
        }

        public Builder campaignIdList(String campaignIdList) {
            this.campaignIdList = campaignIdList;
            return this;
        }

        public GetProductCampaignHourlyPerformanceRequest build() {
            GetProductCampaignHourlyPerformanceRequest request =
                    new GetProductCampaignHourlyPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}