package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.terminate_targeted_campaign}: terminate a
 * targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TerminateTargetedCampaignRequest {

    /** The unique key of the campaign. */
    private Long campaignId;

    private TerminateTargetedCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_id", campaignId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public TerminateTargetedCampaignRequest build() {
            TerminateTargetedCampaignRequest request =
                    new TerminateTargetedCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}