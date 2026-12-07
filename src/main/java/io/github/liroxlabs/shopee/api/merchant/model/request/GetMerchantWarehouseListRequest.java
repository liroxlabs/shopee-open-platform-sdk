package io.github.liroxlabs.shopee.api.merchant.model.request;

import java.util.HashMap;
import java.util.Map;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.merchant.get_merchant_warehouse_list}
 * ({@code POST /api/v2/merchant/get_merchant_warehouse_list}).
 */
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

    private GetMerchantWarehouseListRequest(Builder b) {
        this.warehouseType = b.warehouseType;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer warehouseType;
        private DoubleSidedCursor cursor;

        public Builder warehouseType(Integer warehouseType) {
            this.warehouseType = warehouseType;
            return this;
        }

        public Builder cursor(DoubleSidedCursor cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetMerchantWarehouseListRequest build() {
            GetMerchantWarehouseListRequest request = new GetMerchantWarehouseListRequest(this);
            request.validate();
            return request;
        }
    }
}