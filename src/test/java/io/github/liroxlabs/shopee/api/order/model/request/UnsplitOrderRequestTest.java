package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.core.json.JsonMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UnsplitOrderRequestTest {

    @Test
    void serializesPayload() {
        String json = new JsonMapper().writeValueAsString(
                UnsplitOrderRequest.builder().orderSn("2012312AVA7HVN").build().toPayload());
        assertEquals("{\"order_sn\":\"2012312AVA7HVN\"}", json);
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class,
                () -> UnsplitOrderRequest.builder().build());
    }
}