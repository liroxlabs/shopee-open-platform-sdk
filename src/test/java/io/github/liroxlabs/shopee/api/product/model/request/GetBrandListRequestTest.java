package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetBrandListRequestTest {

    private GetBrandListRequest base() {
        return GetBrandListRequest.builder()
                .offset(0)
                .pageSize(10)
                .categoryId(12345L)
                .status(1)
                .language("zh-hans")
                .build();
    }

    @Test
    void allFieldsInQuery() {
        Map<String, String> m = base().toQueryParams();
        assertEquals("0", m.get("offset"));
        assertEquals("10", m.get("page_size"));
        assertEquals("12345", m.get("category_id"));
        assertEquals("1", m.get("status"));
        assertEquals("zh-hans", m.get("language"));
        assertEquals(5, m.size());
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .pageSize(0).categoryId(1L).status(1).language("en").build());
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .pageSize(101).categoryId(1L).status(1).language("en").build());
    }

    @Test
    void rejectsInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .status(3).categoryId(1L).language("en").build());
    }

    @Test
    void rejectsNegativeOffset() {
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .offset(-1).pageSize(10).categoryId(1L).status(1).language("en").build());
    }

    @Test
    void rejectsMissingRequired() {
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .pageSize(10).status(1).language("en").build());
        assertThrows(IllegalArgumentException.class, () -> GetBrandListRequest.builder()
                .pageSize(10).categoryId(1L).status(1).build());
    }
}