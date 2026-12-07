package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One AMS order report record, shared by
 * {@code v2.ams.get_conversion_report} and
 * {@code v2.ams.get_validation_report}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderReportEntry {

    /** Unique identifier of the order. */
    private String orderSn;

    /** Current status of the order (Pending, Completed, Cancelled, ...). */
    private String orderStatus;

    /** Verification status of the order (Unverified, Verified). */
    private String verifiedStatus;

    /** Time when the order was placed. */
    private String placeOrderTime;

    /** Time when the order was marked as completed. */
    private String orderCompletedTime;

    /** Time when the conversion (affiliate action) was completed. */
    private String conversionCompletedTime;

    /** The affiliate id. */
    private Long affiliateId;

    /** Shopee display name of the affiliate. */
    private String affiliateName;

    /** Affiliate's Shopee login username. */
    private String affiliateUsername;

    /** MCN linked with the affiliate, if any. */
    private String linkedMcn;

    /** Commission of the whole order, paid by the seller. */
    private String orderBrandCommission;

    /** Traffic channel or platform where the promotion took place. */
    private String channel;

    /** Type of order: Direct Order or Indirect Order. */
    private String orderType;

    /** Buyer status: New or Existing. */
    private String buyerStatus;

    /** The items of the order. */
    private List<OrderItemEntry> items;

    /** Partner identifier of the campaign. */
    private String campaignPartner;

    /** One item of the order with its commission breakdown. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OrderItemEntry {

        /** The item id. */
        private Long itemId;

        /** The item name. */
        private String itemName;

        /** SKU / model identifier of the item. */
        private Long modelId;

        /** Level-1 global category id. */
        private Long l1CategoryId;

        /** Level-2 global category id. */
        private Long l2CategoryId;

        /** Level-3 global category id. */
        private Long l3CategoryId;

        /** Promotion campaign linked to the order. */
        private String promotionId;

        /** Item price in cents (smallest currency unit). */
        private Long price;

        /** Quantity purchased. */
        private Long qty;

        /**
         * Seller campaign type: Seller Open Campaign / Seller Target
         * Campaign / MCN Campaign.
         */
        private String sellerCampaignType;

        /** Campaign attribute id associated with the order. */
        private Long attrCampaignId;

        /** Total purchase value in cents (smallest currency unit). */
        private Long purchaseValue;

        /** Amount refunded for the item. */
        private String refundAmount;

        /** Commission of the item, paid by the seller. */
        private String itemBrandCommission;

        /** Commission rate allocated to the affiliate for the item. */
        private String itemBrandCommissionRateToAffiliate;

        /** Commission of the item allocated to the affiliate. */
        private String itemBrandCommissionToAffiliate;

        /** Commission rate allocated to the MCN for the item. */
        private String itemBrandCommissionRateToMcn;

        /** Commission of the item allocated to the MCN. */
        private String itemBrandCommissionToMcn;

        /** Seller service fee rate applied to the item. */
        private String sellerServiceFeeRate;

        /**
         * Seller service fee of the item;
         * item_brand_commission * seller_service_fee_rate.
         */
        private String sellerServiceFee;
    }
}