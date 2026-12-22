package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetVehicleListByCompatibilityDetailRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetVehicleListByCompatibilityDetailRequest.builder()
                .compatibilityDetails("Brand")
                .brandId(1234L).modelId(2345L).yearId(3456L)
                .language("pt-br")
                .build()
                .toQueryParams();
        assertEquals("Brand", m.get("compatibility_details"));
        assertEquals("1234", m.get("brand_id"));
        assertEquals("2345", m.get("model_id"));
        assertEquals("3456", m.get("year_id"));
        assertEquals("pt-br", m.get("language"));
        assertEquals(5, m.size());
    }

    @Test
    void rejectsInvalidLevel() {
        assertThrows(IllegalArgumentException.class, () -> GetVehicleListByCompatibilityDetailRequest.builder()
                .compatibilityDetails("Colour")
                .brandId(1L).modelId(0L).yearId(0L)
                .language("en")
                .build());
    }
}