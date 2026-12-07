package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetSizeChartDetailRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetSizeChartDetailRequest.builder()
                .sizeChartId(700024639L).build().toQueryParams();
        assertEquals("700024639", m.get("size_chart_id"));
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetSizeChartDetailRequest.builder().sizeChartId(0L).build());
    }
}