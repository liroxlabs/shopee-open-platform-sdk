package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdatePriceRequestTest {

    @Test
    void buildsValidRequest() {
        UpdatePriceRequest req = UpdatePriceRequest.builder()
                .itemId(1000L)
                .priceList(Collections.singletonList(
                        PriceUpdateEntry.builder().modelId(0L).originalPrice(11.11).build()))
                .build();
        req.toPayload();
    }

    @Test
    void rejectsMissingPrice() {
        assertThrows(IllegalArgumentException.class, () -> UpdatePriceRequest.builder()
                .itemId(1L)
                .priceList(Collections.singletonList(PriceUpdateEntry.builder().modelId(0L).build()))
                .build());
    }

    @Test
    void rejectsNonPositivePrice() {
        assertThrows(IllegalArgumentException.class, () -> UpdatePriceRequest.builder()
                .itemId(1L)
                .priceList(Collections.singletonList(
                        PriceUpdateEntry.builder().modelId(0L).originalPrice(0.0).build()))
                .build());
    }

    @Test
    void rejectsEmptyPriceList() {
        assertThrows(IllegalArgumentException.class, () -> UpdatePriceRequest.builder()
                .itemId(1L)
                .priceList(Collections.<PriceUpdateEntry>emptyList())
                .build());
    }
}