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
 * Request of {@code v2.merchant.get_merchant_warehouse_list}
 * ({@code POST /api/v2/merchant/get_merchant_warehouse_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantWarehouseListRequest {

    /** 1 = pickup warehouse. */
    public static final int TYPE_PICKUP = 1;

    /** 2 = return warehouse. */
    public static final int TYPE_RETURN = 2;

    /** 1 = pickup warehouse, 2 = return warehouse. */
    private Integer warehouseType;

    /** The double-sided pagination cursor. */
    private DoubleSidedCursor cursor;

    private GetMerchantWarehouseListRequest(Integer warehouseType, DoubleSidedCursor cursor) {
        this.warehouseType = warehouseType;
        this.cursor = cursor;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("warehouse_type", warehouseType);
        m.put("cursor", cursor.toPayload());
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (warehouseType == null
                || (warehouseType != TYPE_PICKUP && warehouseType != TYPE_RETURN)) {
            throw new IllegalArgumentException(
                    "warehouseType is required (1 = pickup, 2 = return)");
        }
        if (cursor == null) {
            throw new IllegalArgumentException("cursor is required");
        }
        cursor.validate();
    }
}