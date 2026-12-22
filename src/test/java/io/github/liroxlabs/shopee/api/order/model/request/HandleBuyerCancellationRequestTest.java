package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.order.enums.CancellationOperation;
import io.github.liroxlabs.shopee.core.json.JsonMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HandleBuyerCancellationRequestTest {

    @Test
    void serializesPayload() {
        String json = new JsonMapper().writeValueAsString(
                HandleBuyerCancellationRequest.builder()
                        .orderSn("201016F6B94MQK")
                        .operation(CancellationOperation.ACCEPT)
                        .build()
                        .toPayload());
        assertEquals("{\"order_sn\":\"201016F6B94MQK\",\"operation\":\"ACCEPT\"}", json);
    }

    @Test
    void rejectsMissingOperation() {
        assertThrows(IllegalArgumentException.class,
                () -> HandleBuyerCancellationRequest.builder().orderSn("SN").build());
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class,
                () -> HandleBuyerCancellationRequest.builder().operation(CancellationOperation.REJECT).build());
    }
}