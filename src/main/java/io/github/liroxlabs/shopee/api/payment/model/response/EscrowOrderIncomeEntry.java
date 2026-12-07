package io.github.liroxlabs.shopee.api.payment.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code order_income} breakdown of an escrow order.
 *
 * <p>Shared by {@code v2.payment.get_escrow_detail} and
 * {@code v2.payment.get_escrow_detail_batch} (superset of both doc trees).
 *
 * <p>Doc notes:
 * <ul>
 *   <li>{@code seller_voucher_code} is typed float in the batch doc tree,
 *       but it is a list of voucher codes; the string[] of the detail doc
 *       is used.</li>
 *   <li>{@code buyer_payment_method} / {@code instalment_plan} are typed
 *       float in the batch doc tree (sample values 0.1); the string type
 *       of the detail doc is used.</li>
 *   <li>{@code tenure_info_list}, {@code net_commission_fee_info_list} and
 *       {@code net_service_fee_info_list} are typed object in the doc
 *       trees, but the name implies a list; the fields are lists so both
 *       wire shapes (single object or array) parse (the mapper accepts a
 *       single value as an array).</li>
 * </ul>
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EscrowOrderIncomeEntry {

    /**
     * The total amount the seller is expected to receive for the order
     * (changes before the order completes).
     */
    private Double escrowAmount;

    /** The snapshot total amount paid by the buyer at checkout. */
    private Double buyerTotalAmount;

    /** The order original price before ANY promotion/discount. */
    private Double orderOriginalPrice;

    /** The original price (subtotal) in listing currency. */
    private Double originalPrice;

    /** The total discounted price for the order. */
    private Double orderDiscountedPrice;

    /** The sum of each item's unit selling price. */
    private Double orderSellingPrice;

    /** The total discount provided by the seller for the order. */
    private Double orderSellerDiscount;

    /** The SG Beverage Container Return Scheme deposit. */
    private Double bcrsDeposit;

    /** Final sum of each item seller discount. */
    private Double sellerDiscount;

    /** Final sum of each item Shopee discount. */
    private Double shopeeDiscount;

    /** Final voucher value provided by the seller. */
    private Double voucherFromSeller;

    /** Final voucher value provided by Shopee. */
    private Double voucherFromShopee;

    /** Final voucher value provided by an external party. */
    private Double voucherFromExternalParty;

    /** Total Shopee Coins offset at checkout. */
    private Double coins;

    /** The shipping fee paid by the buyer. */
    private Double buyerPaidShippingFee;

    /** The transaction fee paid by the buyer. */
    private Double buyerTransactionFee;

    /** Cross-border tax incurred by the buyer. */
    private Double crossBorderTax;

    /** The amount offset via payment promotion. */
    private Double paymentPromotion;

    /** The commission fee charged by the Shopee platform. */
    private Double commissionFee;

    /** The amount charged by Shopee for additional services. */
    private Double serviceFee;

    /** The transaction fee paid by the seller. */
    private Double sellerTransactionFee;

    /** Compensation to the seller in case of a lost parcel. */
    private Double sellerLostCompensation;

    /** Value of coins provided by the seller. */
    private Double sellerCoinCashBack;

    /** Cross-border tax imposed by the Indonesian government. */
    private Double escrowTax;

    /** The estimated shipping fee (courier standard). */
    private Double estimatedShippingFee;

    /** Final adjusted shipping fee the seller has to bear. */
    private Double finalShippingFee;

    /** The final shipping cost of the order. */
    private Double actualShippingFee;

    /** Service Tax on the seller-paid shipping fee (MY SST). */
    private Double shippingFeeSst;

    /**
     * [CB shop] Weight used to calculate actual_shipping_fee.
     */
    private Integer orderChargeableWeight;

    /** The platform shipping subsidy to the seller. */
    private Double shopeeShippingRebate;

    /**
     * [get_escrow_detail] The shipping fee discount from 3PL (ID).
     */
    private Double shippingFeeDiscountFrom3pl;

    /**
     * [get_escrow_detail_batch] The shipping fee discount from PL (ID).
     */
    private Double shippingFeeDiscountFromPl;

    /** The shipping discount defined by the seller. */
    private Double sellerShippingDiscount;

    /** The list of voucher codes provided by the seller. */
    private List<String> sellerVoucherCode;

    /** The adjustable refund amount from Shopee DRC. */
    private Double drcAdjustableRefund;

    /** Final amount paid by the buyer for the items. */
    private Double costOfGoodsSold;

    /** Amount paid by the buyer for the items (original). */
    private Double originalCostOfGoodsSold;

    /** Sum of each item Shopee discount (initial rebate value). */
    private Double originalShopeeDiscount;

    /**
     * [get_escrow_detail] Amount returned to the seller on partial
     * return.
     */
    private Double sellerReturnRefund;

    /**
     * [get_escrow_detail_batch] Amount returned on partial return.
     */
    private Double refundAmountToBuyer;

    /** The detailed breakdown of all order items. */
    private List<EscrowItemEntry> items;

    /** The escrow amount in the primary currency. */
    private Double escrowAmountPri;

    /** The amount paid by the buyer in the primary currency. */
    private Double buyerTotalAmountPri;

    /** The original price in the primary currency. */
    private Double originalPricePri;

    /** The partial-return refund in the primary currency. */
    private Double sellerReturnRefundPri;

    /** The commission fee in the primary currency. */
    private Double commissionFeePri;

    /** The service fee in the primary currency. */
    private Double serviceFeePri;

    /** The adjustable DRC refund in the primary currency (after proration). */
    private Double drcAdjustableRefundPri;

    /** The currency where the real seller's shop operates. */
    private String priCurrency;

    /** The currency where the (affiliate) shop is opened. */
    private String affCurrency;

    /** Exchange rate from primary to affiliate shop currency. */
    private Double exchangeRate;

    /** The reverse shipping fee for the returned order (non-negative). */
    private Double reverseShippingFee;

    /** Service Tax on the reverse shipping fee (MY SST). */
    private Double reverseShippingFeeSst;

    /** The total product protection amount purchased at order time. */
    private Double finalProductProtection;

    /** The offset via credit card promotion. */
    private Double creditCardPromotion;

    /** The total credit card transaction fee. */
    private Double creditCardTransactionFee;

    /** EU VAT on the product price. */
    private Double finalProductVatTax;

    /** EU VAT on the shipping fee. */
    private Double finalShippingVatTax;

    /** The campaign fee charged by the platform (ID local shops). */
    private Double campaignFee;

    /** The SIP subsidy amount (listing currency). */
    private Double sipSubsidy;

    /** The SIP subsidy amount (primary currency). */
    private Double sipSubsidyPri;

    /**
     * The reverse-shipping-fee insurance claim amount (if the seller
     * opted into the program).
     */
    private Double rsfSellerProtectionFeeClaimAmount;

    /**
     * [get_escrow_detail_batch] Amount charged to the seller for
     * additional services (PH local orders).
     */
    private Double rsfSellerProtectionFeePremiumAmount;

    /**
     * Service fee charged to the seller in MY/ID/PH/BR local due to the
     * additional program purchased.
     */
    private Double shippingSellerProtectionFeeAmount;

    /** Singapore GST on the product price (imported goods). */
    private Double finalEscrowProductGst;

    /** Singapore GST on the shipping fee (imported goods). */
    private Double finalEscrowShippingGst;

    /**
     * [ID & local orders] Insurance premium charged at parcel pickup.
     */
    private Double deliverySellerProtectionFeePremiumAmount;

    /**
     * [get_escrow_detail] Order-level adjustment transactions (absent
     * when the order has no adjustment).
     */
    private List<OrderAdjustmentEntry> orderAdjustment;

    /** [get_escrow_detail] Total adjustment made to the order. */
    private Double totalAdjustmentAmount;

    /**
     * [get_escrow_detail] Final income after the order-level adjustment.
     */
    private Double escrowAmountAfterAdjustment;

    /** The affiliate commission fee for the order. */
    private Double orderAmsCommissionFee;

    /** The payment method the buyer used at checkout. */
    private String buyerPaymentMethod;

    /** The installment plan chosen by the buyer (if supported). */
    private String instalmentPlan;

    /** Sales Tax on Low Value Goods (MY SST). */
    private Double salesTaxOnLvg;

    /** The fee charged to the seller for a failed delivery order. */
    private Double finalReturnToSellerShippingFee;

    /** Withholding tax (PH and ID local shops). */
    private Double withholdingTax;

    /** Overseas return service fee (ORS program sellers). */
    private Double overseasReturnServiceFee;

    /** The prorated coin offset for adjustable RR items. */
    private Double proratedCoinsValueOffsetReturnItems;

    /** The prorated Shopee voucher offset for adjustable RR items. */
    private Double proratedShopeeVoucherOffsetReturnItems;

    /** The prorated seller voucher offset for adjustable RR items. */
    private Double proratedSellerVoucherOffsetReturnItems;

    /** The prorated bank payment channel promo offset for RR items. */
    private Double proratedPaymentChannelPromoBankOffsetReturnItems;

    /** The prorated Shopee payment channel promo offset for RR items. */
    private Double proratedPaymentChannelPromoShopeeOffsetReturnItems;

    /**
     * The forward-shipping-fee program claim amount (if the seller opted
     * in).
     */
    private Double fsfSellerProtectionFeeClaimAmount;

    /** VAT charged for imported goods entering TH/VN. */
    private Double vatOnImportedGoods;

    /** The tenure info of the payment channel used at checkout. */
    private List<TenureInfoEntry> tenureInfoList;

    /** VN withholding VAT tax (business households/individual sellers). */
    private Double withholdingVatTax;

    /** VN withholding personal income tax. */
    private Double withholdingPitTax;

    /** VN withholding corporate income tax. */
    private Double withholdingCitTax;

    /** The VN tax registration number (TRN) of the seller. */
    private String taxRegistrationCode;

    /** The order processing fee charged per created order. */
    private Double sellerOrderProcessingFee;

    /** The fee charged to the buyer for packaging materials. */
    private Double buyerPaidPackagingFee;

    /**
     * [get_escrow_detail] The trade-in bonus provided by the seller/
     * retailers.
     */
    private Double tradeInBonusBySeller;

    /** [get_escrow_detail_batch] The trade-in bonus provided by the seller. */
    private Double tradeInBonusSeller;

    /** The Fulfilled by Shopee (FBS) fee. */
    private Double fbsFee;

    /** The net commission fee after the proportional rebate deduction. */
    private Double netCommissionFee;

    /** The net service fee after the proportional rebate deduction. */
    private Double netServiceFee;

    /** The breakdown of the net commission fees (BR local sellers). */
    private List<NetCommissionFeeInfoEntry> netCommissionFeeInfoList;

    /** The breakdown of the net service fees (BR local sellers). */
    private List<NetServiceFeeInfoEntry> netServiceFeeInfoList;

    /** The Shopee rebate borne by the seller (BR local sellers). */
    private SellerProductRebateEntry sellerProductRebate;

    /** [BR] Final sum of pix discount. */
    private Double pixDiscount;

    /** [BR] The prorated pix discount offset for adjustable RR items. */
    private Double proratedPixDiscountOffsetReturnItems;

    /**
     * The ads escrow top-up fee and technical support fee charged by
     * Shopee.
     */
    private Double adsEscrowTopUpFeeOrTechnicalSupportFee;

    /** [TH] Import duty for imported goods entering Thailand. */
    private Double thImportDuty;

    /** [BR local shop] Shopee voucher portion not consumed after fee offset. */
    private Double remainingVoucher;

    /** Pay-per-Sale ads fee (completed order sales / target ROI). */
    private Double payPerSale;

    /** One order-level adjustment transaction. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OrderAdjustmentEntry {

        /** The adjustment transaction amount. */
        private Double amount;

        /** The adjustment transaction completion date (timestamp). */
        private Long date;

        /** The adjustment transaction currency. */
        private String currency;

        /** The reason for the adjustment. */
        private String adjustmentReason;
    }

    /** The tenure info of one payment channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TenureInfoEntry {

        /** The name of the payment channel used at checkout. */
        private String paymentChannelName;

        /** The tenure info (e.g. credit card tenures). */
        private String instalmentPlan;
    }

    /** One net commission fee rule breakdown. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NetCommissionFeeInfoEntry {

        /** The id of the commission rule. */
        private Double ruleId;

        /** The net commission fee of the rule. */
        private Double feeAmount;

        /** The display name of the commission rule. */
        private String ruleDisplayName;
    }

    /** One net service fee rule breakdown. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NetServiceFeeInfoEntry {

        /** The id of the service fee rule. */
        private Double ruleId;

        /** The net service fee of the rule. */
        private Double feeAmount;

        /** The display name of the service fee rule. */
        private String ruleDisplayName;

        /** The category of the service fee. */
        private String category;
    }

    /** The Shopee rebate borne by the seller (BR local sellers). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SellerProductRebateEntry {

        /** The portion of the Shopee rebate borne by the seller. */
        private Double amount;

        /** The offset to the gross commission fee. */
        private Double commissionFeeOffset;

        /** The offset to the gross service fee. */
        private Double serviceFeeOffset;
    }
}