package io.github.liroxlabs.shopee.api.addondeal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.add_on_deal.get_add_on_deal} and
 * {@code update_add_on_deal}: the full add on deal info.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddOnDealInfoResult {

    private Long addOnDealId;

    /** Title of the add on deal. */
    private String addOnDealName;

    private Long startTime;

    private Long endTime;

    /** 0 = add on discount, 1 = gift with mini spend. */
    private Integer promotionType;

    /** The minimum purchase amount. */
    private Double purchaseMinSpend;

    /** Number of gifts that buyers can get. */
    private Integer perGiftNum;

    /** Max add-on products a customer can purchase per order. */
    private Integer promotionPurchaseLimit;

    /** Create source: Seller = 1, Shopee admin = 0. */
    private Integer source;

    /** The display order of sub items. */
    private List<Long> subItemPriority;
}