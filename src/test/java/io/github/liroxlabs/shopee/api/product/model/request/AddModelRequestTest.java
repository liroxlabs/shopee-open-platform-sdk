package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AddModelRequestTest {

    private AddModelEntry entry() {
        return AddModelEntry.builder()
                .tierIndex(Collections.singletonList(0))
                .originalPrice(38.3)
                .modelSku("SKU")
                .sellerStock(Collections.singletonList(AddModelEntry.AddModelStockEntry.builder()
                        .stock(0).build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        AddModelRequest.builder().itemId(1000L)
                .modelList(Collections.singletonList(entry()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsInvalidEntry() {
        assertThrows(IllegalArgumentException.class, () -> AddModelRequest.builder()
                .itemId(1L)
                .modelList(Collections.singletonList(AddModelEntry.builder()
                        .tierIndex(Collections.singletonList(0))
                        .originalPrice(38.3)
                        .modelSku("SKU")
                        .gtinCode("123")
                        .build()))
                .build());
    }

    @Test
    void rejectsOver50() {
        java.util.List<AddModelEntry> list = new java.util.ArrayList<AddModelEntry>();
        for (int i = 0; i < 51; i++) {
            list.add(entry());
        }
        assertThrows(IllegalArgumentException.class,
                () -> AddModelRequest.builder().itemId(1L).modelList(list).build());
    }
}