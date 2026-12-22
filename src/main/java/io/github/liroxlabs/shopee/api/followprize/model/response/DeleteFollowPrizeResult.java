package io.github.liroxlabs.shopee.api.followprize.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.follow_prize.delete_follow_prize}: the id of the
 * deleted follow prize.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteFollowPrizeResult {

    /** The unique identifier of the deleted follow prize. */
    private Integer campaignId;

    public DeleteFollowPrizeResult(Integer campaignId) {
        this.campaignId = campaignId;
    }
}