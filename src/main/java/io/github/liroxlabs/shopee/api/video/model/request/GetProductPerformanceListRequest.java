package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_prodcut_performance_list} (sic - the
 * official endpoint name): the performance of the products linked to the
 * videos of a period, filterable by item id / name (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductPerformanceListRequest {

    /** The start page (starting from 1). Required. */
    private Integer pageNo;

    /** The number of items per page (max 20). Required. */
    private Integer pageSize;

    /**
     * The period type (Day / Week / Month / Last7d / Last15d / Last30d).
     * Required.
     */
    private String periodType;

    /** The end of the period (YYYY-MM-DD). Required. */
    private String endDate;

    /**
     * The field to sort the list by (PlacedOrders / PlacedSales /
     * PlacedUniqueBuyers / ConfirmedOrders / ConfirmedSales /
     * ConfirmedUniqueBuyers). Required.
     */
    private String orderBy;

    /** The sort direction (asc / desc). Required. */
    private String sort;

    /** Shopee's unique identifier for an item filter. Required. */
    private Long itemId;

    /** The product name search filter. Required. */
    private String itemName;

    private GetProductPerformanceListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.periodType = b.periodType;
        this.endDate = b.endDate;
        this.orderBy = b.orderBy;
        this.sort = b.sort;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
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
        m.put("order_by", orderBy);
        m.put("sort", sort);
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        VideoValidate.pagination(pageNo, pageSize);
        VideoValidate.periodType("periodType", periodType);
        VideoValidate.date("endDate", endDate);
        if (orderBy == null || orderBy.isEmpty()) {
            throw new IllegalArgumentException("orderBy is required");
        }
        VideoValidate.sort("sort", sort);
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (itemName == null || itemName.isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String periodType;
        private String endDate;
        private String orderBy;
        private String sort;
        private Long itemId;
        private String itemName;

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

        public Builder orderBy(String orderBy) {
            this.orderBy = orderBy;
            return this;
        }

        public Builder sort(String sort) {
            this.sort = sort;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public GetProductPerformanceListRequest build() {
            GetProductPerformanceListRequest request =
                    new GetProductPerformanceListRequest(this);
            request.validate();
            return request;
        }
    }
}