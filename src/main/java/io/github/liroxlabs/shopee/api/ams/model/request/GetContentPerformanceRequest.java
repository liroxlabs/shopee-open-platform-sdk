package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_content_performance}: the AMS performance of
 * the contents (videos / livestreams) of an affiliate over a date range.
 */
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

    private GetContentPerformanceRequest(Builder b) {
        this.periodType = b.periodType;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.orderType = b.orderType;
        this.channel = b.channel;
        this.affiliateId = b.affiliateId;
        this.itemId = b.itemId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String periodType;
        private String startDate;
        private String endDate;
        private Integer pageNo;
        private Integer pageSize;
        private String orderType;
        private String channel;
        private Long affiliateId;
        private Long itemId;

        public Builder periodType(String periodType) {
            this.periodType = periodType;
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

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder orderType(String orderType) {
            this.orderType = orderType;
            return this;
        }

        public Builder channel(String channel) {
            this.channel = channel;
            return this;
        }

        public Builder affiliateId(Long affiliateId) {
            this.affiliateId = affiliateId;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetContentPerformanceRequest build() {
            GetContentPerformanceRequest request = new GetContentPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}