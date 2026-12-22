package io.github.liroxlabs.shopee.api.followprize.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.follow_prize.get_follow_prize_detail}: queries one
 * follow prize campaign.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFollowPrizeDetailRequest {

    /** The unique identifier of the follow prize. Required. */
    private Integer campaignId;

    private GetFollowPrizeDetailRequest(Integer campaignId) {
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