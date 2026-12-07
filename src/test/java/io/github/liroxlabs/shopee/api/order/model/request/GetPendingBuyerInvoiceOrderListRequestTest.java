package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetPendingBuyerInvoiceOrderListRequestTest {

    @Test
    void requiredAndOptionalFieldsInQuery() {
        Map<String, String> m = GetPendingBuyerInvoiceOrderListRequest.builder()
                .pageSize(10)
                .cursor("20")
                .build()
                .toQueryParams();
        assertEquals("10", m.get("page_size"));
        assertEquals("20", m.get("cursor"));
    }

    @Test
    void omitsNullCursor() {
        Map<String, String> m = GetPendingBuyerInvoiceOrderListRequest.builder()
                .pageSize(50)
                .build()
                .toQueryParams();
        assertNull(m.get("cursor"));
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> GetPendingBuyerInvoiceOrderListRequest.builder().pageSize(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetPendingBuyerInvoiceOrderListRequest.builder().pageSize(101).build());
    }
}