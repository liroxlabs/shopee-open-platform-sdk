package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class GetEstimateCancelValueRequestTest {

    @Test
    void serializesPayload() {
        GetEstimateCancelValueRequest request = GetEstimateCancelValueRequest.builder()
                .orderSn("2012300NQJVTYN")
                .partialCancelItemList(Collections.singletonList(
                        PartialCancelItem.builder()
                                .itemId(1680783L)
                                .modelId(327890123L)
                                .orderItemId(1L)
                                .promotionGroupId(0L)
                                .modelQuantity(2L)
                                .build()))
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"order_sn\":\"2012300NQJVTYN\",\"partial_cancel_item_list\":"
                        + "[{\"item_id\":1680783,\"model_id\":327890123,\"order_item_id\":1,"
                        + "\"promotion_group_id\":0,\"model_quantity\":2}]}",
                json);
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class, () -> GetEstimateCancelValueRequest.builder()
                .partialCancelItemList(Collections.singletonList(
                        PartialCancelItem.builder().itemId(1L).modelId(2L).modelQuantity(1L).build()))
                .build());
    }

    @Test
    void rejectsMissingPartialItemList() {
        assertThrows(IllegalArgumentException.class,
                () -> GetEstimateCancelValueRequest.builder().orderSn("SN").build());
    }
}