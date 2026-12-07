package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Map;

import org.junit.jupiter.api.Test;

class GetAttributeTreeRequestTest {

    @Test
    void commaSeparatedCategoryIds() {
        Map<String, String> m = GetAttributeTreeRequest.builder()
                .categoryIdList(Arrays.asList(1234L, 5678L))
                .language("en")
                .build()
                .toQueryParams();
        assertEquals("1234,5678", m.get("category_ids"));
        assertEquals("en", m.get("language"));
        assertEquals(2, m.size());
    }

    @Test
    void rejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> GetAttributeTreeRequest.builder()
                .language("en").build());
        assertThrows(IllegalArgumentException.class, () -> GetAttributeTreeRequest.builder()
                .categoryIdList(1L).build());
    }
}