package io.github.liroxlabs.shopee.api.merchant.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.merchant.get_merchant_warehouse_list}
 * ({@code POST /api/v2/merchant/get_merchant_warehouse_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantWarehouseListResult {

    /** Total count of all warehouses. */
    private Integer totalCount;

    /** The warehouses of the merchant. */
    private List<WarehouseEntry> warehouseList;

    /** The cursor of the next page. */
    private DoubleSidedCursor cursor;

    /** One warehouse of the merchant. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WarehouseEntry {

        /** Warehouse address identifier. */
        private Long warehouseId;

        private String warehouseName;

        /** 1 = pickup warehouse, 2 = return warehouse. */
        private Integer warehouseType;

        private String warehouseRegion;

        /** Stock location identifier of the warehouse. */
        private String locationId;

        /** The detailed warehouse address. */
        private WarehouseAddressEntry address;

        /** Enterprise info (Brazil only). */
        private EnterpriseInfoEntry enterpriseInfo;
    }

    /** The detailed warehouse address. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WarehouseAddressEntry {

        private String addressName;

        private String region;

        /** Detail address of the warehouse. */
        private String address;

        private String city;

        private String district;

        private String state;

        private String town;

        private String zipCode;
    }

    /** Enterprise info of the warehouse (Brazil). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class EnterpriseInfoEntry {

        private String companyName;

        /** Brazilian corporate tax id. */
        private String cnpj;

        private String stateRegistrationNumber;

        private Boolean isFreightPayer;
    }
}