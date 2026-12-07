package io.github.liroxlabs.shopee.api.followprize.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.follow_prize.get_follow_prize_detail}: queries one
 * follow prize campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFollowPrizeDetailRequest {

    /** The unique identifier of the follow prize. Required. */
    private Integer campaignId;

    private GetFollowPrizeDetailRequest(Builder b) {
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

        private Integer campaignId;

        public Builder campaignId(Integer campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public GetFollowPrizeDetailRequest build() {
            GetFollowPrizeDetailRequest request = new GetFollowPrizeDetailRequest(this);
            request.validate();
            return request;
        }
    }
}