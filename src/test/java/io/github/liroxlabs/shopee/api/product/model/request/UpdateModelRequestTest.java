package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class UpdateModelRequestTest {

    @Test
    void buildsValidRequest() {
        UpdateModelRequest.builder().itemId(1000L)
                .model(Collections.singletonList(UpdateModelEntry.builder()
                        .modelId(1625698439L)
                        .modelSku("abc")
                        .modelStatus("NORMAL")
                        .weight(1.1)
                        .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () -> UpdateModelRequest.builder()
                .itemId(1L)
                .model(Collections.singletonList(UpdateModelEntry.builder()
                        .modelId(1L).modelSku("a").modelStatus("WEIRD").build()))
                .build());
    }

    @Test
    void rejectsMissingModelId() {
        assertThrows(IllegalArgumentException.class, () -> UpdateModelRequest.builder()
                .itemId(1L)
                .model(Collections.singletonList(UpdateModelEntry.builder()
                        .modelSku("a").build()))
                .build());
    }
}