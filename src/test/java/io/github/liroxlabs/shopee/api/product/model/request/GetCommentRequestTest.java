package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetCommentRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetCommentRequest.builder()
                .itemId(16509872L)
                .commentId(120590834L)
                .pageSize(10)
                .build()
                .toQueryParams();
        assertEquals("16509872", m.get("item_id"));
        assertEquals("120590834", m.get("comment_id"));
        assertEquals("10", m.get("page_size"));
        assertNull(m.get("cursor"));
    }

    @Test
    void cursorIncludedWhenSet() {
        Map<String, String> m = GetCommentRequest.builder()
                .itemId(1L)
                .commentId(2L)
                .cursor("20")
                .pageSize(10)
                .build()
                .toQueryParams();
        assertEquals("20", m.get("cursor"));
    }

    @Test
    void rejectsMissingRequired() {
        assertThrows(IllegalArgumentException.class, () -> GetCommentRequest.builder()
                .commentId(2L).pageSize(10).build());
        assertThrows(IllegalArgumentException.class, () -> GetCommentRequest.builder()
                .itemId(1L).pageSize(10).build());
        assertThrows(IllegalArgumentException.class, () -> GetCommentRequest.builder()
                .itemId(1L).commentId(2L).pageSize(0).build());
    }
}