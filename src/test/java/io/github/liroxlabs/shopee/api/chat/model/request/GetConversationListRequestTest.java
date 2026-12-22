package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetConversationListRequestTest {

    @Test
    void buildsDefaults() {
        GetConversationListRequest req = GetConversationListRequest.builder().build();
        assertEquals("older", req.toQueryParams().get("direction"));
        assertEquals("all", req.toQueryParams().get("type"));
        assertEquals("25", req.toQueryParams().get("page_size"));
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> GetConversationListRequest.builder().direction("newest").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetConversationListRequest.builder().type("closed").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetConversationListRequest.builder().pageSize(61).build());
    }
}