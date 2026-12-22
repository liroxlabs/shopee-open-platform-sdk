package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class DeleteMessageRequestTest {

    @Test
    void buildsRequest() {
        DeleteMessageRequest.builder().messageId("1").messageType("text").build().toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteMessageRequest.builder().messageType("text").build());
        assertThrows(IllegalArgumentException.class,
                () -> DeleteMessageRequest.builder().messageId("1").messageType("video").build());
        assertThrows(IllegalArgumentException.class,
                () -> DeleteMessageRequest.builder().messageId("1").messageType("text")
                        .businessType(11).build());
    }
}