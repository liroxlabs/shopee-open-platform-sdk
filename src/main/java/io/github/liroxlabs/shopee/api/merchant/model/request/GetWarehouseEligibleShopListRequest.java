package io.github.liroxlabs.shopee.api.merchant.model.request;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.merchant.get_warehouse_eligible_shop_list}
 * ({@code POST /api/v2/merchant/get_warehouse_eligible_shop_list}).
 */
@Builder(builderClassName = "Builder")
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

    private GetWarehouseEligibleShopListRequest(
            Integer warehouseType,
            Long warehouseId,
            DoubleSidedCursor cursor) {
        this.warehouseType = warehouseType;
        this.warehouseId = warehouseId;
        this.cursor = cursor;
        validate();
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
}