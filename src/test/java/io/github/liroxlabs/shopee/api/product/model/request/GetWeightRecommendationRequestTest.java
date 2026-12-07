package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class GetWeightRecommendationRequestTest {

    private GetWeightRecommendationRequest.Builder base() {
        return GetWeightRecommendationRequest.builder()
                .itemName("paper")
                .coverImageId("e9a76cf159c3e7f12510a7017e120467")
                .categoryId(100061L)
                .attributeList(Collections.singletonList(WeightAttributeEntry.builder()
                        .attributeId(100019L)
                        .attributeValueList(Collections.singletonList(
                                WeightAttributeValueEntry.builder()
                                        .valueId(1009L)
                                        .originalValueName("value")
                                        .valueUnit("kg")
                                        .build()))
                        .build()))
                .brandId(100021L);
    }

    @Test
    void normalDescription() {
        base().descriptionType("normal").description("some description").build().toPayload();
    }

    @Test
    void extendedDescription() {
        GetWeightRecommendationRequest req = base()
                .descriptionType("extended")
                .descriptionInfo(WeightDescriptionInfo.builder()
                        .extendedDescription(WeightDescriptionInfo.WeightExtendedDescription.builder()
                                .fieldList(Collections.singletonList(WeightDescriptionField.builder()
                                        .fieldType("text")
                                        .text("desc text")
                                        .build()))
                                .build())
                        .build())
                .build();
        req.toPayload();
    }

    @Test
    void rejectsInvalidType() {
        assertThrows(IllegalArgumentException.class,
                () -> base().descriptionType("weird").build());
        assertThrows(IllegalArgumentException.class,
                () -> base().descriptionType("normal").build());
    }
}