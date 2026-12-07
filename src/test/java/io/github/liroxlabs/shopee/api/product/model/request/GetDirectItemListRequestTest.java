package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Map;

import org.junit.jupiter.api.Test;

class GetDirectItemListRequestTest {

    @Test
    void singleIdAsJsonArray() {
        Map<String, String> m = GetDirectItemListRequest.builder()
                .mainItemId(801931707L).build()
                .toQueryParams();
        assertEquals("[801931707]", m.get("main_item_id"));
        assertEquals(1, m.size());
    }

    @Test
    void multipleIdsAsJsonArray() {
        Map<String, String> m = GetDirectItemListRequest.builder()
                .mainItemId(Arrays.asList(843997552L, 843997553L)).build()
                .toQueryParams();
        assertEquals("[843997552,843997553]", m.get("main_item_id"));
    }

    @Test
    void rejectsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> GetDirectItemListRequest.builder().build());
    }

    @Test
    void rejectsNonPositiveId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetDirectItemListRequest.builder().mainItemId(-1L).build());
    }
}