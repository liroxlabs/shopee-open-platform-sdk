package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

class SearchItemRequestTest {

    @Test
    void nameSearchQuery() {
        Map<String, List<String>> m = SearchItemRequest.builder()
                .itemName("apple")
                .pageSize(10)
                .build()
                .toQueryParamsMulti();
        assertEquals(Arrays.asList("apple"), m.get("item_name"));
        assertEquals(Arrays.asList("10"), m.get("page_size"));
        assertNull(m.get("offset"));
        assertNull(m.get("attribute_status"));
        assertNull(m.get("item_sku"));
        assertNull(m.get("item_status"));
        assertNull(m.get("deboost_only"));
    }

    @Test
    void allOptionalFieldsWhenSet() {
        Map<String, List<String>> m = SearchItemRequest.builder()
                .offset("xsszxjcdeahx")
                .pageSize(20)
                .itemName("shampoo")
                .attributeStatus(2)
                .itemSku("SKU-1")
                .itemStatus(Arrays.asList(ItemStatus.NORMAL, ItemStatus.UNLIST))
                .deboostOnly(true)
                .build()
                .toQueryParamsMulti();
        assertEquals(Arrays.asList("xsszxjcdeahx"), m.get("offset"));
        assertEquals(Arrays.asList("20"), m.get("page_size"));
        assertEquals(Arrays.asList("shampoo"), m.get("item_name"));
        assertEquals(Arrays.asList("2"), m.get("attribute_status"));
        assertEquals(Arrays.asList("SKU-1"), m.get("item_sku"));
        assertEquals(Arrays.asList("NORMAL", "UNLIST"), m.get("item_status"));
        assertEquals(Arrays.asList("true"), m.get("deboost_only"));
    }

    @Test
    void rejectsMissingNameAndSku() {
        assertThrows(IllegalArgumentException.class, () -> SearchItemRequest.builder()
                .pageSize(10).build());
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> SearchItemRequest.builder()
                .itemName("a").pageSize(0).build());
        assertThrows(IllegalArgumentException.class, () -> SearchItemRequest.builder()
                .itemName("a").pageSize(101).build());
    }

    @Test
    void rejectsInvalidAttributeStatus() {
        assertThrows(IllegalArgumentException.class, () -> SearchItemRequest.builder()
                .itemName("a").pageSize(10).attributeStatus(3).build());
    }
}