package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SendMessageRequestTest {

    private static SendMessageRequest.MessageContentRequest textContent(String text) {
        SendMessageRequest.MessageContentRequest c =
                new SendMessageRequest.MessageContentRequest();
        c.setText(text);
        return c;
    }

    @Test
    void buildsTextMessage() {
        SendMessageRequest.builder().toId(1L).messageType("text")
                .content(textContent("hi")).build().toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> SendMessageRequest.builder().messageType("text")
                        .content(textContent("hi")).build());
        assertThrows(IllegalArgumentException.class,
                () -> SendMessageRequest.builder().toId(1L).messageType("unknown")
                        .content(textContent("hi")).build());
        assertThrows(IllegalArgumentException.class,
                () -> SendMessageRequest.builder().toId(1L).messageType("text").build());
        // type/content mismatch: text type without text
        assertThrows(IllegalArgumentException.class,
                () -> SendMessageRequest.builder().toId(1L).messageType("sticker")
                        .content(textContent("hi")).build());
        // affiliate chat requires conversation id
        assertThrows(IllegalArgumentException.class,
                () -> SendMessageRequest.builder().toId(1L).messageType("text")
                        .content(textContent("hi")).businessType(11).build());
    }
}