package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateStockRequestTest {

    private StockUpdateEntry entry(long modelId, long stock) {
        return StockUpdateEntry.builder()
                .modelId(modelId)
                .sellerStock(Collections.singletonList(
                        SellerStockEntry.builder().locationId("VN10XX2UZ").stock(stock).build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        UpdateStockRequest req = UpdateStockRequest.builder()
                .itemId(1000L)
                .stockList(Collections.singletonList(entry(0L, 50L)))
                .build();
        req.toPayload();
    }

    @Test
    void allowsMissingLocationId() {
        // location is optional (sellers without a warehouse) - stock alone is valid
        SellerStockEntry.builder().stock(5L).build().validate();
        StockUpdateEntry.builder()
                .modelId(0L)
                .sellerStock(Collections.singletonList(
                        SellerStockEntry.builder().stock(5L).build()))
                .build()
                .validate();
    }

    @Test
    void rejectsNegativeStock() {
        assertThrows(IllegalArgumentException.class,
                () -> SellerStockEntry.builder().stock(-1L).build().validate());
    }

    @Test
    void rejectsEmptyStockList() {
        assertThrows(IllegalArgumentException.class, () -> UpdateStockRequest.builder()
                .itemId(1L)
                .stockList(Collections.<StockUpdateEntry>emptyList())
                .build());
    }
}