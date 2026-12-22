package io.github.liroxlabs.shopee.api.order.model.response;

import io.github.liroxlabs.shopee.api.order.enums.OrderStatus;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One order of {@code v2.order.get_order_detail}.
 *
 * <p>Fields marked "return by default" are always present; the rest are only
 * returned when requested via {@code response_optional_fields}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderDetail {

    /** Return by default. Shopee's unique identifier for the order. */
    private String orderSn;

    /** Return by default. Two-digit code of the region where the order was made. */
    private String region;

    /** Return by default. Three-digit code of the currency the order was paid in. */
    private String currency;

    /** Return by default. Whether the order was a COD (cash on delivery) order. */
    private Boolean cod;

    /** Total amount paid by the buyer (items + buyer shipping - Shopee promotions); after payment only. */
    private Double totalAmount;

    /**
     * Pending terms: SYSTEM_PENDING, KYC_PENDING (TW CB only),
     * ARRANGE_SHIPMENT_PENDING.
     */
    private List<String> pendingTerms;

    /** Description of each pending term. */
    private List<String> pendingDescription;

    /** Return by default. The current status of the order. */
    private OrderStatus orderStatus;

    /** The logistics service provider selected by the buyer. */
    private String shippingCarrier;

    /** The payment method selected by the buyer. */
    private String paymentMethod;

    /** Shopee's estimated shipping fee. */
    private Double estimatedShippingFee;

    /** Return by default. Message to the seller (buyer note). */
    private String messageToSeller;

    /** Return by default. Order creation time (unix seconds). */
    private Long createTime;

    /** Return by default. Last time a value of the order changed (unix seconds). */
    private Long updateTime;

    /** Return by default. Shipping preparation time set by the seller. */
    private Integer daysToShip;

    /** Return by default. The deadline to ship out the parcel (unix seconds). */
    private Long shipByDate;

    /** User id of the buyer (empty for non-integrated orders in TW). */
    private Long buyerUserId;

    /** Name of the buyer (masked as "****" for non-integrated orders in TW). */
    private String buyerUsername;

    /** Detailed breakdown of the recipient address (may be masked per market). */
    private RecipientAddress recipientAddress;

    /** The actual shipping fee of the order, if available from external logistics partners. */
    private Double actualShippingFee;

    /** Cross-border only: whether the order contains goods to declare at customs. */
    private Boolean goodsToDeclare;

    /** The note the seller made for own reference. */
    private String note;

    /** Update time for the note (unix seconds). */
    private Long noteUpdateTime;

    /** The detailed breakdown of the items of this order. */
    private List<Item> itemList;

    /** Time the order moved from UNPAID to PAID (unix seconds; null when unpaid). */
    private Long payTime;

    /** Indonesia only: name of the dropshipper. */
    private String dropshipper;

    /** Indonesia only: phone number of the dropshipper (could be empty). */
    private String dropshipperPhone;

    /** Whether the order is split to fulfil order (forder) level. */
    private Boolean splitUp;

    /** Cancel reason from the buyer (could be empty). */
    private String buyerCancelReason;

    /** buyer / seller / system / Ops. */
    private String cancelBy;

    /** Reason for buyer, seller and system cancellation. */
    private String cancelReason;

    /** Whether the actual_shipping_fee value is confirmed. */
    private Boolean actualShippingFeeConfirmed;

    /** Brazil only: buyer's CPF number for taxation and invoice purposes. */
    private String buyerCpfId;

    /** fulfilled_by_shopee / fulfilled_by_cb_seller / fulfilled_by_local_seller. */
    private String fulfillmentFlag;

    /** Time when pickup is done (unix seconds). */
    private Long pickupDoneTime;

    /** The list of packages under the order. */
    private List<OrderPackage> packageList;

    /** The invoice data of the order. */
    private InvoiceData invoiceData;

    /**
     * For non-masking orders: the logistics service provider selected by the
     * buyer; for masking orders: the logistics service type.
     */
    private String checkoutShippingCarrier;

    /** Reverse shipping fee charged by Shopee for the returned order (non-negative). */
    private Double reverseShippingFee;

    /** Display weight (grams) used to calculate ASF for this order. */
    private Integer orderChargeableWeightGram;

    /**
     * Prescription check status (ID/PH: 0 NONE, 1 PASSED, 2 FAILED;
     * TH: 0 NONE, 1 PASSED).
     */
    private Integer prescriptionCheckStatus;

    /** Name of the pharmacist for prescription orders. */
    private String pharmacistName;

    /** Prescription images of the order (ID/PH whitelist sellers). */
    private List<String> prescriptionImages;

    /** Time when the prescription was approved (unix seconds). */
    private Long prescriptionApprovalTime;

    /** Time when the prescription was rejected (unix seconds). */
    private Long prescriptionRejectionTime;

    /** Why the prescription was rejected (empty when not rejected). */
    private String prescriptionRejectReason;

    /** Whether this is a buyer self-collection-at-store order. */
    private Boolean isBuyerShopCollection;

    /** Image urls of the buyer self collection at the store. */
    private List<String> buyerProofOfCollection;

    /** BR only: earliest estimated delivery time (unix seconds). */
    private Long edtFrom;

    /** BR only: latest estimated delivery time (unix seconds). */
    private Long edtTo;

    /** Return by default. Booking id; only returned for advance-fulfilment matched orders. */
    private String bookingSn;

    /** Whether the order will be fulfilled using advance-fulfilment stock. */
    private Boolean advancePackage;

    /** Deadline for the buyer to start returns/refunds after completion (unix seconds). */
    private Long returnRequestDueDate;

    /** BR only: payment information list (NT 2025.001 invoice rules). */
    private List<PaymentInfo> paymentInfo;

    /** PH/TH/VN/MY/BR/TW: whether the order includes a hot-listing item. */
    private Boolean hotListingOrder;

    /** BR only: whether the order is a SIP order (requires the international_label optional field). */
    private Boolean isInternational;

    /** Whether the whole order can be cancelled. */
    private Boolean canFullCancelOrder;

    /** Whether the order is eligible for partial cancellation. */
    private Boolean canPartialCancelOrder;

    /**
     * The buyer's out-of-stock preference: 0 = ship available items only,
     * 1 = cancel the entire order.
     */
    private Long buyerPreferenceForPartialCancellation;

    /** 0 = not a refundable sample order, 1 = refundable sample order. */
    private Integer affiliateSampleType;

    // ------------------------------------------------------------------
    // nested types
    // ------------------------------------------------------------------

    /** One item of the order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Item {

        /** Shopee's unique identifier for the item. */
        private Long itemId;

        /** The name of the item. */
        private String itemName;

        /** The item SKU (parent SKU). */
        private String itemSku;

        /** ID of the model that belongs to the item. */
        private Long modelId;

        /** Name of the model. */
        private String modelName;

        /** The model SKU. */
        private String modelSku;

        /** The number of identical items purchased at the same time. */
        private Integer modelQuantityPurchased;

        /** Whether the item uses Fulfillment Mapping (FFM) bundle logic (whitelisted shops). */
        private Boolean isFulfillmentMapping;

        /** The Bundle SKU id purchased by the buyer (whitelisted shops, FFM only). */
        private String bundleSkuId;

        /** The underlying Parent SKUs of a mapped Bundle SKU (FFM only). */
        private List<FulfillmentComponent> components;

        /** The original price of the item in the listing currency. */
        private Double modelOriginalPrice;

        /** The after-discount price (equals original when no discount; 0 for bundle deal items). */
        private Double modelDiscountedPrice;

        /** Whether the buyer bought the item in wholesale price. */
        private Boolean wholesale;

        /** The weight of the item. */
        private Double weight;

        /** Whether the item belongs to an add-on deal. */
        private Boolean addOnDeal;

        /** True = main item, false = sub item. */
        private Boolean mainItem;

        /** Unique id that distinguishes groups of items in cart/order (e.g. add-on deal). */
        private Long addOnDealId;

        /**
         * product_promotion / flash_sale / bundle_deal / add_on_deal_main /
         * add_on_deal_sub.
         */
        private String promotionType;

        /** The id of the promotion. */
        private Long promotionId;

        /** The identity of the order item. */
        private Long orderItemId;

        /** Unique order-item identity (distinguishes bundle deal order items). */
        private Long lineItemId;

        /** The identity of the product promotion. */
        private Integer promotionGroupId;

        /** Image info of the product. */
        private ImageInfo imageInfo;

        /**
         * Fulfilment warehouse id(s) of the item (multi-warehouse sellers).
         * Shopee returns this as an array in the official sample; a scalar
         * from some markets is accepted as well.
         */
        private List<String> productLocationId;

        /** Whether the item is a prescription item (PH/TH/ID local shops). */
        private Boolean isPrescriptionItem;

        /**
         * Whether validating the prescription status failed (label service
         * error); the status is then uncertain (PH/TH/ID local shops).
         */
        private Boolean errorInFetchingIsPrescriptionItem;

        /** Teleconsultation session id the buyer used to order the item (empty if none). */
        private String consultationId;

        /** Whether the item is a B2C shop item (docs: "is_b2c_owned_item", a dev-side naming bug). */
        private Boolean isB2cOwnedItem;

        /** Item-level and package-level promotions applied to the product. */
        private List<ItemPromotion> promotionList;

        /** PH/TH/VN/MY/BR/TW: whether the item is a hot listing. */
        private Boolean hotListingItem;

        /** The quantity of the model that remains active in the order. */
        private Integer activeQty;

        /** The quantity currently under a cancellation request (not finalised). */
        private Integer cancelRequestedQty;

        /** The quantity already successfully cancelled. */
        private Integer cancelledQty;

        /** The quantity currently under a return/refund request. */
        private Integer returnRequestedQty;

        /** The quantity already successfully returned. */
        private Integer returnedQty;

        /** IMEI values assigned to the item (certain FBS shops). */
        private List<String> imeiList;
    }

    /** One promotion applied to an order item (item or package level). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemPromotion {

        /**
         * The promotion type, e.g. low_price_promotion, deep_discount,
         * platform_sale, seller_discount, flash_sale, wholesale,
         * welcome_package_free_gift, brand_flash_sale, ...
         */
        private String promotionType;

        /** The unique id of the promotion (numeric string format). */
        private Long promotionId;
    }

    /** One package under the order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OrderPackage {

        /** Shopee's unique identifier for the package. */
        private String packageNumber;

        /** The Shopee logistics status of the order. */
        private String logisticsStatus;

        /** The identity of the logistics channel. */
        private Long logisticsChannelId;

        /** The logistics service provider selected by the buyer. */
        private String shippingCarrier;

        /** Whether the package allows a self-designed AWB (false = system AWB only). */
        private Boolean allowSelfDesignAwb;

        /** The items of this package. */
        private List<PackageItem> itemList;

        /** Display weight (grams) used to calculate ASF for this parcel. */
        private Integer parcelChargeableWeightGram;

        /** Common identifier for multiple orders combined in the same parcel. */
        private Long groupShipmentId;

        /** TW non-integrated channel: virtual phone number to contact the recipient. */
        private String virtualContactNumber;

        /** TW non-integrated channel: query number for virtual phone calls. */
        private String packageQueryNumber;

        /** TW 30029 channel: sorting group of the package (after shipment is arranged). */
        private String sortingGroup;
    }

    /** One item entry of an order package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PackageItem {

        /** Shopee's unique identifier for the item. */
        private Long itemId;

        /** Shopee's unique identifier for the model. */
        private Long modelId;

        /** The number of identical items/variations purchased at the same time. */
        private Integer modelQuantity;

        /** The identity of the order item. */
        private Long orderItemId;

        /** The identity of the product promotion. */
        private Integer promotionGroupId;

        /** The warehouse id of the item. */
        private String productLocationId;
    }

    /** The invoice data of the order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class InvoiceData {

        /** The number of the invoice. */
        private String number;

        /** The series number of the invoice. */
        private String seriesNumber;

        /** The access key of the invoice. */
        private String accessKey;

        /** The issue date of the invoice (unix seconds). */
        private Long issueDate;

        /** The total value of the invoice. */
        private Double totalValue;

        /** The products total value of the invoice. */
        private Double productsTotalValue;

        /** The tax code of the invoice. */
        private String taxCode;

        /** valid (the sent invoice is valid) or pending (system waiting for the invoice). */
        private String status;

        /** The failed reason when status is pending. */
        private String pendingReason;
    }

    /** One payment entry (BR only, NT 2025.001 invoice rules). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PaymentInfo {

        /** The payment method (Credit Card, Debit Card, Pix, ...). */
        private String paymentMethod;

        /** The CNPJ of the payment processor handling the transaction. */
        private String paymentProcessorRegister;

        /** The card brand (VISA, MASTER, ...); empty for Pix. */
        private String cardBrand;

        /** The payment authorization code generated by the bank/processor. */
        private String transactionId;

        /** The amount paid with this payment method. */
        private Double paymentAmount;
    }
}