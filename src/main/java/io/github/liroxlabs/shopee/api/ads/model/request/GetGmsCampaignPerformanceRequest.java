package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_gms_campaign_performance}: the aggregated
 * performance report of a GMS campaign over a date range.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGmsCampaignPerformanceRequest {

    /** The GMS campaign id. */
    private Long campaignId;

    /** Start date (DD-MM-YYYY). Required. */
    private String startDate;

    /** End date (DD-MM-YYYY). Required. */
    private String endDate;

    private GetGmsCampaignPerformanceRequest(Long campaignId, String startDate, String endDate) {
        this.campaignId = campaignId;
        this.startDate = startDate;
        this.endDate = endDate;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (campaignId != null) {
            m.put("campaign_id", campaignId);
        }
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