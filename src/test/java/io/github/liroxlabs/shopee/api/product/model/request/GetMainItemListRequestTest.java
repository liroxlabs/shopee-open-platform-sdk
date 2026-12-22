package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetMainItemListRequestTest {

    @Test
    void singleIdAsJsonArray() {
        Map<String, String> m = GetMainItemListRequest.builder()
                .directItemId(801931707L).build()
                .toQueryParams();
        assertEquals("[801931707]", m.get("direct_item_id"));
        assertEquals(1, m.size());
    }

    @Test
    void multipleIdsAsJsonArray() {
        Map<String, String> m = GetMainItemListRequest.builder()
                .directItemId(Arrays.asList(1L, 2L, 3L)).build()
                .toQueryParams();
        assertEquals("[1,2,3]", m.get("direct_item_id"));
    }

    @Test
    void rejectsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMainItemListRequest.builder().build());
        assertThrows(IllegalArgumentException.class, () -> GetMainItemListRequest.builder()
                .directItemId(Arrays.<Long>asList()).build());
    }

    @Test
    void rejectsNonPositiveId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMainItemListRequest.builder().directItemId(0L).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMainItemListRequest.builder().directItemId(-1L).build());
    }
}