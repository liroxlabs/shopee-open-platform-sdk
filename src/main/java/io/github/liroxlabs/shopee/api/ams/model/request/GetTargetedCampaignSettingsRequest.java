package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_targeted_campaign_settings}: query the
 * details of one targeted campaign.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTargetedCampaignSettingsRequest {

    /** The campaign id for query. */
    private Long campaignId;

    private GetTargetedCampaignSettingsRequest(Long campaignId) {
        this.campaignId = campaignId;
        validate();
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
}