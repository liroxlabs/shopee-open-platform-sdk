package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_product_campaign_daily_performance}: the
 * daily performance of a set of product campaigns.
 */
@Builder(builderClassName = "Builder")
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

    private GetProductCampaignDailyPerformanceRequest(
            String startDate,
            String endDate,
            String campaignIdList) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.campaignIdList = campaignIdList;
        validate();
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
}