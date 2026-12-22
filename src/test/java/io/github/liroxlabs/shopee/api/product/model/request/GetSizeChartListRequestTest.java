package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetSizeChartListRequestTest {

    @Test
    void defaultsCursorToEmpty() {
        Map<String, String> m = GetSizeChartListRequest.builder()
                .categoryId(100087L).pageSize(10).build().toQueryParams();
        assertEquals("100087", m.get("category_id"));
        assertEquals("10", m.get("page_size"));
        assertEquals("", m.get("cursor"));
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> GetSizeChartListRequest.builder().categoryId(0L).pageSize(10).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetSizeChartListRequest.builder().categoryId(1L).pageSize(51).build());
    }
}