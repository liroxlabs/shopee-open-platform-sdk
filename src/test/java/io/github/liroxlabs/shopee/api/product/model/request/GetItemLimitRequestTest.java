package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetItemLimitRequestTest {

    @Test
    void categoryIdInQuery() {
        Map<String, String> m = GetItemLimitRequest.builder().categoryId(113275L).build()
                .toQueryParams();
        assertEquals("113275", m.get("category_id"));
        assertEquals(1, m.size());
    }

    @Test
    void rejectsNonPositiveCategoryId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemLimitRequest.builder().categoryId(0).build());
    }
}