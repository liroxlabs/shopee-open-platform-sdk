package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.update_basic_info_of_targeted_campaign}: update the basic
 * info (name, period, budget) of a targeted campaign.
 */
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

    private UpdateBasicInfoOfTargetedCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.campaignName = b.campaignName;
        this.periodStartTime = b.periodStartTime;
        this.periodEndTime = b.periodEndTime;
        this.isSetBudget = b.isSetBudget;
        this.budget = b.budget;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String campaignName;
        private Long periodStartTime;
        private Long periodEndTime;
        private Boolean isSetBudget;
        private Float budget;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder campaignName(String campaignName) {
            this.campaignName = campaignName;
            return this;
        }

        public Builder periodStartTime(Long periodStartTime) {
            this.periodStartTime = periodStartTime;
            return this;
        }

        public Builder periodEndTime(Long periodEndTime) {
            this.periodEndTime = periodEndTime;
            return this;
        }

        public Builder isSetBudget(Boolean isSetBudget) {
            this.isSetBudget = isSetBudget;
            return this;
        }

        public Builder budget(Float budget) {
            this.budget = budget;
            return this;
        }

        public UpdateBasicInfoOfTargetedCampaignRequest build() {
            UpdateBasicInfoOfTargetedCampaignRequest request =
                    new UpdateBasicInfoOfTargetedCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}