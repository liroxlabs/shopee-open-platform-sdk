package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.get_return_detail}
 * ({@code GET /api/v2/returns/get_return_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReturnDetailResult {

    /** Image URLs of the return. */
    private List<String> image;

    /** Buyer videos attached to the return. */
    private List<BuyerVideoEntry> buyerVideos;

    /** The original return reason submitted by the buyer. */
    private String reason;

    /** The reason text provided by the buyer. */
    private String textReason;

    /** The return reason reassessed by the platform. */
    private String reassessedRequestReason;

    /** The serial number of the return. */
    private String returnSn;

    /** Amount of the refund. */
    private Double refundAmount;

    /** Currency of the return. */
    private String currency;

    /** The time the return was created (timestamp). */
    private Long createTime;

    /** The time the return was last modified (timestamp). */
    private Long updateTime;

    /** The current return status (Data Definition - ReturnStatus). */
    private String status;

    /** The last time the seller can deal with this return (timestamp). */
    private Long dueDate;

    /** The tracking number assigned by the shipping carrier. */
    private String trackingNumber;

    /** The reasons of the seller dispute (while disputed). */
    private List<String> disputeReason;

    /** The dispute reasons provided by the seller (while disputed). */
    private List<String> disputeTextReason;

    /** Whether items must be sent back to the seller. */
    private Boolean needsLogistics;

    /** Order price before discount. */
    private Double amountBeforeDiscount;

    /** Buyer information. */
    private ReturnUserEntry user;

    /** The returned items. */
    private List<ReturnItemEntry> item;

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The due date for the buyer to ship the order (timestamp). */
    private Long returnShipDueDate;

    /** The due date for the seller to deal with the return (timestamp). */
    private Long returnSellerDueDate;

    /** The bundle-deal activities of the order. */
    private List<ActivityEntry> activity;

    /** Seller proof information. */
    private SellerProofEntry sellerProof;

    /** Seller compensation information. */
    private SellerCompensationEntry sellerCompensation;

    /** Negotiation information. */
    private NegotiationEntry negotiation;

    /** The reverse logistics status (Data Definition - LogisticsStatus). */
    private String logisticsStatus;

    /**
     * The latest reverse logistic status of the return.
     * Note: the doc sample spells the key {@code reverse_logistic_status}
     * (singular) while the parameter tree says
     * {@code reverse_logistics_status}; the sample wins.
     */
    private String reverseLogisticStatus;

    /** The buyer's pickup address. */
    private ReturnPickupAddressEntry returnPickupAddress;

    /** [Only for TW non-integrated] The virtual phone number. */
    private String virtualContactNumber;

    /** [Only for TW non-integrated] The package query number. */
    private String packageQueryNumber;

    /** The return warehouse address. */
    private ReturnAddressEntry returnAddress;

    /** RRBOC or RRAOC. */
    private String returnRefundType;

    /** The most updated solution of the return/refund request. */
    private Integer returnSolution;

    /** Whether the return_sn uses the "Seller Arrange" method (TW/BR). */
    private Boolean isSellerArrange;

    /** Whether uploading the shipping proof is mandatory. */
    private Boolean isShippingProofMandatory;

    /** Whether the seller already uploaded the shipping proof. */
    private Boolean hasUploadedShippingProof;

    /**
     * Whether the selected reverse logistic channel is integrated or
     * non-integrated.
     */
    private Boolean isReverseLogisticsChannelIntegrated;

    /** The reverse logistic carrier name. */
    private String reverseLogisticChannelName;

    /** Type of the return refund request. */
    private Integer returnRefundRequestType;

    /** seller_validation / warehouse_validation. */
    private String validationType;

    /** [Only for warehouse_validation] Parcel check-in status. */
    private Integer isArrivedAtWarehouse;

    /** [Only for warehouse_validation] Warehouse handling actions. */
    private List<ReturnFollowUpActionEntry> followUpActionList;

    /** Whether the return includes items with partial quantities. */
    private Boolean isPartialQuantityReturn;

    /** Whether the actual refund amount is less than the maximum. */
    private Boolean isRefundAmountAdjusted;

    /** [Only for Local BR Sellers] Shipping fee responsibility party. */
    private String shippingFeeResponsibility;

    /** [Only for Local BR Sellers] Shipping fee responsibility reason. */
    private String shippingFeeResponsibilityReason;

    /** One buyer video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BuyerVideoEntry {

        /** The thumbnail url of the video. */
        private String thumbnailUrl;

        /** The url of the video. */
        private String videoUrl;
    }

    /** One bundle-deal activity. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ActivityEntry {

        /** The id of the activity. */
        private Long activityId;

        /** The type of the activity (e.g. BUNDLE). */
        private String activityType;

        /** The activity's original price. */
        private String originalPrice;

        /** The activity's discounted price. */
        private String discountedPrice;

        /** The items of the activity. */
        private List<ActivityItemEntry> items;

        /** The refund amount for bundle-deal cases. */
        private Double refundAmount;

        /** One item of a bundle-deal activity. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ActivityItemEntry {

            /** The id of the item. */
            private Long itemId;

            /** Shopee's unique identifier for a variation of an item. */
            private Long variationId;

            /** The item's purchased quantity. */
            private Long quantityPurchased;

            /** The item's original price. */
            private String originalPrice;
        }
    }

    /** Seller proof information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SellerProofEntry {

        /** Whether the seller needs to provide evidence. */
        private String sellerProofStatus;

        /** The deadline for submitting the evidence (timestamp). */
        private Long sellerEvidenceDeadline;
    }

    /** Seller compensation information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SellerCompensationEntry {

        /** Whether the seller is eligible for a compensation request. */
        private String sellerCompensationStatus;

        /** The deadline for requesting the compensation (timestamp). */
        private Long sellerCompensationDueDate;

        /** The compensation amount decided by the agent. */
        private Double compensationAmount;

        /** The compensation amount by type. */
        private CompensationAmountEntry compensationAmountList;

        /** One compensation amount entry. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class CompensationAmountEntry {

            /** The type of return-related compensation. */
            private String compensationType;

            /** The compensation amount. */
            private Double compensationAmount;
        }
    }

    /** Negotiation information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NegotiationEntry {

        /** Whether the seller can negotiate with the buyer. */
        private String negotiationStatus;

        /** The offer solution (Data Definition - ReturnSolution). */
        private String latestSolution;

        /** The refund amount in the latest offer solution. */
        private Double latestOfferAmount;

        /** Which party made the latest offer. */
        private String latestOfferCreator;

        /** The remaining counter limit. */
        private Integer counterLimit;

        /** The offer due date (timestamp). */
        private Long offerDueDate;
    }

    /** The buyer's pickup address. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReturnPickupAddressEntry {

        /** The receiver's address. */
        private String address;

        /** The receiver's name. */
        private String name;

        /** The receiver's phone. */
        private String phone;

        /** The receiver's town. */
        private String town;

        /** The receiver's district. */
        private String district;

        /** The receiver's city. */
        private String city;

        /** The receiver's state. */
        private String state;

        /** The receiver's region. */
        private String region;

        /** The receiver's zip code. */
        private String zipcode;
    }

    /** The return warehouse address. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReturnAddressEntry {

        /** The warehouse id where the item will be returned to. */
        private String whsId;
    }
}