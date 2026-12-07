package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetItemBaseInfoRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetItemBaseInfoRequest.builder()
                .itemIdList(34001L, 34002L)
                .needTaxInfo(true)
                .needComplaintPolicy(false)
                .build()
                .toQueryParams();
        assertEquals("[34001,34002]", m.get("item_id_list"));
        assertEquals("true", m.get("need_tax_info"));
        assertEquals("false", m.get("need_complaint_policy"));
        assertEquals(3, m.size());
    }

    @Test
    void emptyListOmitsItemIds() {
        Map<String, String> m = GetItemBaseInfoRequest.builder()
                .needTaxInfo(false).needComplaintPolicy(false).build()
                .toQueryParams();
        assertNull(m.get("item_id_list"));
    }

    @Test
    void rejectsOver50() {
        java.util.List<Long> ids = new java.util.ArrayList<Long>();
        for (long i = 0; i < 51; i++) {
            ids.add(i + 1);
        }
        assertThrows(IllegalArgumentException.class, () -> GetItemBaseInfoRequest.builder()
                .itemIdList(ids).needTaxInfo(false).needComplaintPolicy(false).build());
    }
}