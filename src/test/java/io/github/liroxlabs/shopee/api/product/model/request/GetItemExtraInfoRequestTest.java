package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

import org.junit.jupiter.api.Test;

class GetItemExtraInfoRequestTest {

    @Test
    void commaSeparatedList() {
        Map<String, String> m = GetItemExtraInfoRequest.builder()
                .itemIdList(Arrays.asList(34001L, 34002L)).build()
                .toQueryParams();
        assertEquals("34001,34002", m.get("item_id_list"));
        assertEquals(1, m.size());
    }

    @Test
    void emptyListOmitsParam() {
        Map<String, String> m = GetItemExtraInfoRequest.builder()
                .itemIdList(Collections.<Long>emptyList()).build()
                .toQueryParams();
        assertNull(m.get("item_id_list"));
    }

    @Test
    void rejectsOver50() {
        java.util.List<Long> ids = new java.util.ArrayList<Long>();
        for (long i = 0; i < 51; i++) {
            ids.add(i + 1);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetItemExtraInfoRequest.builder().itemIdList(ids).build());
    }
}