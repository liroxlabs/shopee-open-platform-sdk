package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetItemTenureInfoRequestTest {

    @Test
    void defaultsItemIdToZero() {
        GetItemTenureInfoRequest request = GetItemTenureInfoRequest.builder().build();
        assertEquals(0L, request.getItemId().longValue());
        request.toPayload();
    }

    @Test
    void rejectsNegativeItemId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemTenureInfoRequest.builder().itemId(-1L).build());
    }
}