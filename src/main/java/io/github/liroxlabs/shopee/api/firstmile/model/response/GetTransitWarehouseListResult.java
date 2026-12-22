package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_transit_warehouse_list}: the transit
 * warehouses of a region / shipment method.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTransitWarehouseListResult {

    /** The transit warehouses. */
    private List<WarehouseEntry> transitWarehouseList;

    /** One transit warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WarehouseEntry {

        /** The identity of the transit warehouse. */
        private String warehouseId;

        /** The name of the warehouse in English. */
        private String warehouseNameEn;

        /** The name of the warehouse in Chinese. */
        private String warehouseNameCn;

        /** The warehouse type (0 = normal, 1 = vendor). */
        private Integer warehouseType;

        public WarehouseEntry() {
        }
    }
}