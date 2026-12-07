package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.create_gms_product_campaign}: creates a GMV Max
 * (GMS) product campaign for the shop.
 */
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

    private CreateGmsProductCampaignRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.dailyBudget = b.dailyBudget;
        this.referenceId = b.referenceId;
        this.roasTarget = b.roasTarget;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String startDate;
        private String endDate;
        private Double dailyBudget;
        private String referenceId;
        private Double roasTarget;

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder dailyBudget(Double dailyBudget) {
            this.dailyBudget = dailyBudget;
            return this;
        }

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder roasTarget(Double roasTarget) {
            this.roasTarget = roasTarget;
            return this;
        }

        public CreateGmsProductCampaignRequest build() {
            CreateGmsProductCampaignRequest request =
                    new CreateGmsProductCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}