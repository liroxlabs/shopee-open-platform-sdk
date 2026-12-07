package io.github.liroxlabs.shopee.api.followprize.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.follow_prize.update_follow_prize}: updates the
 * editable fields of an existing follow prize campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateFollowPrizeRequest {

    /** The name of the follow prize (max 20 characters). Required. */
    private String followPrizeName;

    /** The unique identifier of the follow prize to update. Required. */
    private Integer campaignId;

    /** The start time of the follow prize (unix seconds). Required. */
    private Long startTime;

    /** The end time of the follow prize (unix seconds, at least 1 day after start). Required. */
    private Long endTime;

    /** The total quantity of the prize (1..200000). Required. */
    private Integer usageQuantity;

    /** The minimum spend required for using the follow prize. Required. */
    private Double minSpend;

    private UpdateFollowPrizeRequest(Builder b) {
        this.followPrizeName = b.followPrizeName;
        this.campaignId = b.campaignId;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.usageQuantity = b.usageQuantity;
        this.minSpend = b.minSpend;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("follow_prize_name", followPrizeName);
        m.put("campaign_id", campaignId);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        m.put("usage_quantity", usageQuantity);
        m.put("min_spend", minSpend);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (followPrizeName == null || followPrizeName.isEmpty()
                || followPrizeName.length() > 20) {
            throw new IllegalArgumentException(
                    "followPrizeName is required and must be at most 20 characters");
        }
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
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
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String followPrizeName;
        private Integer campaignId;
        private Long startTime;
        private Long endTime;
        private Integer usageQuantity;
        private Double minSpend;

        public Builder followPrizeName(String followPrizeName) {
            this.followPrizeName = followPrizeName;
            return this;
        }

        public Builder campaignId(Integer campaignId) {
            this.campaignId = campaignId;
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

        public UpdateFollowPrizeRequest build() {
            UpdateFollowPrizeRequest request = new UpdateFollowPrizeRequest(this);
            request.validate();
            return request;
        }
    }
}