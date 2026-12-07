package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_product_campaign_daily_performance}: the
 * daily performance of a set of product campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductCampaignDailyPerformanceRequest {

    /** Maximum number of campaign ids per request. */
    public static final int MAX_CAMPAIGN_IDS = 100;

    /** Start date in DD-MM-YYYY. Required. */
    private String startDate;

    /** End date in DD-MM-YYYY. Required. */
    private String endDate;

    /** Campaign ids, comma separated (max 100), e.g. "11111,22222". Required. */
    private String campaignIdList;

    private GetProductCampaignDailyPerformanceRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.campaignIdList = b.campaignIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        m.put("campaign_id_list", campaignIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("startDate", startDate);
        AdsDateUtils.validate("endDate", endDate);
        AdsIdListUtils.validate("campaignIdList", campaignIdList,
                MAX_CAMPAIGN_IDS);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String startDate;
        private String endDate;
        private String campaignIdList;

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder campaignIdList(String campaignIdList) {
            this.campaignIdList = campaignIdList;
            return this;
        }

        public GetProductCampaignDailyPerformanceRequest build() {
            GetProductCampaignDailyPerformanceRequest request =
                    new GetProductCampaignDailyPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}