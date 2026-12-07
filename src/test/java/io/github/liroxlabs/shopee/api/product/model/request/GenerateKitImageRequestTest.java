package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class GenerateKitImageRequestTest {

    @Test
    void buildsValidRequest() {
        GenerateKitImageRequest.builder()
                .componentList(Collections.singletonList(KitImageComponentEntry.builder()
                        .componentItemId(892568916L)
                        .componentModelId(8501462426L)
                        .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsEmptyOverLimitOrBrokenEntry() {
        assertThrows(IllegalArgumentException.class,
                () -> GenerateKitImageRequest.builder().componentList(Collections.emptyList()).build());
        List<KitImageComponentEntry> ten = new ArrayList<KitImageComponentEntry>();
        for (int i = 0; i < 10; i++) {
            ten.add(KitImageComponentEntry.builder()
                    .componentItemId(1L).componentModelId(2L).build());
        }
        assertThrows(IllegalArgumentException.class,
                () -> GenerateKitImageRequest.builder().componentList(ten).build());
        assertThrows(IllegalArgumentException.class,
                () -> GenerateKitImageRequest.builder()
                        .componentList(Collections.singletonList(
                                KitImageComponentEntry.builder().componentItemId(1L).build()))
                        .build());
    }
}