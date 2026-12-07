package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetKitItemInfoRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetKitItemInfoRequest.builder().itemId(28001430L).build().toQueryParams();
        assertEquals("28001430", m.get("item_id"));
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetKitItemInfoRequest.builder().itemId(0L).build());
    }
}