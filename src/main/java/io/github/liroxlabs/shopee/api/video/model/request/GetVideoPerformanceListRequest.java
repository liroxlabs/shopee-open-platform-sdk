package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_video_performance_list}: the performance
 * list of the posted videos of a period, filterable by caption (paged).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoPerformanceListRequest {

    /** The start page (starting from 1). Required. */
    private Integer pageNo;

    /** The number of videos per page (max 20). Required. */
    private Integer pageSize;

    /**
     * The period type (Day / Week / Month / Last7d / Last15d / Last30d).
     * Required.
     */
    private String periodType;

    /** The end of the period (YYYY-MM-DD). Required. */
    private String endDate;

    /** The caption search filter. Required. */
    private String caption;

    /**
     * The field to sort the list by (Views / Likes / Comments /
     * AvgViewsDuration / PlacedOrders / PlacedSales / ...). Required.
     */
    private String orderBy;

    /** The sort direction (asc / desc). Required. */
    private String sort;

    private GetVideoPerformanceListRequest(
            Integer pageNo,
            Integer pageSize,
            String periodType,
            String endDate,
            String caption,
            String orderBy,
            String sort) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.periodType = periodType;
        this.endDate = endDate;
        this.caption = caption;
        this.orderBy = orderBy;
        this.sort = sort;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("period_type", periodType);
        m.put("end_date", endDate);
        if (caption != null) {
            m.put("caption", caption);
        }
        m.put("order_by", orderBy);
        m.put("sort", sort);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        VideoValidate.pagination(pageNo, pageSize);
        VideoValidate.periodType("periodType", periodType);
        VideoValidate.date("endDate", endDate);
        if (caption == null || caption.isEmpty()) {
            throw new IllegalArgumentException("caption is required");
        }
        if (orderBy == null || orderBy.isEmpty()) {
            throw new IllegalArgumentException("orderBy is required");
        }
        VideoValidate.sort("sort", sort);
    }
}