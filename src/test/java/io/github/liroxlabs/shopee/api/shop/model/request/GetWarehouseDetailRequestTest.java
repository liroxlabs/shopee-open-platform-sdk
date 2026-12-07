package io.github.liroxlabs.shopee.api.shop.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetWarehouseDetailRequestTest {

    @Test
    void defaultsToPickupWarehouse() {
        GetWarehouseDetailRequest req = GetWarehouseDetailRequest.builder().build();
        assertEquals("1", req.toQueryParams().get("warehouse_type"));
    }

    @Test
    void acceptsReturnWarehouse() {
        GetWarehouseDetailRequest req = GetWarehouseDetailRequest.builder()
                .warehouseType(2).build();
        assertEquals("2", req.toQueryParams().get("warehouse_type"));
    }

    @Test
    void rejectsUnknownType() {
        assertThrows(IllegalArgumentException.class,
                () -> GetWarehouseDetailRequest.builder().warehouseType(3).build());
    }
}