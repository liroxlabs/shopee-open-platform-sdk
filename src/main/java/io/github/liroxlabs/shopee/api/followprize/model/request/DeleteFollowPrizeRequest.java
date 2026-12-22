package io.github.liroxlabs.shopee.api.followprize.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.follow_prize.delete_follow_prize}: deletes a follow
 * prize campaign.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteFollowPrizeRequest {

    /** The unique identifier of the follow prize to delete. Required. */
    private Integer campaignId;

    private DeleteFollowPrizeRequest(Integer campaignId) {
        this.campaignId = campaignId;
        validate();
    }

    /** Payload for the POST request. */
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
}