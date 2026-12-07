package io.github.liroxlabs.shopee.api.followprize.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.follow_prize.end_follow_prize}: ends (cancels) an
 * ongoing follow prize campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EndFollowPrizeRequest {

    /** The unique identifier of the follow prize to end. Required. */
    private Integer campaignId;

    private EndFollowPrizeRequest(Builder b) {
        this.campaignId = b.campaignId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer campaignId;

        public Builder campaignId(Integer campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public EndFollowPrizeRequest build() {
            EndFollowPrizeRequest request = new EndFollowPrizeRequest(this);
            request.validate();
            return request;
        }
    }
}