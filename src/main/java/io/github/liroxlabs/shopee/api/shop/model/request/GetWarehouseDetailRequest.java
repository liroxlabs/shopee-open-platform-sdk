package io.github.liroxlabs.shopee.api.shop.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.get_warehouse_detail}
 * ({@code GET /api/v2/shop/get_warehouse_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWarehouseDetailRequest {

    /**
     * Type of warehouse: 1 = Pickup Warehouse (default), 2 = Return
     * Warehouse.
     */
    private Integer warehouseType = 1;

    private GetWarehouseDetailRequest(Builder b) {
        this.warehouseType = b.warehouseType;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer warehouseType = 1;

        /** Optional: 1 = pickup (default), 2 = return. */
        public Builder warehouseType(Integer warehouseType) {
            this.warehouseType = warehouseType;
            return this;
        }

        public GetWarehouseDetailRequest build() {
            GetWarehouseDetailRequest request = new GetWarehouseDetailRequest(this);
            request.validate();
            return request;
        }
    }
}