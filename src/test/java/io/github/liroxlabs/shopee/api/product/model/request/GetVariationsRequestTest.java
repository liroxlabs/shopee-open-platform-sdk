package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetVariationsRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetVariationsRequest.builder()
                .categoryId(14646L).build().toQueryParams();
        assertEquals("14646", m.get("category_id"));
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVariationsRequest.builder().categoryId(0L).build());
    }
}