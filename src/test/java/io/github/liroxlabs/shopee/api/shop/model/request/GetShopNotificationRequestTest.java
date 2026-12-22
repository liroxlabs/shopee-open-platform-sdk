package io.github.liroxlabs.shopee.api.shop.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetShopNotificationRequestTest {

    @Test
    void buildsDefaultRequest() {
        GetShopNotificationRequest req = GetShopNotificationRequest.builder().build();
        assertEquals("0", req.toQueryParams().get("cursor"));
        assertEquals("10", req.toQueryParams().get("page_size"));
    }

    @Test
    void rejectsOutOfRangePageSize() {
        assertThrows(IllegalArgumentException.class,
                () -> GetShopNotificationRequest.builder().pageSize(51).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShopNotificationRequest.builder().pageSize(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetShopNotificationRequest.builder().cursor(-1L).build());
    }
}