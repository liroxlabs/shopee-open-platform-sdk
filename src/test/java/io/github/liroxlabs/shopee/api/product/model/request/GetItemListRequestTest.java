package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

class GetItemListRequestTest {

    private GetItemListRequest base() {
        return GetItemListRequest.builder()
                .offset(0)
                .pageSize(10)
                .updateTimeFrom(1611311600L)
                .updateTimeTo(1611311631L)
                .itemStatus(ItemStatus.NORMAL)
                .build();
    }

    @Test
    void fieldsInMultiQuery() {
        Map<String, List<String>> m = base().toQueryParamsMulti();
        assertEquals(Arrays.asList("0"), m.get("offset"));
        assertEquals(Arrays.asList("10"), m.get("page_size"));
        assertEquals(Arrays.asList("1611311600"), m.get("update_time_from"));
        assertEquals(Arrays.asList("1611311631"), m.get("update_time_to"));
        assertEquals(Arrays.asList("NORMAL"), m.get("item_status"));
    }

    @Test
    void multipleStatusesKeepOrder() {
        Map<String, List<String>> m = GetItemListRequest.builder()
                .pageSize(10)
                .updateTimeFrom(1611311600L)
                .updateTimeTo(1611311631L)
                .itemStatus(Arrays.asList(ItemStatus.NORMAL, ItemStatus.BANNED))
                .build()
                .toQueryParamsMulti();
        assertEquals(Arrays.asList("NORMAL", "BANNED"), m.get("item_status"));
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> GetItemListRequest.builder()
                .pageSize(101).updateTimeFrom(1L).updateTimeTo(2L)
                .itemStatus(ItemStatus.NORMAL).build());
    }

    @Test
    void rejectsInvertedWindow() {
        assertThrows(IllegalArgumentException.class, () -> GetItemListRequest.builder()
                .pageSize(10).updateTimeFrom(200L).updateTimeTo(100L)
                .itemStatus(ItemStatus.NORMAL).build());
    }

    @Test
    void rejectsEmptyStatuses() {
        assertThrows(IllegalArgumentException.class, () -> GetItemListRequest.builder()
                .pageSize(10)
                .updateTimeFrom(1L)
                .updateTimeTo(2L)
                .itemStatus(Arrays.<ItemStatus>asList())
                .build());
    }
}