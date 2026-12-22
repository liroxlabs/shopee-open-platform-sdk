package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of
 * {@code v2.ams.update_basic_info_of_targeted_campaign}: update the basic
 * info (name, period, budget) of a targeted campaign.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateBasicInfoOfTargetedCampaignRequest {

    /** The unique key of the campaign. */
    private Long campaignId;

    /** The name of the campaign. */
    private String campaignName;

    /** Campaign period start time, in seconds. */
    private Long periodStartTime;

    /**
     * Campaign period end time, in seconds; 32503651199 (2999-12-31
     * 23:59:59) means no limit.
     */
    private Long periodEndTime;

    /** Budget allocation toggle (not supported in TH). */
    private Boolean isSetBudget;

    /** Budget value of the campaign (not supported in TH). */
    private Float budget;

    private UpdateBasicInfoOfTargetedCampaignRequest(
            Long campaignId,
            String campaignName,
            Long periodStartTime,
            Long periodEndTime,
            Boolean isSetBudget,
            Float budget) {
        this.campaignId = campaignId;
        this.campaignName = campaignName;
        this.periodStartTime = periodStartTime;
        this.periodEndTime = periodEndTime;
        this.isSetBudget = isSetBudget;
        this.budget = budget;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_id", campaignId);
        m.put("campaign_name", campaignName);
        m.put("period_start_time", periodStartTime);
        m.put("period_end_time", periodEndTime);
        m.put("is_set_budget", isSetBudget);
        m.put("budget", budget);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
        if (campaignName == null || campaignName.trim().isEmpty()) {
            throw new IllegalArgumentException("campaignName is required");
        }
        if (periodStartTime == null) {
            throw new IllegalArgumentException("periodStartTime is required");
        }
        if (periodEndTime == null) {
            throw new IllegalArgumentException("periodEndTime is required");
        }
        if (isSetBudget == null) {
            throw new IllegalArgumentException("isSetBudget is required");
        }
        if (budget == null || budget < 0f) {
            throw new IllegalArgumentException("budget is required and must not be negative");
        }
    }
}