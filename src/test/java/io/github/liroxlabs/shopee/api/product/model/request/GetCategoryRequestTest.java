package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetCategoryRequestTest {

    @Test
    void languageInQuery() {
        Map<String, String> m = GetCategoryRequest.builder().language("zh-hans").build()
                .toQueryParams();
        assertEquals("zh-hans", m.get("language"));
        assertEquals(1, m.size());
    }

    @Test
    void rejectsBlankLanguage() {
        assertThrows(IllegalArgumentException.class,
                () -> GetCategoryRequest.builder().language("  ").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCategoryRequest.builder().build());
    }
}