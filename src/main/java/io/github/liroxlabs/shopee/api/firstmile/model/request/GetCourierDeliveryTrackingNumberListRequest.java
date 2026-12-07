package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_tracking_number_list}:
 * the courier delivery tracking numbers / binding ids of a time range
 * (paged by cursor).
 *
 * <p>The range is given either as dates ({@code fromDate}/{@code toDate},
 * YYYY-MM-DD) or as unix timestamps ({@code fromTimestamp}/
 * {@code toTimestamp}); when both are given the timestamps win.
 */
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

    private GetCourierDeliveryTrackingNumberListRequest(Builder b) {
        this.fromDate = b.fromDate;
        this.toDate = b.toDate;
        this.timeRangeType = b.timeRangeType;
        this.fromTimestamp = b.fromTimestamp;
        this.toTimestamp = b.toTimestamp;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String fromDate;
        private String toDate;
        private String timeRangeType;
        private Long fromTimestamp;
        private Long toTimestamp;
        private Long pageSize;
        private String cursor;

        public Builder fromDate(String fromDate) {
            this.fromDate = fromDate;
            return this;
        }

        public Builder toDate(String toDate) {
            this.toDate = toDate;
            return this;
        }

        public Builder timeRangeType(String timeRangeType) {
            this.timeRangeType = timeRangeType;
            return this;
        }

        public Builder fromTimestamp(Long fromTimestamp) {
            this.fromTimestamp = fromTimestamp;
            return this;
        }

        public Builder toTimestamp(Long toTimestamp) {
            this.toTimestamp = toTimestamp;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetCourierDeliveryTrackingNumberListRequest build() {
            GetCourierDeliveryTrackingNumberListRequest request =
                    new GetCourierDeliveryTrackingNumberListRequest(this);
            request.validate();
            return request;
        }
    }
}