package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class InitTierVariationRequestTest {

    private AddModelEntry model() {
        return AddModelEntry.builder()
                .tierIndex(Collections.singletonList(0))
                .originalPrice(38.3)
                .modelSku("SKU")
                .build();
    }

    private TierVariationEntry tier() {
        return TierVariationEntry.builder()
                .name("Color")
                .optionList(Collections.singletonList(
                        TierVariationEntry.TierVariationOptionEntry.builder()
                                .option("Red")
                                .build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        InitTierVariationRequest.builder()
                .itemId(43464493923L)
                .model(Collections.singletonList(model()))
                .tierVariation(Collections.singletonList(tier()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsWithoutAnyVariation() {
        assertThrows(IllegalArgumentException.class, () -> InitTierVariationRequest.builder()
                .itemId(1L)
                .model(Collections.singletonList(model()))
                .build());
    }
}