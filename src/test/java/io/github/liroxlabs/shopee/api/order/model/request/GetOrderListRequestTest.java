package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;
import io.github.liroxlabs.shopee.api.common.ResponseOptionalFields;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.api.order.enums.OrderStatus;

class GetOrderListRequestTest {

    private GetOrderListRequest base() {
        return GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1607235072L)
                .timeTo(1608271872L)
                .pageSize(20)
                .build();
    }

    @Test
    void requiredFieldsInQuery() {
        Map<String, String> m = base().toQueryParams();
        assertEquals("create_time", m.get("time_range_field"));
        assertEquals("1607235072", m.get("time_from"));
        assertEquals("1608271872", m.get("time_to"));
        assertEquals("20", m.get("page_size"));
        assertNull(m.get("cursor"));
        assertNull(m.get("order_status"));
        assertNull(m.get("response_optional_fields"));
        assertNull(m.get("request_order_status_pending"));
        assertNull(m.get("logistics_channel_id"));
    }

    @Test
    void optionalFieldsWhenSet() {
        Map<String, String> m = GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.UPDATE_TIME)
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(1)
                .cursor("abc")
                .orderStatus(OrderStatus.READY_TO_SHIP)
                .responseOptionalFields(ResponseOptionalFields.ORDER_STATUS)
                .requestOrderStatusPending(true)
                .logisticsChannelId(91007)
                .build()
                .toQueryParams();
        assertEquals("update_time", m.get("time_range_field"));
        assertEquals("abc", m.get("cursor"));
        assertEquals("READY_TO_SHIP", m.get("order_status"));
        assertEquals("order_status", m.get("response_optional_fields"));
        assertEquals("true", m.get("request_order_status_pending"));
        assertEquals("91007", m.get("logistics_channel_id"));
    }

    @Test
    void rejectsRangeOver15Days() {
        assertThrows(IllegalArgumentException.class, () -> GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1_000_000_000L)
                .timeTo(1_000_000_000L + 16L * 24 * 60 * 60)
                .pageSize(20)
                .build());
    }

    @Test
    void rejectsInvertedRange() {
        assertThrows(IllegalArgumentException.class, () -> GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(100L)
                .timeTo(50L)
                .pageSize(20)
                .build());
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(101)
                .build());
        assertThrows(IllegalArgumentException.class, () -> GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(0)
                .build());
    }

    @Test
    void rejectsMissingRequiredField() {
        assertThrows(IllegalArgumentException.class, () -> GetOrderListRequest.builder()
                .timeFrom(1L)
                .timeTo(2L)
                .pageSize(10)
                .build());
    }
}