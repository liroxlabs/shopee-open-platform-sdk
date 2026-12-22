package io.github.liroxlabs.shopee.api.addondeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.add_on_deal.get_add_on_deal_list}
 * ({@code GET /api/v2/add_on_deal/get_add_on_deal_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddOnDealListResult {

    /** The add on deals of the shop. */
    private List<AddOnDealListEntry> addOnDealList;

    /** Whether the list is more than one page. */
    private Boolean more;

    /** One add on deal of the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddOnDealListEntry {

        private Long addOnDealId;

        /** Title of the add on deal. */
        private String addOnDealName;

        private Long startTime;

        private Long endTime;

        /** 0 = add on discount, 1 = gift with mini spend. */
        private Integer promotionType;

        /** The minimum purchase amount (doc sample may carry a string). */
        private Double purchaseMinSpend;

        /** Number of gifts that buyers can get. */
        private Integer perGiftNum;

        /** Max add-on products a customer can purchase per order. */
        private Integer promotionPurchaseLimit;

        /** Create source: Seller = 1, Shopee admin = 0. */
        private Integer source;

        /** The display sequence of sub items. */
        private List<Long> subItemPriority;
    }
}