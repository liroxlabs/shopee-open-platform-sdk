package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_gms_item_performance}: the per-item
 * performance report of a GMS campaign over a date range.
 */
@Builder(builderClassName = "Builder")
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

    private GetGmsItemPerformanceRequest(
            Long campaignId,
            String startDate,
            String endDate,
            Integer offset,
            Integer limit) {
        this.campaignId = campaignId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.offset = offset;
        this.limit = limit;
        validate();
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
}