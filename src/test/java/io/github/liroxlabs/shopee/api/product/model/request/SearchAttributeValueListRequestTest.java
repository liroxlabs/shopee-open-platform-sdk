package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SearchAttributeValueListRequestTest {

    @Test
    void defaultsCursorToZero() {
        SearchAttributeValueListRequest request = SearchAttributeValueListRequest.builder()
                .attributeId(5357L)
                .valueName("red")
                .limit(100L)
                .build();
        assertEquals(0L, request.getCursor().longValue());
        request.toPayload();
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> SearchAttributeValueListRequest.builder().valueName("red").limit(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchAttributeValueListRequest.builder().attributeId(1L).valueName("").limit(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchAttributeValueListRequest.builder().attributeId(1L).valueName("a").limit(101L).build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchAttributeValueListRequest.builder().attributeId(1L).valueName("a").build());
    }
}