package io.github.liroxlabs.shopee.api.followprize.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.follow_prize.update_follow_prize}: updates the
 * editable fields of an existing follow prize campaign.
 */
@Builder(builderClassName = "Builder")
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

    private UpdateFollowPrizeRequest(
            String followPrizeName,
            Integer campaignId,
            Long startTime,
            Long endTime,
            Integer usageQuantity,
            Double minSpend) {
        this.followPrizeName = followPrizeName;
        this.campaignId = campaignId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.usageQuantity = usageQuantity;
        this.minSpend = minSpend;
        validate();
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
}