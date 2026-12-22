package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SendAutoreplyMessageRequestTest {

    private static SendAutoreplyMessageRequest.AutoreplyContent text(String t) {
        SendAutoreplyMessageRequest.AutoreplyContent c =
                new SendAutoreplyMessageRequest.AutoreplyContent();
        c.setText(t);
        return c;
    }

    @Test
    void buildsRequest() {
        SendAutoreplyMessageRequest.builder().toId(1L).content(text("hi")).build().toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> SendAutoreplyMessageRequest.builder().content(text("hi")).build());
        assertThrows(IllegalArgumentException.class,
                () -> SendAutoreplyMessageRequest.builder().toId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> SendAutoreplyMessageRequest.builder().toId(1L).businessType(11)
                        .content(text("hi")).build());
    }
}