package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ReadConversationRequestTest {

    @Test
    void buildsRequest() {
        ReadConversationRequest.builder()
                .conversationId(1L).lastReadMessageId("2064780411604648076").build().toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> ReadConversationRequest.builder().lastReadMessageId("1").build());
        assertThrows(IllegalArgumentException.class,
                () -> ReadConversationRequest.builder().conversationId(1L).build());
    }
}