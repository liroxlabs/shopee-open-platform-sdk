package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

class BoostItemRequestTest {

    @Test
    void buildsValidRequest() {
        BoostItemRequest req = BoostItemRequest.builder()
                .itemIdList(Arrays.asList(2300069665L, 3400138725L))
                .build();
        req.toPayload();
    }

    @Test
    void rejectsOver5() {
        assertThrows(IllegalArgumentException.class, () -> BoostItemRequest.builder()
                .itemIdList(Arrays.asList(1L, 2L, 3L, 4L, 5L, 6L)).build());
    }

    @Test
    void rejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> BoostItemRequest.builder()
                .itemIdList(Collections.<Long>emptyList()).build());
    }

    @Test
    void rejectsNonPositiveId() {
        assertThrows(IllegalArgumentException.class, () -> BoostItemRequest.builder()
                .itemIdList(0L).build());
    }
}