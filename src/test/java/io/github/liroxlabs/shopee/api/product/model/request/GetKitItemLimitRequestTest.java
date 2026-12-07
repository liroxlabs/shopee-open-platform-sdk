package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetKitItemLimitRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetKitItemLimitRequest.builder().categoryId(400055L).build().toQueryParams();
        assertEquals("400055", m.get("category_id"));
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetKitItemLimitRequest.builder().categoryId(0L).build());
    }
}