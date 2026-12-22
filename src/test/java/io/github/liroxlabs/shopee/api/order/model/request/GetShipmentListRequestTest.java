package io.github.liroxlabs.shopee.api.order.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GetShipmentListRequestTest {

    @Test
    void requiredAndOptionalFieldsInQuery() {
        Map<String, String> m = GetShipmentListRequest.builder()
                .pageSize(20)
                .cursor("abc")
                .build()
                .toQueryParams();
        assertEquals("20", m.get("page_size"));
        assertEquals("abc", m.get("cursor"));
    }

    @Test
    void omitsNullCursor() {
        Map<String, String> m = GetShipmentListRequest.builder()
                .pageSize(100)
                .build()
                .toQueryParams();
        assertEquals("100", m.get("page_size"));
        assertNull(m.get("cursor"));
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> GetShipmentListRequest.builder().pageSize(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShipmentListRequest.builder().pageSize(101).build());
    }
}