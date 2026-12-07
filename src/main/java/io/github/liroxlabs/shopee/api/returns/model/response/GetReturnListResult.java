package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.get_return_list}
 * ({@code GET /api/v2/returns/get_return_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReturnListResult {

    /** Whether there is a next page. */
    private Boolean more;

    /** The returns of the page. */
    @JsonProperty("return")
    private List<ReturnEntry> returnList;

    /** One return in the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReturnEntry {

        /** Image URLs of the return. */
        private List<String> image;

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

        /** Counter status (Data Definition - NegotiationStatus). */
        private String negotiationStatus;

        /** Proof status (Data Definition - SellerProofStatus). */
        private String sellerProofStatus;

        /**
         * Compensation status (Data Definition -
         * SellerCompensationStatus).
         */
        private String sellerCompensationStatus;

        /**
         * RRBOC or RRAOC (return raised before/after order complete).
         */
        private String returnRefundType;

        /** The most updated solution of the return/refund request. */
        private Integer returnSolution;

        /**
         * Whether the return_sn uses the "Seller Arrange" return method
         * (only TW and BR).
         */
        private Boolean isSellerArrange;

        /**
         * Whether uploading the shipping proof is mandatory for the
         * seller to confirm "Arrange Pickup".
         */
        private Boolean isShippingProofMandatory;

        /**
         * Type of the return refund request (Normal RR, In-transit RR,
         * Return-on-the-Spot, ...).
         */
        private Integer returnRefundRequestType;

        /**
         * Whether the seller or the warehouse validates the parcel
         * (seller_validation / warehouse_validation).
         */
        private String validationType;

        /**
         * [Only for warehouse_validation] The parcel's check-in status at
         * the warehouse.
         */
        private Integer isArrivedAtWarehouse;

        /** [Only for warehouse_validation] Warehouse handling actions. */
        private List<ReturnFollowUpActionEntry> followUpActionList;

        /** Whether the return includes items with partial quantities. */
        private Boolean isPartialQuantityReturn;

        /**
         * Whether the actual refund amount is less than the maximum
         * allowable refund.
         */
        private Boolean isRefundAmountAdjusted;

        /**
         * [Only for Local BR Sellers] The party responsible for the
         * shipping fees before acceptance.
         */
        private String shippingFeeResponsibility;
    }
}