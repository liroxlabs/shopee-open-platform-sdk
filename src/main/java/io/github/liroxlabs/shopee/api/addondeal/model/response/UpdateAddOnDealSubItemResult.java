package io.github.liroxlabs.shopee.api.addondeal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.add_on_deal.update_add_on_deal_sub_item}
 * ({@code POST /api/v2/add_on_deal/update_add_on_deal_sub_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAddOnDealSubItemResult {

    private Long addOnDealId;

    /** The sub items with per-item details / errors. */
    private List<UpdateSubItemEntry> subItemList;

    /** One sub item updated in the add on deal. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UpdateSubItemEntry {

        private Long itemId;

        private Long modelId;

        /** 1 = enable, 2 = disable. */
        private Integer status;

        /** The discounted price of the sub item. */
        private Double subItemInputPrice;

        /** The purchase limit of the sub item. */
        private Integer subItemLimit;

        /** Error details when the sub item could not be processed. */
        private String failMessage;

        /** Error type when the sub item could not be processed. */
        private String failError;
    }
}