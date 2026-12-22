package io.github.liroxlabs.shopee.api.followprize.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.follow_prize.get_follow_prize_list}: the follow
 * prize campaigns of the shop for the requested status.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFollowPrizeListResult {

    /** Whether there is more than one page of results. */
    private Boolean more;

    /** The list of follow prizes. */
    private List<FollowPrizeEntry> followPrizeList;

    /** One follow prize in the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FollowPrizeEntry {

        /** The unique identifier of the follow prize. */
        private Integer campaignId;

        /** The status of the follow prize (upcoming / ongoing / expired). */
        private String campaignStatus;

        /** The name of the follow prize. */
        private String followPrizeName;

        /** The start time of the follow prize (unix seconds). */
        private Long startTime;

        /** The end time of the follow prize (unix seconds). */
        private Long endTime;

        /** The total quantity of the prize. */
        private Integer usageQuantity;

        /** The quantity of the prize claimed so far. */
        private Integer claimed;

        public FollowPrizeEntry() {
        }
    }
}