package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;
import io.github.liroxlabs.shopee.api.order.enums.CancelOrderReason;

class CancelOrderRequestTest {

    @Test
    void serializesFullPayload() {
        CancelOrderRequest request = CancelOrderRequest.builder()
                .orderSn("201020SQQ5K2EP")
                .cancelReason(CancelOrderReason.OUT_OF_STOCK)
                .itemList(Collections.singletonList(
                        CancelOrderItem.builder().itemId(1680783L).modelId(327890123L).build()))
                .partialCancelItemList(Collections.singletonList(
                        PartialCancelItem.builder()
                                .itemId(1680783L)
                                .modelId(327890123L)
                                .modelQuantity(2L)
                                .build()))
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"order_sn\":\"201020SQQ5K2EP\",\"cancel_reason\":\"OUT_OF_STOCK\","
                        + "\"item_list\":[{\"item_id\":1680783,\"model_id\":327890123}],"
                        + "\"partial_cancel_item_list\":"
                        + "[{\"item_id\":1680783,\"model_id\":327890123,\"model_quantity\":2}]}",
                json);
    }

    @Test
    void omitsNullLists() {
        String json = new JsonMapper().writeValueAsString(
                CancelOrderRequest.builder()
                        .orderSn("201020SQQ5K2EP")
                        .cancelReason(CancelOrderReason.CUSTOMER_REQUEST)
                        .build()
                        .toPayload());
        assertEquals("{\"order_sn\":\"201020SQQ5K2EP\",\"cancel_reason\":\"CUSTOMER_REQUEST\"}",
                json);
    }

    @Test
    void outOfStockRequiresItemList() {
        assertThrows(IllegalArgumentException.class, () -> CancelOrderRequest.builder()
                .orderSn("SN")
                .cancelReason(CancelOrderReason.OUT_OF_STOCK)
                .build());
    }

    @Test
    void rejectsMissingCancelReason() {
        assertThrows(IllegalArgumentException.class,
                () -> CancelOrderRequest.builder().orderSn("SN").build());
    }

    @Test
    void rejectsPartialItemWithoutQuantity() {
        assertThrows(IllegalArgumentException.class, () -> CancelOrderRequest.builder()
                .orderSn("SN")
                .cancelReason(CancelOrderReason.CUSTOMER_REQUEST)
                .partialCancelItemList(Collections.singletonList(
                        PartialCancelItem.builder().itemId(1L).modelId(2L).build()))
                .build());
    }
}