package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_targeted_campaign_settings}: query the
 * details of one targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTargetedCampaignSettingsRequest {

    /** The campaign id for query. */
    private Long campaignId;

    private GetTargetedCampaignSettingsRequest(Builder b) {
        this.campaignId = b.campaignId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("campaign_id", String.valueOf(campaignId));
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

        public GetTargetedCampaignSettingsRequest build() {
            GetTargetedCampaignSettingsRequest request =
                    new GetTargetedCampaignSettingsRequest(this);
            request.validate();
            return request;
        }
    }
}