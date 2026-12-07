package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code buyer_payment_info} snapshot of an escrow order.
 *
 * <p>Shared by {@code v2.payment.get_escrow_detail} and
 * {@code v2.payment.get_escrow_detail_batch} (superset of both doc trees).
 *
 * <p>Doc note: {@code buyer_service_fee} is typed float in the detail doc
 * tree and string in the batch one; the string type is used (numbers are
 * coerced to strings by the mapper).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EscrowBuyerPaymentInfoEntry {

    /** The payment method used by the buyer. */
    private String buyerPaymentMethod;

    /**
     * Additional service fee charged to the buyer at checkout (ID).
     */
    private String buyerServiceFee;

    /** The tax amount paid by the buyer (custom tax on CB orders). */
    private Double buyerTaxAmount;

    /** The total amount paid by the buyer at checkout. */
    private Double buyerTotalAmount;

    /** The ShopeeVIP subscription fee paid by the buyer. */
    private Double shopeeVipSubtotal;

    /**
     * [get_escrow_detail_batch] The SG Beverage Container Return Scheme
     * deposit paid by the buyer.
     */
    private Double bcrsDiscount;

    /** The credit card promotion (initial value). */
    private Double creditCardPromotion;

    /** The ICMS tax paid by the buyer (BR). */
    private Double icmsTaxAmount;

    /** The import tax paid by the buyer. */
    private Double importTaxAmount;

    /** The initial transaction fee paid by the buyer. */
    private Double initialBuyerTxnFee;

    /** The insurance premium paid by the buyer (PH/MY/ID/VN/SG/TH). */
    private Double insurancePremium;

    /** The IOF tax paid by the buyer. */
    private Double iofTaxAmount;

    /** Whether the order was paid by credit card. */
    private Boolean isPaidByCreditCard;

    /** The total item price paid by the buyer at checkout. */
    private Double merchantSubtotal;

    /** The voucher provided by the seller to offset the payment. */
    private Double sellerVoucher;

    /** The shipping fee paid by the buyer. */
    private Double shippingFee;

    /** The shipping fee SST paid by the buyer (MY). */
    private Double shippingFeeSstAmount;

    /** The Shopee voucher used to offset the payment. */
    private Double shopeeVoucher;

    /** The coins redeemed by the buyer at checkout. */
    private Double shopeeCoinsRedeemed;

    /** The fee charged to the buyer for packaging materials. */
    private Double buyerPaidPackagingFee;

    /** The total of all trade-in bonuses applied to the transaction. */
    private Double tradeInBonus;

    /**
     * The fee for special handling of overweight/oversized items.
     */
    private Double bulkyHandlingFee;

    /** The PIX discount (BR only). */
    private Double discountPix;

    /** The SG Beverage Container Return Scheme deposit (detail). */
    private Double bcrsDeposit;

    /** The Ads-team voucher used to offset the payment. */
    private Double adsVoucherDiscount;

    /** The instant subscription fee (BR local shops). */
    private Double buyerInstantFee;
}