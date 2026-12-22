package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.common.ResponseOptionalFields;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.api.order.enums.OrderStatus;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.order.get_order_list}
 * ({@code GET /api/v2/order/get_order_list}).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code time_from} / {@code time_to} required, range max 15 days</li>
 *   <li>{@code page_size} between 1 and 100</li>
 *   <li>at most one {@code order_status} filter per call</li>
 * </ul>
 *
 * <p>Optional fields stay null and are simply not sent.
 * @author lizhibao
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetOrderListRequest {

    private static final long MAX_RANGE_SECONDS = 15L * 24 * 60 * 60;

    private final TimeRangeField timeRangeField;
    private final long timeFrom;
    private final long timeTo;
    private final int pageSize;
    private final String cursor;
    private final OrderStatus orderStatus;
    private final ResponseOptionalFields responseOptionalFields;
    private final Boolean requestOrderStatusPending;
    private final Integer logisticsChannelId;

    private GetOrderListRequest(
            final TimeRangeField timeRangeField,
            final long timeFrom,
            final long timeTo,
            final int pageSize,
            final String cursor,
            final OrderStatus orderStatus,
            final ResponseOptionalFields responseOptionalFields,
            final Boolean requestOrderStatusPending,
            final Integer logisticsChannelId) {
        this.timeRangeField = timeRangeField;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.pageSize = pageSize;
        this.cursor = cursor;
        this.orderStatus = orderStatus;
        this.responseOptionalFields = responseOptionalFields;
        this.requestOrderStatusPending = requestOrderStatusPending;
        this.logisticsChannelId = logisticsChannelId;
        validate();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("time_range_field", timeRangeField.value());
        m.put("time_from", String.valueOf(timeFrom));
        m.put("time_to", String.valueOf(timeTo));
        m.put("page_size", String.valueOf(pageSize));
        if (cursor != null && !cursor.isEmpty()) {
            m.put("cursor", cursor);
        }
        if (orderStatus != null && orderStatus != OrderStatus.UNKNOWN) {
            m.put("order_status", orderStatus.value());
        }
        if (responseOptionalFields != null) {
            m.put("response_optional_fields", responseOptionalFields.value());
        }
        if (requestOrderStatusPending != null) {
            m.put("request_order_status_pending", String.valueOf(requestOrderStatusPending));
        }
        if (logisticsChannelId != null) {
            m.put("logistics_channel_id", String.valueOf(logisticsChannelId));
        }
        return m;
    }

    /** Validates required fields and the 15-day time window. */
    public void validate() {
        if (timeRangeField == null) {
            throw new IllegalArgumentException("timeRangeField is required");
        }
        if (timeFrom <= 0) {
            throw new IllegalArgumentException("timeFrom is required (unix seconds)");
        }
        if (timeTo <= 0) {
            throw new IllegalArgumentException("timeTo is required (unix seconds)");
        }
        if (timeTo < timeFrom) {
            throw new IllegalArgumentException("timeTo must be >= timeFrom");
        }
        if (timeTo - timeFrom > MAX_RANGE_SECONDS) {
            throw new IllegalArgumentException(
                    "The time range must not exceed 15 days (Shopee limitation)");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }
}