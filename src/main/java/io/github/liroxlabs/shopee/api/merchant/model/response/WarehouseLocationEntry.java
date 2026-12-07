package io.github.liroxlabs.shopee.api.merchant.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One element of the {@code v2.merchant.get_merchant_warehouse_location_list}
 * response, which is a bare array under {@code response}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WarehouseLocationEntry {

    /**
     * Location identifier for stocks. Different location_ids represent that
     * the addresses are in different item stocks.
     */
    private String locationId;

    /** The warehouse name filled in when creating the warehouse address. */
    private String warehouseName;
}