package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetItemPromotionRequestTest {

    @Test
    void commaSeparatedList() {
        Map<String, String> m = GetItemPromotionRequest.builder()
                .itemIdList(13233406680L, 17924576533L).build()
                .toQueryParams();
        assertEquals("13233406680,17924576533", m.get("item_id_list"));
        assertEquals(1, m.size());
    }

    @Test
    void rejectsOver50AndEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemPromotionRequest.builder().itemIdList().build());
        java.util.List<Long> ids = new java.util.ArrayList<Long>();
        for (long i = 0; i < 51; i++) {
            ids.add(i + 1);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetItemPromotionRequest.builder().itemIdList(ids).build());
    }
}