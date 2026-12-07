package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class UpdateTierVariationRequestTest {

    @Test
    void buildsMinimalRequestLikeDocSample() {
        // doc sample submits only item_id + tier_variation
        UpdateTierVariationRequest.builder()
                .itemId(1000L)
                .tierVariation(Collections.singletonList(TierVariationEntry.builder()
                        .name("Color")
                        .optionList(Collections.singletonList(
                                TierVariationEntry.TierVariationOptionEntry.builder()
                                        .option("Red")
                                        .build()))
                        .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsInvalidModelEntry() {
        assertThrows(IllegalArgumentException.class, () -> UpdateTierVariationRequest.builder()
                .itemId(1L)
                .modelList(Collections.singletonList(
                        UpdateTierVariationModelEntry.builder().tierIndex(Collections.singletonList(0L)).build()))
                .build());
    }
}