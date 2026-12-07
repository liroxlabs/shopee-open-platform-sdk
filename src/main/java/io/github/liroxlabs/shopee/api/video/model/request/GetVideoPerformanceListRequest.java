package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_video_performance_list}: the performance
 * list of the posted videos of a period, filterable by caption (paged).
 */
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

    private GetVideoPerformanceListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.periodType = b.periodType;
        this.endDate = b.endDate;
        this.caption = b.caption;
        this.orderBy = b.orderBy;
        this.sort = b.sort;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String periodType;
        private String endDate;
        private String caption;
        private String orderBy;
        private String sort;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder periodType(String periodType) {
            this.periodType = periodType;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder caption(String caption) {
            this.caption = caption;
            return this;
        }

        public Builder orderBy(String orderBy) {
            this.orderBy = orderBy;
            return this;
        }

        public Builder sort(String sort) {
            this.sort = sort;
            return this;
        }

        public GetVideoPerformanceListRequest build() {
            GetVideoPerformanceListRequest request =
                    new GetVideoPerformanceListRequest(this);
            request.validate();
            return request;
        }
    }
}