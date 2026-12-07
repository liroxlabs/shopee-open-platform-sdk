package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

class UnlistItemRequestTest {

    private UnlistItemEntry entry(long itemId, boolean unlist) {
        return UnlistItemEntry.builder().itemId(itemId).unlist(unlist).build();
    }

    @Test
    void buildsValidRequest() {
        UnlistItemRequest req = UnlistItemRequest.builder()
                .itemList(Arrays.asList(entry(2300069665L, true), entry(2400143710L, false)))
                .build();
        req.toPayload();
    }

    @Test
    void rejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> UnlistItemRequest.builder()
                .itemList(Collections.<UnlistItemEntry>emptyList()).build());
    }

    @Test
    void rejectsListOver50() {
        java.util.List<UnlistItemEntry> list = new java.util.ArrayList<UnlistItemEntry>();
        for (int i = 0; i < 51; i++) {
            list.add(entry(1000L + i, true));
        }
        assertThrows(IllegalArgumentException.class,
                () -> UnlistItemRequest.builder().itemList(list).build());
    }

    @Test
    void rejectsMissingFields() {
        // validation runs when the request is built
        assertThrows(IllegalArgumentException.class, () -> UnlistItemRequest.builder()
                .itemList(Collections.singletonList(
                        UnlistItemEntry.builder().itemId(1L).build()))
                .build());
        assertThrows(IllegalArgumentException.class, () -> UnlistItemRequest.builder()
                .itemList(Collections.singletonList(
                        UnlistItemEntry.builder().unlist(true).build()))
                .build());
    }
}