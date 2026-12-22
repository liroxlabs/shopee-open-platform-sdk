package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_tracking_number_list}:
 * the courier delivery tracking numbers / binding ids of a time range
 * (paged by cursor).
 *
 * <p>The range is given either as dates ({@code fromDate}/{@code toDate},
 * YYYY-MM-DD) or as unix timestamps ({@code fromTimestamp}/
 * {@code toTimestamp}); when both are given the timestamps win.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryTrackingNumberListRequest {

    /** Available time range types. */
    public static final String[] TIME_RANGE_TYPES = { "create_time", "update_time" };

    /** The start of the date range (YYYY-MM-DD). */
    private String fromDate;

    /** The end of the date range (YYYY-MM-DD, whole day included). */
    private String toDate;

    /** The time field the range applies to (create_time / update_time). */
    private String timeRangeType;

    /** Start of the range in unix seconds (with toTimestamp). */
    private Long fromTimestamp;

    /** End of the range in unix seconds (with fromTimestamp). */
    private Long toTimestamp;

    /** Maximum number of entries per page. */
    private Long pageSize;

    /** Starting entry of the page (default empty). */
    private String cursor;

    private GetCourierDeliveryTrackingNumberListRequest(
            String fromDate,
            String toDate,
            String timeRangeType,
            Long fromTimestamp,
            Long toTimestamp,
            Long pageSize,
            String cursor) {
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.timeRangeType = timeRangeType;
        this.fromTimestamp = fromTimestamp;
        this.toTimestamp = toTimestamp;
        this.pageSize = pageSize;
        this.cursor = cursor;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (fromDate != null) {
            m.put("from_date", fromDate);
        }
        if (toDate != null) {
            m.put("to_date", toDate);
        }
        if (timeRangeType != null) {
            m.put("time_range_type", timeRangeType);
        }
        if (fromTimestamp != null) {
            m.put("from_timestamp", fromTimestamp);
        }
        if (toTimestamp != null) {
            m.put("to_timestamp", toTimestamp);
        }
        if (pageSize != null) {
            m.put("page_size", pageSize);
        }
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        return m;
    }

    /** @throws IllegalArgumentException when the range is invalid */
    public void validate() {
        if (fromDate != null) {
            FirstMileValidate.date("fromDate", fromDate);
        }
        if (toDate != null) {
            FirstMileValidate.date("toDate", toDate);
        }
        boolean hasDates = fromDate != null && toDate != null;
        boolean hasTimestamps = fromTimestamp != null && toTimestamp != null;
        if (!hasDates && !hasTimestamps) {
            throw new IllegalArgumentException(
                    "pass both fromDate+toDate or both fromTimestamp+toTimestamp");
        }
        if (hasTimestamps && toTimestamp < fromTimestamp) {
            throw new IllegalArgumentException("toTimestamp must not be earlier than fromTimestamp");
        }
        if (timeRangeType != null) {
            boolean known = false;
            for (String t : TIME_RANGE_TYPES) {
                if (t.equalsIgnoreCase(timeRangeType)) {
                    known = true;
                    break;
                }
            }
            if (!known) {
                throw new IllegalArgumentException(
                        "timeRangeType must be create_time or update_time: " + timeRangeType);
            }
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be 1-100: " + pageSize);
        }
    }
}