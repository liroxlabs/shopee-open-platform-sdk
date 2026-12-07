package io.github.liroxlabs.shopee.api.chat.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class GetMessageRequestTest {

    @Test
    void buildsQueryParams() {
        GetMessageRequest req = GetMessageRequest.builder()
                .conversationId(948255757271305L)
                .pageSize(2)
                .messageIdList(Arrays.asList(1L, 2L))
                .build();
        assertEquals("948255757271305", req.toQueryParams().get("conversation_id"));
        assertEquals("2", req.toQueryParams().get("page_size"));
        assertEquals(Arrays.asList("1", "2"), req.toQueryParamsMulti().get("message_id_list"));
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMessageRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMessageRequest.builder().conversationId(1L).pageSize(61).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMessageRequest.builder().conversationId(1L).offset("abc").build());
        GetMessageRequest req = GetMessageRequest.builder().conversationId(1L).build();
        assertTrue(req.toQueryParamsMulti().isEmpty());
    }
}