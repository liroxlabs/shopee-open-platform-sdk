package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.create_gms_product_campaign}: creates a GMV Max
 * (GMS) product campaign for the shop.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateGmsProductCampaignRequest {

    /** Start date of the campaign (DD-MM-YYYY). Required. */
    private String startDate;

    /** End date of the campaign (DD-MM-YYYY); leave empty for none. */
    private String endDate;

    /** Daily budget for the campaign. Required. */
    private Double dailyBudget;

    /** A string generated to prevent duplicate requests. */
    private String referenceId;

    /**
     * 0 (or omitted) = GMV Max Auto Bidding (Shop); a value greater than 0
     * = GMV Max Custom ROAS.
     */
    private Double roasTarget;

    private CreateGmsProductCampaignRequest(
            String startDate,
            String endDate,
            Double dailyBudget,
            String referenceId,
            Double roasTarget) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyBudget = dailyBudget;
        this.referenceId = referenceId;
        this.roasTarget = roasTarget;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("start_date", startDate);
        if (endDate != null) {
            m.put("end_date", endDate);
        }
        m.put("daily_budget", dailyBudget);
        if (referenceId != null) {
            m.put("reference_id", referenceId);
        }
        if (roasTarget != null) {
            m.put("roas_target", roasTarget);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("startDate", startDate);
        if (endDate != null) {
            AdsDateUtils.validate("endDate", endDate);
        }
        if (dailyBudget == null || dailyBudget <= 0) {
            throw new IllegalArgumentException(
                    "dailyBudget is required: " + dailyBudget);
        }
        if (roasTarget != null && roasTarget < 0) {
            throw new IllegalArgumentException(
                    "roasTarget must be >= 0: " + roasTarget);
        }
    }
}