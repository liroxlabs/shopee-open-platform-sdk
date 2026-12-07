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
 * Request of {@code v2.ams.get_shop_performance}: the shop-level AMS
 * performance summary of a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopPerformanceRequest {

    /** Applicable values of {@code period_type}. */
    public static final List<String> PERIOD_TYPES =
            Arrays.asList("Day", "Week", "Month", "Last7d", "Last30d");

    /** Applicable values of {@code order_type}. */
    public static final List<String> ORDER_TYPES =
            Arrays.asList("PlacedOrder", "ConfirmedOrder");

    /** Applicable values of {@code channel}. */
    public static final List<String> CHANNELS = Arrays.asList(
            "AllChannel", "SocialMedia", "ShopeeVideo", "LiveStreaming");

    /**
     * Period type: Day, Week, Month, Last7d or Last30d. For Day the
     * start/end dates must be the same day; for Week the range must be a
     * full Sunday-to-Saturday week; for Month a full calendar month.
     */
    private String periodType;

    /** Start date in YYYYMMDD. */
    private String startDate;

    /** End date in YYYYMMDD. */
    private String endDate;

    /** Order type: PlacedOrder or ConfirmedOrder. */
    private String orderType;

    /** Channel: AllChannel, SocialMedia, ShopeeVideo or LiveStreaming. */
    private String channel;

    private GetShopPerformanceRequest(Builder b) {
        this.periodType = b.periodType;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.orderType = b.orderType;
        this.channel = b.channel;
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
        m.put("order_type", orderType);
        m.put("channel", channel);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (periodType == null || !PERIOD_TYPES.contains(periodType)) {
            throw new IllegalArgumentException(
                    "periodType must be one of " + PERIOD_TYPES
                            + ": " + periodType);
        }
        validateDate("startDate", startDate);
        validateDate("endDate", endDate);
        if (orderType == null || !ORDER_TYPES.contains(orderType)) {
            throw new IllegalArgumentException(
                    "orderType must be one of " + ORDER_TYPES
                            + ": " + orderType);
        }
        if (channel == null || !CHANNELS.contains(channel)) {
            throw new IllegalArgumentException(
                    "channel must be one of " + CHANNELS + ": " + channel);
        }
    }

    static void validateDate(String name, String value) {
        if (value == null || !value.matches("\\d{8}")) {
            throw new IllegalArgumentException(
                    name + " is required (format YYYYMMDD): " + value);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String periodType;
        private String startDate;
        private String endDate;
        private String orderType;
        private String channel;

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

        public Builder orderType(String orderType) {
            this.orderType = orderType;
            return this;
        }

        public Builder channel(String channel) {
            this.channel = channel;
            return this;
        }

        public GetShopPerformanceRequest build() {
            GetShopPerformanceRequest request = new GetShopPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}