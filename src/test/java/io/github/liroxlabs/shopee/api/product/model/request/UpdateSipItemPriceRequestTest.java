package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateSipItemPriceRequestTest {

    @Test
    void buildsValidRequest() {
        UpdateSipItemPriceRequest req = UpdateSipItemPriceRequest.builder()
                .itemId(1000L)
                .sipItemPrice(Collections.singletonList(
                        SipItemPriceEntry.builder().modelId(0L).sipItemPrice(99.5).build()))
                .build();
        req.toPayload();
    }

    @Test
    void rejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> UpdateSipItemPriceRequest.builder()
                .itemId(1L)
                .sipItemPrice(Collections.<SipItemPriceEntry>emptyList())
                .build());
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> SipItemPriceEntry.builder().modelId(0L).sipItemPrice(-1.0).build().validate());
    }
}