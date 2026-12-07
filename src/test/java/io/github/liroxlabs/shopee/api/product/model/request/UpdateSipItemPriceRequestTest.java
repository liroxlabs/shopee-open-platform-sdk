package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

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