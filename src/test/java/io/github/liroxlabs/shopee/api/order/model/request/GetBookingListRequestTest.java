package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.api.order.enums.BookingStatus;

class GetBookingListRequestTest {

    @Test
    void requiredAndOptionalFieldsInQuery() {
        Map<String, String> m = GetBookingListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1607235072L)
                .timeTo(1608271872L)
                .pageSize(20)
                .cursor("abc")
                .bookingStatus(BookingStatus.READY_TO_SHIP)
                .build()
                .toQueryParams();
        assertEquals("create_time", m.get("time_range_field"));
        assertEquals("1607235072", m.get("time_from"));
        assertEquals("1608271872", m.get("time_to"));
        assertEquals("20", m.get("page_size"));
        assertEquals("abc", m.get("cursor"));
        assertEquals("READY_TO_SHIP", m.get("booking_status"));
    }

    @Test
    void omitsNullCursorAndStatus() {
        Map<String, String> m = GetBookingListRequest.builder()
                .timeRangeField(TimeRangeField.UPDATE_TIME)
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(1)
                .build()
                .toQueryParams();
        assertEquals("update_time", m.get("time_range_field"));
        assertNull(m.get("cursor"));
        assertNull(m.get("booking_status"));
    }

    @Test
    void rejectsRangeOver15Days() {
        assertThrows(IllegalArgumentException.class, () -> GetBookingListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1_000_000_000L)
                .timeTo(1_000_000_000L + 16L * 24 * 60 * 60)
                .pageSize(20)
                .build());
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> GetBookingListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(101)
                .build());
    }

    @Test
    void rejectsMissingRequiredField() {
        assertThrows(IllegalArgumentException.class, () -> GetBookingListRequest.builder()
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(10)
                .build());
    }
}