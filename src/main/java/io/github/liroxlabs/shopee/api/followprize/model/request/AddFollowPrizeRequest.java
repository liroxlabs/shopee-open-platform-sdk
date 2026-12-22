package io.github.liroxlabs.shopee.api.followprize.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.follow_prize.add_follow_prize}: creates a follow
 * prize campaign (a reward granted to new followers).
 *
 * <p>Reward types: 1 = discount (fixed amount), 2 = discount (percentage),
 * 3 = coin cash back.
 *
 * <p>Conditional fields (per the doc limitations):
 * <ul>
 *   <li>{@code discountAmount} - only for reward type 1 (required then),</li>
 *   <li>{@code percentage} - only for reward types 2 and 3 (required then),</li>
 *   <li>{@code maxPrice} - only for reward type 2 (required then).</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddFollowPrizeRequest {

    /** The name of the follow prize (max 20 characters). Required. */
    private String followPrizeName;

    /**
     * The time from which the follow prize is valid (unix seconds, must be
     * later than the current time). Required.
     */
    private Long startTime;

    /**
     * The time until which the follow prize is valid (unix seconds, at
     * least 1 day after the start time). Required.
     */
    private Long endTime;

    /** The total quantity of the prize (1..200000). Required. */
    private Integer usageQuantity;

    /** The minimum spend required for using the follow prize. Required. */
    private Double minSpend;

    /**
     * The reward type: 1 = discount (fixed amount), 2 = discount
     * (percentage), 3 = coin cash back. Required.
     */
    private Integer rewardType;

    /** The fixed discount amount (reward type 1 only). */
    private Double discountAmount;

    /** The discount percentage / coins cashback percentage (reward types 2 and 3). */
    private Integer percentage;

    /** The max discount a user can enjoy (reward type 2 only). */
    private Double maxPrice;

    private AddFollowPrizeRequest(
            String followPrizeName,
            Long startTime,
            Long endTime,
            Integer usageQuantity,
            Double minSpend,
            Integer rewardType,
            Double discountAmount,
            Integer percentage,
            Double maxPrice) {
        this.followPrizeName = followPrizeName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.usageQuantity = usageQuantity;
        this.minSpend = minSpend;
        this.rewardType = rewardType;
        this.discountAmount = discountAmount;
        this.percentage = percentage;
        this.maxPrice = maxPrice;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("follow_prize_name", followPrizeName);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        m.put("usage_quantity", usageQuantity);
        m.put("min_spend", minSpend);
        m.put("reward_type", rewardType);
        if (discountAmount != null) {
            m.put("discount_amount", discountAmount);
        }
        if (percentage != null) {
            m.put("percentage", percentage);
        }
        if (maxPrice != null) {
            m.put("max_price", maxPrice);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (followPrizeName == null || followPrizeName.isEmpty()
                || followPrizeName.length() > 20) {
            throw new IllegalArgumentException(
                    "followPrizeName is required and must be at most 20 characters");
        }
        if (startTime == null) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be after startTime");
        }
        if (usageQuantity == null || usageQuantity < 1 || usageQuantity > 200000) {
            throw new IllegalArgumentException("usageQuantity must be between 1 and 200000: "
                    + usageQuantity);
        }
        if (minSpend == null || minSpend < 0) {
            throw new IllegalArgumentException("minSpend is required and must be >= 0");
        }
        if (rewardType == null) {
            throw new IllegalArgumentException("rewardType is required");
        }
        if (rewardType == 1 && discountAmount == null) {
            throw new IllegalArgumentException(
                    "discountAmount is required for reward type 1 (fixed amount)");
        }
        if ((rewardType == 2 || rewardType == 3) && percentage == null) {
            throw new IllegalArgumentException(
                    "percentage is required for reward type 2 (percentage) and 3 (coins)");
        }
        if (rewardType == 2 && maxPrice == null) {
            throw new IllegalArgumentException(
                    "maxPrice is required for reward type 2 (percentage)");
        }
        if (rewardType < 1 || rewardType > 3) {
            throw new IllegalArgumentException("rewardType must be 1, 2 or 3: " + rewardType);
        }
    }
}