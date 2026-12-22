package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_content_performance}: the AMS performance of
 * the contents (videos / livestreams) of an affiliate over a date range.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetContentPerformanceRequest {

    /** Applicable values of {@code channel} (content channels only). */
    public static final List<String> CHANNELS =
            Arrays.asList("ShopeeVideo", "LiveStreaming");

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

    /** Order type: PlacedOrder or ConfirmedOrder. */
    private String orderType;

    /** Channel: ShopeeVideo or LiveStreaming. */
    private String channel;

    /** The affiliate id whose contents are queried. */
    private Long affiliateId;

    /** The item id included in the contents (precise search). */
    private Long itemId;

    private GetContentPerformanceRequest(
            String periodType,
            String startDate,
            String endDate,
            Integer pageNo,
            Integer pageSize,
            String orderType,
            String channel,
            Long affiliateId,
            Long itemId) {
        this.periodType = periodType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.orderType = orderType;
        this.channel = channel;
        this.affiliateId = affiliateId;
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
        m.put("order_type", orderType);
        m.put("channel", channel);
        m.put("affiliate_id", String.valueOf(affiliateId));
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
        if (orderType == null
                || !GetShopPerformanceRequest.ORDER_TYPES.contains(orderType)) {
            throw new IllegalArgumentException("orderType is required ("
                    + GetShopPerformanceRequest.ORDER_TYPES + "): " + orderType);
        }
        if (channel == null || !CHANNELS.contains(channel)) {
            throw new IllegalArgumentException(
                    "channel must be one of " + CHANNELS + ": " + channel);
        }
        if (affiliateId == null) {
            throw new IllegalArgumentException("affiliateId is required");
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
    }
}