package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class CategoryRecommendRequestTest {

    @Test
    void nameOnlyQuery() {
        Map<String, String> m = CategoryRecommendRequest.builder()
                .itemName("海飞丝洗发水").build()
                .toQueryParams();
        assertEquals("海飞丝洗发水", m.get("item_name"));
        assertNull(m.get("product_cover_image"));
        assertEquals(1, m.size());
    }

    @Test
    void nameWithCoverImage() {
        Map<String, String> m = CategoryRecommendRequest.builder()
                .itemName("shampoo")
                .productCoverImage("123456789")
                .build()
                .toQueryParams();
        assertEquals("shampoo", m.get("item_name"));
        assertEquals("123456789", m.get("product_cover_image"));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> CategoryRecommendRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> CategoryRecommendRequest.builder().itemName(" ").build());
    }
}