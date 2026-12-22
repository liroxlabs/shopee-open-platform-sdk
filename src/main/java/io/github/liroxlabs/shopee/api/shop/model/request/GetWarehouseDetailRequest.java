package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop.get_warehouse_detail}
 * ({@code GET /api/v2/shop/get_warehouse_detail}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWarehouseDetailRequest {

    /**
     * Type of warehouse: 1 = Pickup Warehouse (default), 2 = Return
     * Warehouse.
     */
    @Builder.Default
    private Integer warehouseType = 1;

    private GetWarehouseDetailRequest(Integer warehouseType) {
        this.warehouseType = warehouseType;
        validate();
    }

    /** Query parameters (null values omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (warehouseType != null) {
            m.put("warehouse_type", String.valueOf(warehouseType));
        }
        return m;
    }

    /**
     * Validates the request.
     *
     * @throws IllegalArgumentException when warehouse_type is not 1 or 2
     */
    public void validate() {
        if (warehouseType != null && warehouseType != 1 && warehouseType != 2) {
            throw new IllegalArgumentException(
                    "warehouseType must be 1 (pickup) or 2 (return), was: " + warehouseType);
        }
    }
}