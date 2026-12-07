package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One returned item shared by {@code v2.returns.get_return_list} and
 * {@code v2.returns.get_return_detail}. {@code refundAmount} is only
 * populated by the detail endpoint (Partial Qty RR whitelisted shops).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReturnItemEntry {

    /** Shopee's unique identifier for a variation of an item. */
    private Long modelId;

    /** Name of item in local language. */
    private String name;

    /** Image URLs of item. */
    private List<String> images;

    /** Amount of this item. */
    private Long amount;

    /** The price of item. */
    private Double itemPrice;

    /** Whether this item belongs to an add-on deal. */
    private Boolean isAddOnDeal;

    /** True for main item, false for sub item. */
    private Boolean isMainItem;

    /** The unique identity of an add-on deal. */
    private Long addOnDealId;

    /** The id of the item. */
    private Long itemId;

    /** The sku of the item. */
    private String itemSku;

    /** The variation sku of the item. */
    private String variationSku;

    /**
     * Item's refund amount (detail endpoint only, Partial Qty RR
     * whitelisted shops).
     */
    private Double refundAmount;
}