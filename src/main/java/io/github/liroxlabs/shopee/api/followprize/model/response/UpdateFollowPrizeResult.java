package io.github.liroxlabs.shopee.api.followprize.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.follow_prize.update_follow_prize}: the id of the
 * updated follow prize.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateFollowPrizeResult {

    /** The unique identifier of the updated follow prize. */
    private Integer campaignId;

    public UpdateFollowPrizeResult() {
    }

    public UpdateFollowPrizeResult(Integer campaignId) {
        this.campaignId = campaignId;
    }
}