package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetAllVehicleListRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetAllVehicleListRequest.builder()
                .pageSize(10).offset(0).language("pt-br").build()
                .toQueryParams();
        assertEquals("10", m.get("page_size"));
        assertEquals("0", m.get("offset"));
        assertEquals("pt-br", m.get("language"));
        assertEquals(3, m.size());
    }

    @Test
    void rejectsPageSizeOver100() {
        assertThrows(IllegalArgumentException.class,
                () -> GetAllVehicleListRequest.builder()
                        .pageSize(101).offset(0).language("en").build());
    }
}