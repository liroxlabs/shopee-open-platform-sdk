package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_gms_item_performance}: the per-item
 * performance report of a GMS campaign over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGmsItemPerformanceRequest {

    /** Maximum number of records per page. */
    public static final int MAX_LIMIT = 100;

    /** The GMS campaign id. */
    private Long campaignId;

    /** Start date (DD-MM-YYYY). Required. */
    private String startDate;

    /** End date (DD-MM-YYYY). Required. */
    private String endDate;

    /** Number of records to skip. Default 0. */
    private Integer offset;

    /** Maximum number of records to return. Default 50, max 100. */
    private Integer limit;

    private GetGmsItemPerformanceRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.offset = b.offset;
        this.limit = b.limit;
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
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        if (offset != null) {
            m.put("offset", offset);
        }
        if (limit != null) {
            m.put("limit", limit);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        AdsDateUtils.validate("startDate", startDate);
        AdsDateUtils.validate("endDate", endDate);
        if (offset != null && offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0: " + offset);
        }
        if (limit != null && (limit <= 0 || limit > MAX_LIMIT)) {
            throw new IllegalArgumentException("limit must be 1-"
                    + MAX_LIMIT + ": " + limit);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String startDate;
        private String endDate;
        private Integer offset;
        private Integer limit;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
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

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        public GetGmsItemPerformanceRequest build() {
            GetGmsItemPerformanceRequest request =
                    new GetGmsItemPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}