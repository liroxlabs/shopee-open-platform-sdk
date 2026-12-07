package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One warehouse of {@code v2.shop.get_warehouse_detail}.
 *
 * <p>The endpoint's {@code response} field is a JSON array of these
 * entries (the facade returns {@code List<WarehouseDetailEntry>}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WarehouseDetailEntry {

    /** Warehouse address identifier. */
    private Long warehouseId;

    /** Warehouse name. */
    private String warehouseName;

    /** Type of warehouse: 1 = Pickup, 2 = Return. */
    private Integer warehouseType;

    /** Location identifier for stocks. */
    private String locationId;

    /** Identity of the address. */
    private Long addressId;

    /** Region of the warehouse address. */
    private String region;

    /** State of the warehouse address. */
    private String state;

    /** City of the warehouse address. */
    private String city;

    /** Detail address. */
    private String address;

    /** Zipcode. */
    private String zipcode;

    /** District. */
    private String district;

    /** Town. */
    private String town;

    /** State code. */
    private String stateCode;

    /**
     * Holiday mode state of the address: 0 = not in holiday mode,
     * 1 = active, 2 = scheduled.
     */
    private Integer holidayModeState;
}