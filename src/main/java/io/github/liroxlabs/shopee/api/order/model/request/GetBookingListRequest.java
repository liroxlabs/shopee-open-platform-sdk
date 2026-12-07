package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.api.order.enums.BookingStatus;

/**
 * Request of {@code v2.order.get_booking_list}
 * ({@code GET /api/v2/order/get_booking_list}).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code time_from} / {@code time_to} required, range max 15 days</li>
 *   <li>{@code page_size} between 1 and 100</li>
 *   <li>at most one {@code booking_status} filter per call</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetBookingListRequest {

    private static final long MAX_RANGE_SECONDS = 15L * 24 * 60 * 60;

    private final TimeRangeField timeRangeField;
    private final long timeFrom;
    private final long timeTo;
    private final int pageSize;
    private final String cursor;
    private final BookingStatus bookingStatus;

    private GetBookingListRequest(Builder b) {
        this.timeRangeField = b.timeRangeField;
        this.timeFrom = b.timeFrom;
        this.timeTo = b.timeTo;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
        this.bookingStatus = b.bookingStatus;
    }

    public static Builder builder() {
        return new Builder();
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
        if (bookingStatus != null && bookingStatus != BookingStatus.UNKNOWN) {
            m.put("booking_status", bookingStatus.value());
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

    public static final class Builder {

        private TimeRangeField timeRangeField;
        private long timeFrom;
        private long timeTo;
        private int pageSize;
        private String cursor;
        private BookingStatus bookingStatus;

        /** Required: which timestamp field the range filters on. */
        public Builder timeRangeField(TimeRangeField timeRangeField) {
            this.timeRangeField = timeRangeField;
            return this;
        }

        /** Required: range start, unix seconds. */
        public Builder timeFrom(long timeFrom) {
            this.timeFrom = timeFrom;
            return this;
        }

        /** Required: range end, unix seconds (max 15 days after timeFrom). */
        public Builder timeTo(long timeTo) {
            this.timeTo = timeTo;
            return this;
        }

        /** Required: entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Cursor of the next page (from the result's booking list items). */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /** Optional: one booking status filter per call. */
        public Builder bookingStatus(BookingStatus bookingStatus) {
            this.bookingStatus = bookingStatus;
            return this;
        }

        public GetBookingListRequest build() {
            GetBookingListRequest request = new GetBookingListRequest(this);
            request.validate();
            return request;
        }
    }
}