package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

class GetMartItemMappingByIdRequestTest {

    @Test
    void buildsValidRequest() {
        GetMartItemMappingByIdRequest.builder()
                .martItemId(900001L)
                .outletShopIdList(Arrays.asList(100001L, 100002L))
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingFields() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMartItemMappingByIdRequest.builder().outletShopIdList(Arrays.asList(1L)).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMartItemMappingByIdRequest.builder().martItemId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMartItemMappingByIdRequest.builder().martItemId(1L)
                        .outletShopIdList(Collections.singletonList(null)).build());
    }
}