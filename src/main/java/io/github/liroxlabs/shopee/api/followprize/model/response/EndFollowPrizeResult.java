package io.github.liroxlabs.shopee.api.followprize.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.follow_prize.end_follow_prize}: the id of the
 * ended follow prize.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EndFollowPrizeResult {

    /** The unique identifier of the ended follow prize. */
    private Integer campaignId;

    public EndFollowPrizeResult() {
    }

    public EndFollowPrizeResult(Integer campaignId) {
        this.campaignId = campaignId;
    }
}