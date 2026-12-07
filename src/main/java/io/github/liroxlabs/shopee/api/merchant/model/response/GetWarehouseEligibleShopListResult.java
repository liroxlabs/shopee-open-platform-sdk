package io.github.liroxlabs.shopee.api.merchant.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.merchant.model.DoubleSidedCursor;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.merchant.get_warehouse_eligible_shop_list}
 * ({@code POST /api/v2/merchant/get_warehouse_eligible_shop_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWarehouseEligibleShopListResult {

    /** The eligible shops of the warehouse. */
    private List<EligibleShopEntry> shopList;

    /** The cursor of the next page. */
    private DoubleSidedCursor cursor;

    /** One shop eligible for the warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class EligibleShopEntry {

        private Long shopId;

        /** Name of the shop. */
        private String shopName;
    }
}