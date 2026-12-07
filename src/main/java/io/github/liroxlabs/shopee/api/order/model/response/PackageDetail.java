package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One package of {@code v2.order.get_package_detail}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackageDetail {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** Shopee's unique identifier for the package under the order. */
    private String packageNumber;

    /**
     * The Shopee fulfillment status of the package
     * (V2.0 Data Definition - PackageFulfillmentStatus).
     */
    private String fulfillmentStatus;

    /** Last time a value of the package changed (unix seconds). */
    private Long updateTime;

    /** The identity of the logistics channel. */
    private Long logisticsChannelId;

    /** The logistics service provider selected by the buyer. */
    private String shippingCarrier;

    /** Whether the package allows a self-designed AWB (false = system AWB only). */
    private Boolean allowSelfDesignAwb;

    /** Shipping preparation time set by the seller. */
    private Long daysToShip;

    /** The deadline to ship out the package (unix seconds). */
    private Long shipByDate;

    /**
     * Pending terms: SYSTEM_PENDING, KYC_PENDING (TW CB only),
     * ARRANGE_SHIPMENT_PENDING.
     */
    private List<String> pendingTerms;

    /** Description of each pending term. */
    private List<String> pendingDescription;

    /** The tracking number of the package. */
    private String trackingNumber;

    /** TW only: tracking number expiration date (unix seconds). */
    private Long trackingNumberExpirationDate;

    /** The timestamp when pickup is done (unix seconds). */
    private Long pickupDoneTime;

    /** Whether this parcel is split. */
    private Boolean isSplitUp;

    /** The items of the package. */
    private List<Item> itemList;

    /** Detailed breakdown of the recipient address (may be masked per market). */
    private RecipientAddress recipientAddress;

    /** Display weight (grams) used to calculate ASF for this parcel. */
    private Long parcelChargeableWeightGram;

    /** Common identifier for multiple orders combined in the same parcel. */
    private Long groupShipmentId;

    /** TW non-integrated channel: virtual phone number to contact the recipient. */
    private String virtualContactNumber;

    /** TW non-integrated channel: query number for virtual phone calls. */
    private String packageQueryNumber;

    /** TW 30029 channel: sorting group value of the package. */
    private String sortingGroup;

    /**
     * Only effective when the package status is LOGISTICS_READY:
     * true = shipment arranged (system generating tracking number),
     * false = awaiting seller processing.
     */
    private Boolean isShipmentArranged;

    /** Package shipping urgency tag info. */
    private StatusInfoTag statusInfoTag;

    /** Whether the order can be split into multiple packages. */
    private Boolean canSplitOrder;

    /** Whether the order can be unsplit. */
    private Boolean canUnsplitOrder;

    /** Whether the order is a pre-order. */
    private Boolean isPreOrder;

    /** Name of the pharmacist for prescription orders. */
    private String pharmacistName;

    /** Prescription images of the order (ID/PH whitelist sellers). */
    private List<String> prescriptionImages;

    /** Time when the prescription was approved (unix seconds). */
    private Long prescriptionApprovalTime;

    /** Time when the prescription was rejected (unix seconds). */
    private Long prescriptionRejectionTime;

    /** Whether this is a buyer self-collection-at-store order. */
    private Boolean isBuyerShopCollection;

    /** Image urls of the proof for buyer self collection at the store. */
    private List<String> buyerProofOfCollection;

    /**
     * System-calculated preparation deadline (unix seconds), computed when the
     * status changes to LOGISTICS_READY (channels with Auto Call Driver +
     * Preparation Time enabled).
     */
    private Long preparationEndTime;

    /** The driver info, once the driver is successfully called. */
    private DriverInfo driverInfo;

    /** Whether the whole order can be cancelled. */
    private Boolean canFullCancelOrder;

    /** Whether the order is eligible for partial cancellation. */
    private Boolean canPartialCancelOrder;

    /**
     * The buyer's out-of-stock preference: 0 = ship available items only,
     * 1 = cancel the entire order.
     */
    private Long buyerPreferenceForPartialCancellation;

    /** The invoice pending status of the package. */
    private InvoicePending invoicePending;

    /** Who last updated the pickup time: seller or system (not always returned). */
    private String latestPickupTimeChangeSource;

    /** The pickup start time of the package (unix seconds; not always returned). */
    private Long pickupTime;

    // ------------------------------------------------------------------
    // nested types
    // ------------------------------------------------------------------

    /** One item entry of the package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Item {

        /** Shopee's unique identifier for the item. */
        private Long itemId;

        /** Shopee's unique identifier for the model. */
        private Long modelId;

        /** The item SKU (parent SKU). */
        private String itemSku;

        /** The model SKU. */
        private String modelSku;

        /** The number of identical items/variations purchased at the same time. */
        private Long modelQuantity;

        /** Whether the item uses Fulfillment Mapping (FFM) bundle logic (whitelisted shops). */
        private Boolean isFulfillmentMapping;

        /** The Bundle SKU id (whitelisted shops, FFM only). */
        private String bundleSkuId;

        /** The underlying Parent SKUs of a mapped Bundle SKU (FFM only). */
        private List<FulfillmentComponent> components;

        /** The identity of the order item. */
        private Long orderItemId;

        /** The identity of the product promotion. */
        private Long promotionGroupId;

        /** The warehouse id of the item. */
        private String productLocationId;

        /** Teleconsultation session id (empty if the item was not ordered through one). */
        private String consultationId;

        /** Whether the item is a prescription item (PH/TH/ID whitelist shops). */
        private Boolean isPrescriptionItem;

        /** Whether validating the prescription status failed (label service error). */
        private Boolean errorInFetchingIsPrescriptionItem;

        /** Prescription check status (0 NONE, 1 PASSED, 2 FAILED for ID/PH). */
        private Integer prescriptionCheckStatus;

        /** Why the prescription was rejected (empty when not rejected). */
        private String prescriptionRejectReason;

        /** IMEI values assigned to the item (certain FBS shops). */
        private List<String> imeiList;
    }

    /** Package shipping urgency tag information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StatusInfoTag {

        /**
         * Tag type: 0 none, 1 will be cancelled within 1 day, 2 must ship
         * before the timestamp, 3 shipment delayed, 4 must ship within the
         * current hour, 5 will be cancelled at the timestamp.
         */
        private Integer tagId;

        /** When tagId is 2 or 5: the specific timestamp; otherwise 0. */
        private Long timestamp;
    }

    /** Driver info after the driver was successfully called. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DriverInfo {

        /** Driver name. */
        private String driverName;

        /** Driver phone number. */
        private String driverPhone;

        /** Delivery vehicle type. */
        private String vehicleType;

        /** License plate number. */
        private String licensePlate;

        /** URL of the driver's photo. */
        private String courierPhoto;

        /** Earliest estimated arrival time at the pickup address (unix seconds). */
        private Long etaStartTime;

        /** Latest estimated arrival time at the pickup address (unix seconds). */
        private Long etaEndTime;

        /**
         * Driver status: Allocating Driver / Driver assigned / Driver is on
         * the way / Driver is arrived.
         */
        private String driverStatus;
    }

    /** The invoice pending status of the package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class InvoicePending {

        /** valid (the sent invoice is valid) or pending (system waiting for the invoice). */
        private String status;

        /** The failed reason when status is pending. */
        private String pendingReason;
    }
}