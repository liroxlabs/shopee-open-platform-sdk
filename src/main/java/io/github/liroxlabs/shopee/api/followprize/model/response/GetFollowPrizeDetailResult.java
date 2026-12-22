package io.github.liroxlabs.shopee.api.followprize.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.follow_prize.get_follow_prize_detail}: one follow
 * prize campaign.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFollowPrizeDetailResult {

    /** The status of the follow prize (upcoming / ongoing / expired). */
    private String campaignStatus;

    /** The unique identifier of the follow prize. */
    private Integer campaignId;

    /** The total quantity of the prize. */
    private Integer usageQuantity;

    /** The start time of the follow prize (unix seconds). */
    private Long startTime;

    /** The end time of the follow prize (unix seconds). */
    private Long endTime;

    /** The minimum spend required for using the follow prize. */
    private Double minSpend;

    /** The reward type: 1 = fixed amount, 2 = percentage, 3 = coins. */
    private Integer rewardType;

    /** The name of the follow prize. */
    private String followPrizeName;

    /** The fixed discount amount (reward type 1). */
    private Double discountAmount;

    /** The discount / coins percentage (reward types 2 and 3). */
    private Integer percentage;

    /** The max discount a user can enjoy (reward type 2). */
    private Double maxPrice;

}