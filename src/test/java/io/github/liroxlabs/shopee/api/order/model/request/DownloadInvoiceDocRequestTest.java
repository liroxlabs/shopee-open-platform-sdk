package io.github.liroxlabs.shopee.api.order.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DownloadInvoiceDocRequestTest {

    @Test
    void orderSnInQuery() {
        Map<String, String> m = DownloadInvoiceDocRequest.builder()
                .orderSn("201218V2Y6E59M")
                .build()
                .toQueryParams();
        assertEquals("201218V2Y6E59M", m.get("order_sn"));
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class,
                () -> DownloadInvoiceDocRequest.builder().build());
    }
}