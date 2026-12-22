package io.github.liroxlabs.shopee.api.addondeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.add_on_deal.get_add_on_deal_sub_item}
 * ({@code GET /api/v2/add_on_deal/get_add_on_deal_sub_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddOnDealSubItemResult {

    private Long addOnDealId;

    /** The sub items of the add on deal. */
    private List<GetSubItemEntry> subItemList;

    /** One sub item of the add on deal. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class GetSubItemEntry {

        private Long itemId;

        private Long modelId;

        /** 1 = enable, 2 = disable. */
        private Integer status;

        /** The purchase limit of the sub item. */
        private Integer subItemLimit;

        /** The promotion price info of the sub item. */
        private SubItemPrice price;
    }

    /** Promotion prices of a sub item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SubItemPrice {

        /** Add-on discount price before tax. */
        private Double promoInputPrice;

        /** Add-on discount price after tax. */
        private Double promoPrice;
    }
}