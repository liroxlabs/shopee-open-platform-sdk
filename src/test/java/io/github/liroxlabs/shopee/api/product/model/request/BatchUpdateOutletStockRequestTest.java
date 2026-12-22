package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class BatchUpdateOutletStockRequestTest {

    @Test
    void buildsValidRequest() {
        BatchUpdateOutletStockRequest.builder()
                .itemList(Collections.singletonList(
                        BatchUpdateOutletStockRequest.BatchUpdateOutletStockItemEntry.builder()
                                .outletShopId(100001L)
                                .itemId(910001L)
                                .stockList(Collections.singletonList(
                                        BatchUpdateOutletStockRequest
                                                .BatchUpdateOutletStockModelEntry.builder()
                                                .modelId(0L)
                                                .sellerStock(Collections.singletonList(
                                                        SellerStockEntry.builder()
                                                                .locationId("")
                                                                .stock(10L)
                                                                .build()))
                                                .build()))
                                .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsEmptyStockLists() {
        BatchUpdateOutletStockRequest.BatchUpdateOutletStockItemEntry badItem =
                BatchUpdateOutletStockRequest.BatchUpdateOutletStockItemEntry.builder()
                        .outletShopId(1L).itemId(1L).stockList(Collections.emptyList()).build();
        assertThrows(IllegalArgumentException.class, badItem::validate);
        BatchUpdateOutletStockRequest.BatchUpdateOutletStockModelEntry badModel =
                BatchUpdateOutletStockRequest.BatchUpdateOutletStockModelEntry.builder()
                        .modelId(0L).build();
        assertThrows(IllegalArgumentException.class, badModel::validate);
    }
}
