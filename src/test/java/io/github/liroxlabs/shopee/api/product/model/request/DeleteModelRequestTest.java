package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DeleteModelRequestTest {

    @Test
    void buildsValidRequest() {
        DeleteModelRequest.builder().itemId(1000L).modelId(3456L).build().toPayload();
    }

    @Test
    void rejectsMissingFields() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteModelRequest.builder().modelId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> DeleteModelRequest.builder().itemId(1L).build());
    }
}