package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetRecommendAttributeRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetRecommendAttributeRequest.builder()
                .itemName("Ipone 11")
                .coverImageId("e9a76cf159c3e7f12510a7017e120467")
                .categoryId(14695L)
                .build()
                .toQueryParams();
        assertEquals("Ipone 11", m.get("item_name"));
        assertEquals("e9a76cf159c3e7f12510a7017e120467", m.get("cover_image_id"));
        assertEquals("14695", m.get("category_id"));
        assertEquals(3, m.size());
    }

    @Test
    void coverImageIdOptional() {
        Map<String, String> m = GetRecommendAttributeRequest.builder()
                .itemName("Ipone 11")
                .categoryId(14695L)
                .build()
                .toQueryParams();
        assertTrue(m.keySet().size() == 2, m.toString());
    }

    @Test
    void rejectsMissingRequired() {
        assertThrows(IllegalArgumentException.class,
                () -> GetRecommendAttributeRequest.builder().categoryId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetRecommendAttributeRequest.builder().itemName("a").build());
    }
}