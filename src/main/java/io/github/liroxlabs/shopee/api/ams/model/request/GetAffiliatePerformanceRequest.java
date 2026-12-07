package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_affiliate_performance}: the AMS performance
 * summary of one affiliate over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAffiliatePerformanceRequest {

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

    /** Channel: AllChannel, SocialMedia, ShopeeVideo or LiveStreaming. */
    private String channel;

    /** The affiliate id to query. */
    private Long affiliateId;

    private GetAffiliatePerformanceRequest(Builder b) {
        this.periodType = b.periodType;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.orderType = b.orderType;
        this.channel = b.channel;
        this.affiliateId = b.affiliateId;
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
        if (channel == null
                || !GetShopPerformanceRequest.CHANNELS.contains(channel)) {
            throw new IllegalArgumentException("channel is required ("
                    + GetShopPerformanceRequest.CHANNELS + "): " + channel);
        }
        if (affiliateId == null) {
            throw new IllegalArgumentException("affiliateId is required");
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

        public GetAffiliatePerformanceRequest build() {
            GetAffiliatePerformanceRequest request =
                    new GetAffiliatePerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}