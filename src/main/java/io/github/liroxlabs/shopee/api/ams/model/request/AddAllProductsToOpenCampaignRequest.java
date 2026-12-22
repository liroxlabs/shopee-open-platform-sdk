package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.add_all_products_to_open_campaign}: add all
 * eligible products of the shop to an open campaign in one batch.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddAllProductsToOpenCampaignRequest {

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

    private AddAllProductsToOpenCampaignRequest(
            Float commissionRate,
            Long periodStartTime,
            Long periodEndTime) {
        this.commissionRate = commissionRate;
        this.periodStartTime = periodStartTime;
        this.periodEndTime = periodEndTime;
        validate();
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
}