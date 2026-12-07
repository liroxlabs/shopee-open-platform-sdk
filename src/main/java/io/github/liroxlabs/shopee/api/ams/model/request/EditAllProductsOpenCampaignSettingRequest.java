package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.edit_all_products_open_campaign_setting}: update the
 * commission rate and period of all products of the shop that already sit
 * in open campaigns, in one batch.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditAllProductsOpenCampaignSettingRequest {

    /**
     * Commission rate, in percent; 1.1 means 1.1%, two decimal places
     * supported.
     */
    private Float commissionRate;

    /** Campaign period start time, in seconds. */
    private Long periodStartTime;

    /**
     * Campaign period end time, in seconds; 32503651199 (2999-12-31
     * 23:59:59) means no limit.
     */
    private Long periodEndTime;

    private EditAllProductsOpenCampaignSettingRequest(Builder b) {
        this.commissionRate = b.commissionRate;
        this.periodStartTime = b.periodStartTime;
        this.periodEndTime = b.periodEndTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("commission_rate", commissionRate);
        m.put("period_start_time", periodStartTime);
        m.put("period_end_time", periodEndTime);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (commissionRate == null || commissionRate <= 0f) {
            throw new IllegalArgumentException("commissionRate is required and must be positive");
        }
        if (periodStartTime == null) {
            throw new IllegalArgumentException("periodStartTime is required");
        }
        if (periodEndTime == null) {
            throw new IllegalArgumentException("periodEndTime is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Float commissionRate;
        private Long periodStartTime;
        private Long periodEndTime;

        public Builder commissionRate(Float commissionRate) {
            this.commissionRate = commissionRate;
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

        public EditAllProductsOpenCampaignSettingRequest build() {
            EditAllProductsOpenCampaignSettingRequest request =
                    new EditAllProductsOpenCampaignSettingRequest(this);
            request.validate();
            return request;
        }
    }
}