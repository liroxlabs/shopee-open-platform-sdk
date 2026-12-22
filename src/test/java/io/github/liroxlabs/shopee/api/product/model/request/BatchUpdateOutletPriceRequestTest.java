package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class BatchUpdateOutletPriceRequestTest {

    private BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry item() {
        return BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry.builder()
                .outletShopId(100001L)
                .itemId(910001L)
                .priceList(Collections.singletonList(
                        BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceModelEntry.builder()
                                .modelId(0L)
                                .originalPrice(52.4)
                                .build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        BatchUpdateOutletPriceRequest.builder().itemList(Collections.singletonList(item()))
                .build().toPayload();
    }

    @Test
    void rejectsOver100AndBadPrice() {
        List<BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry> many =
                new ArrayList<BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry>();
        for (int i = 0; i < 101; i++) {
            many.add(item());
        }
        assertThrows(IllegalArgumentException.class,
                () -> BatchUpdateOutletPriceRequest.builder().itemList(many).build());
        BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry badEntry =
                BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry.builder()
                        .outletShopId(1L).itemId(1L)
                        .priceList(Collections.singletonList(
                                BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceModelEntry
                                        .builder().originalPrice(0.0).build()))
                        .build();
        assertThrows(IllegalArgumentException.class, badEntry::validate);
        assertThrows(IllegalArgumentException.class,
                () -> BatchUpdateOutletPriceRequest.builder().itemList(Collections.emptyList()).build());
    }
}