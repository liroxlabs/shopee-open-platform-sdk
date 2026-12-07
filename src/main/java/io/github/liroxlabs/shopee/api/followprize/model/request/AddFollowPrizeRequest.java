package io.github.liroxlabs.shopee.api.followprize.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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

    private AddFollowPrizeRequest(Builder b) {
        this.followPrizeName = b.followPrizeName;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.usageQuantity = b.usageQuantity;
        this.minSpend = b.minSpend;
        this.rewardType = b.rewardType;
        this.discountAmount = b.discountAmount;
        this.percentage = b.percentage;
        this.maxPrice = b.maxPrice;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String followPrizeName;
        private Long startTime;
        private Long endTime;
        private Integer usageQuantity;
        private Double minSpend;
        private Integer rewardType;
        private Double discountAmount;
        private Integer percentage;
        private Double maxPrice;

        public Builder followPrizeName(String followPrizeName) {
            this.followPrizeName = followPrizeName;
            return this;
        }

        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder usageQuantity(Integer usageQuantity) {
            this.usageQuantity = usageQuantity;
            return this;
        }

        public Builder minSpend(Double minSpend) {
            this.minSpend = minSpend;
            return this;
        }

        public Builder rewardType(Integer rewardType) {
            this.rewardType = rewardType;
            return this;
        }

        public Builder discountAmount(Double discountAmount) {
            this.discountAmount = discountAmount;
            return this;
        }

        public Builder percentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }

        public Builder maxPrice(Double maxPrice) {
            this.maxPrice = maxPrice;
            return this;
        }

        public AddFollowPrizeRequest build() {
            AddFollowPrizeRequest request = new AddFollowPrizeRequest(this);
            request.validate();
            return request;
        }
    }
}