package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.edit_gms_product_campaign}: edits the settings
 * of an existing GMS product campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditGmsProductCampaignRequest {

    /** The GMS campaign id to edit. */
    private Long campaignId;

    /**
     * Action to perform: change_budget, change_duration or
     * change_roas_target (each carries its own fields). Required.
     */
    private String editAction;

    /** Daily budget for the campaign (change_budget). */
    private Double dailyBudget;

    /** Start date of the campaign, DD-MM-YYYY (change_duration). */
    private String startDate;

    /** End date of the campaign, DD-MM-YYYY (change_duration). */
    private String endDate;

    /** ROAS target (change_roas_target); 0 = GMV Max Auto Bidding. */
    private Double roasTarget;

    /** A string generated to prevent duplicate requests. */
    private String referenceId;

    private EditGmsProductCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.editAction = b.editAction;
        this.dailyBudget = b.dailyBudget;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.roasTarget = b.roasTarget;
        this.referenceId = b.referenceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (campaignId != null) {
            m.put("campaign_id", campaignId);
        }
        m.put("edit_action", editAction);
        if (dailyBudget != null) {
            m.put("daily_budget", dailyBudget);
        }
        if (startDate != null) {
            m.put("start_date", startDate);
        }
        if (endDate != null) {
            m.put("end_date", endDate);
        }
        if (roasTarget != null) {
            m.put("roas_target", roasTarget);
        }
        if (referenceId != null) {
            m.put("reference_id", referenceId);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (editAction == null || editAction.trim().isEmpty()) {
            throw new IllegalArgumentException("editAction is required");
        }
        if (dailyBudget != null && dailyBudget <= 0) {
            throw new IllegalArgumentException(
                    "dailyBudget must be > 0: " + dailyBudget);
        }
        if (startDate != null) {
            AdsDateUtils.validate("startDate", startDate);
        }
        if (endDate != null) {
            AdsDateUtils.validate("endDate", endDate);
        }
        if (roasTarget != null && roasTarget < 0) {
            throw new IllegalArgumentException(
                    "roasTarget must be >= 0: " + roasTarget);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String editAction;
        private Double dailyBudget;
        private String startDate;
        private String endDate;
        private Double roasTarget;
        private String referenceId;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder editAction(String editAction) {
            this.editAction = editAction;
            return this;
        }

        public Builder dailyBudget(Double dailyBudget) {
            this.dailyBudget = dailyBudget;
            return this;
        }

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder roasTarget(Double roasTarget) {
            this.roasTarget = roasTarget;
            return this;
        }

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public EditGmsProductCampaignRequest build() {
            EditGmsProductCampaignRequest request =
                    new EditGmsProductCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}