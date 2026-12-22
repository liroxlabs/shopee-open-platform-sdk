package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_open_campaign_performance}: the open
 * campaign performance of one product over a date range.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOpenCampaignPerformanceRequest {

    /** Period type: Day, Week, Month, Last7d or Last30d. */
    private String periodType;

    /** Start date in YYYYMMDD. */
    private String startDate;

    /** End date in YYYYMMDD. */
    private String endDate;

    /** Page number, starting from 1. */
    private Integer pageNo;

    /** Page size. */
    private Integer pageSize;

    /** The item id to query. */
    private Long itemId;

    private GetOpenCampaignPerformanceRequest(
            String periodType,
            String startDate,
            String endDate,
            Integer pageNo,
            Integer pageSize,
            Long itemId) {
        this.periodType = periodType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.itemId = itemId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("period_type", periodType);
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("item_id", String.valueOf(itemId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (periodType == null
                || !GetShopPerformanceRequest.PERIOD_TYPES.contains(periodType)) {
            throw new IllegalArgumentException("periodType is required ("
                    + GetShopPerformanceRequest.PERIOD_TYPES + "): " + periodType);
        }
        GetShopPerformanceRequest.validateDate("startDate", startDate);
        GetShopPerformanceRequest.validateDate("endDate", endDate);
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (>= 1)");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
    }
}