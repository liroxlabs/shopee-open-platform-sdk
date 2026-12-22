package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.edit_gms_product_campaign}: edits the settings
 * of an existing GMS product campaign.
 */
@Builder(builderClassName = "Builder")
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

    private EditGmsProductCampaignRequest(
            Long campaignId,
            String editAction,
            Double dailyBudget,
            String startDate,
            String endDate,
            Double roasTarget,
            String referenceId) {
        this.campaignId = campaignId;
        this.editAction = editAction;
        this.dailyBudget = dailyBudget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.roasTarget = roasTarget;
        this.referenceId = referenceId;
        validate();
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
}