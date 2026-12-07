package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class SplitOrderRequestTest {

    @Test
    void serializesPayload() {
        SplitOrderRequest request = SplitOrderRequest.builder()
                .orderSn("230914AV5TVWC2")
                .packageList(Arrays.asList(
                        SplitOrderPackage.builder()
                                .itemList(Collections.singletonList(
                                        SplitOrderItem.builder()
                                                .itemId(101089151L)
                                                .modelId(10004405040L)
                                                .modelQuantity(2)
                                                .build()))
                                .build(),
                        SplitOrderPackage.builder()
                                .itemList(Collections.singletonList(
                                        SplitOrderItem.builder()
                                                .itemId(843019657L)
                                                .modelId(0L)
                                                .build()))
                                .build()))
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"order_sn\":\"230914AV5TVWC2\",\"package_list\":"
                        + "[{\"item_list\":[{\"item_id\":101089151,\"model_id\":10004405040,"
                        + "\"model_quantity\":2}]},"
                        + "{\"item_list\":[{\"item_id\":843019657,\"model_id\":0}]}]}",
                json);
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class, () -> SplitOrderRequest.builder()
                .packageList(Collections.singletonList(SplitOrderPackage.builder()
                        .itemList(Collections.singletonList(SplitOrderItem.builder()
                                .itemId(1L).modelId(0L).build()))
                        .build()))
                .build());
    }

    @Test
    void rejectsEmptyPackageList() {
        assertThrows(IllegalArgumentException.class,
                () -> SplitOrderRequest.builder().orderSn("SN").packageList(Collections.emptyList()).build());
    }

    @Test
    void rejectsMoreThan30Packages() {
        java.util.List<SplitOrderPackage> packages = new java.util.ArrayList<SplitOrderPackage>();
        for (int i = 0; i < 31; i++) {
            packages.add(SplitOrderPackage.builder()
                    .itemList(Collections.singletonList(SplitOrderItem.builder()
                            .itemId(1L).modelId(0L).build()))
                    .build());
        }
        assertThrows(IllegalArgumentException.class,
                () -> SplitOrderRequest.builder().orderSn("SN").packageList(packages).build());
    }

    @Test
    void rejectsPackageWithoutItems() {
        assertThrows(IllegalArgumentException.class, () -> SplitOrderRequest.builder()
                .orderSn("SN")
                .packageList(Collections.singletonList(
                        SplitOrderPackage.builder().itemList(Collections.emptyList()).build()))
                .build());
    }
}