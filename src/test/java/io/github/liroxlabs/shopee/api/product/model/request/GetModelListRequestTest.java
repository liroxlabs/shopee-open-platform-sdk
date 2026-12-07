package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetModelListRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetModelListRequest.builder().itemId(178312L).build().toQueryParams();
        assertEquals("178312", m.get("item_id"));
        assertEquals(1, m.size());
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetModelListRequest.builder().itemId(0L).build());
    }
}