package io.github.liroxlabs.shopee.api.merchant.model.request;

import java.util.HashMap;
import java.util.Map;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.merchant.get_warehouse_eligible_shop_list}
 * ({@code POST /api/v2/merchant/get_warehouse_eligible_shop_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWarehouseEligibleShopListRequest {

    /** 1 = pickup warehouse, 2 = return warehouse. */
    private Integer warehouseType;

    /** Warehouse address identifier. */
    private Long warehouseId;

    /** The double-sided pagination cursor. */
    private DoubleSidedCursor cursor;

    private GetWarehouseEligibleShopListRequest(Builder b) {
        this.warehouseType = b.warehouseType;
        this.warehouseId = b.warehouseId;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("warehouse_type", warehouseType);
        m.put("warehouse_id", warehouseId);
        m.put("cursor", cursor.toPayload());
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (warehouseId == null || warehouseId < 1L) {
            throw new IllegalArgumentException("warehouseId is required");
        }
        if (warehouseType == null
                || (warehouseType != GetMerchantWarehouseListRequest.TYPE_PICKUP
                        && warehouseType != GetMerchantWarehouseListRequest.TYPE_RETURN)) {
            throw new IllegalArgumentException(
                    "warehouseType is required (1 = pickup, 2 = return)");
        }
        if (cursor == null) {
            throw new IllegalArgumentException("cursor is required");
        }
        cursor.validate();
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer warehouseType;
        private Long warehouseId;
        private DoubleSidedCursor cursor;

        public Builder warehouseType(Integer warehouseType) {
            this.warehouseType = warehouseType;
            return this;
        }

        public Builder warehouseId(Long warehouseId) {
            this.warehouseId = warehouseId;
            return this;
        }

        public Builder cursor(DoubleSidedCursor cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetWarehouseEligibleShopListRequest build() {
            GetWarehouseEligibleShopListRequest request =
                    new GetWarehouseEligibleShopListRequest(this);
            request.validate();
            return request;
        }
    }
}