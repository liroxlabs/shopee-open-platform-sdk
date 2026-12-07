package io.github.liroxlabs.shopee.api.payment.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One item of the escrow order income breakdown.
 *
 * <p>Shared by {@code v2.payment.get_escrow_detail} and
 * {@code v2.payment.get_escrow_detail_batch}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EscrowItemEntry {

    /** ID of the item. */
    private Long itemId;

    /** Name of the item. */
    private String itemName;

    /** The item SKU (stock keeping unit). */
    private String itemSku;

    /** ID of the model that belongs to the same item. */
    private Long modelId;

    /** Name of the model. */
    private String modelName;

    /** The model SKU (stock keeping unit). */
    private String modelSku;

    /**
     * The identity of the order item (unique per bundle-deal order item).
     */
    private Long lineItemId;

    /** The original price of the item (subtotal in listing currency). */
    private Double originalPrice;

    /**
     * The agreed settlement price of the item in the primary currency
     * (CB only).
     */
    private Double originalPricePri;

    /**
     * The selling price; equals original_price for non-bundle items.
     */
    private Double sellingPrice;

    /** The after-discount price of the item (listing currency). */
    private Double discountedPrice;

    /**
     * The SG Beverage Container Return Scheme deposit (per container).
     */
    private Double bcrsDeposit;

    /** The discount provided by the seller for this item. */
    private Double sellerDiscount;

    /** The Shopee discount of this item. */
    private Double shopeeDiscount;

    /** The offset when the buyer consumed Shopee Coins on this item. */
    private Double discountFromCoin;

    /** The offset when the buyer used a Shopee voucher on this item. */
    private Double discountFromVoucherShopee;

    /** The offset when the buyer used a seller voucher on this item. */
    private Double discountFromVoucherSeller;

    /**
     * The activity type: "" (regular), "bundle_deal", "add_on_deal", ...
     */
    private String activityType;

    /**
     * If bundle_deal: the id of the bundle deal; if add_on_deal: the id of
     * the add-on deal.
     */
    private Long activityId;

    /** Whether the item is the main item of an add-on deal. */
    private Boolean isMainItem;

    /** The number of identical items purchased at once. */
    private Integer quantityPurchased;

    /** Whether this is a B2C owned item. */
    private Boolean isB2cShopItem;

    /** The affiliate commission fee of the item (Affiliate Program). */
    private Double amsCommissionFee;

    /** Whether the item is a kit (BR local sellers only). */
    private Boolean isKit;

    /** The kit components (BR local sellers only). */
    private KitItemEntry kitItems;

    /** The item-level promotions. */
    private List<PromotionEntry> promotionList;

    /** One kit component (BR local sellers only). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitItemEntry {

        /** The merchant item identifier of the product within the kit. */
        private Double originalProductId;

        /** The merchant product model of the item within the kit. */
        private Double originalModelId;

        /** The quantity of this specific component within the kit. */
        private Double totalQty;

        /** The price of the item listed standalone. */
        private Double originalPrice;

        /** The proportionally distributed price within the kit. */
        private Double proportionalPrice;
    }

    /** One item-level promotion. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PromotionEntry {

        /** The type of the item- or package-level promotion. */
        private String promotionType;

        /** The unique identifier of the promotion. */
        private Long promotionId;
    }
}