package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_gms_campaign_performance}: the aggregated
 * performance report of a GMS campaign over a date range.
 */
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

    private GetGmsCampaignPerformanceRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String startDate;
        private String endDate;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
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

        public GetGmsCampaignPerformanceRequest build() {
            GetGmsCampaignPerformanceRequest request =
                    new GetGmsCampaignPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}