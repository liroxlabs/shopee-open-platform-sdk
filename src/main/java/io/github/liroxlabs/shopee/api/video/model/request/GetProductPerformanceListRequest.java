package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_prodcut_performance_list} (sic - the
 * official endpoint name): the performance of the products linked to the
 * videos of a period, filterable by item id / name (paged).
 */
@Builder(builderClassName = "Builder")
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

    private GetProductPerformanceListRequest(
            Integer pageNo,
            Integer pageSize,
            String periodType,
            String endDate,
            String orderBy,
            String sort,
            Long itemId,
            String itemName) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.periodType = periodType;
        this.endDate = endDate;
        this.orderBy = orderBy;
        this.sort = sort;
        this.itemId = itemId;
        this.itemName = itemName;
        validate();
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
}