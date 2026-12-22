package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.order.get_warehouse_filter_config}
 * (the {@code response} object).
 *
 * <p>For multi-warehouse shops: all warehouses with packages that have not
 * been SHIPPED, including {@code product_location_id} and {@code address_id}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWarehouseFilterConfigResult {

    /** The warehouse filters of the shop. */
    private List<WarehouseFilter> warehouseFilters;

    /** One warehouse with unshipped packages. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WarehouseFilter {

        /** The warehouse name filled in when creating the warehouse address. */
        private String warehouseName;

        /** Warehouse type: 1 Local Warehouse, 2 CB Warehouse. */
        private Integer warehouseType;

        /** Location identifier for stocks (different ids = different item stocks). */
        private String productLocationId;

        /** The identity of the address. */
        private Long addressId;

        /** The detail address of the warehouse. */
        private String address;
    }
}