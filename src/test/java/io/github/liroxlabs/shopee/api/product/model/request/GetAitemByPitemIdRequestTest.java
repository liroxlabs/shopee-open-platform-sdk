package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetAitemByPitemIdRequestTest {

    @Test
    void fieldInQuery() {
        Map<String, String> m = GetAitemByPitemIdRequest.builder()
                .pitemId(843997615L).build()
                .toQueryParams();
        assertEquals("843997615", m.get("pitem_id"));
        assertEquals(1, m.size());
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> GetAitemByPitemIdRequest.builder().pitemId(0L).build());
    }
}