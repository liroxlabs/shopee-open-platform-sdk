package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.get_reverse_tracking_info}
 * ({@code GET /api/v2/returns/get_reverse_tracking_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReverseTrackingInfoResult {

    /** The serial number of the return/refund request. */
    private String returnSn;

    /** Type of the return refund request. */
    private Integer returnRefundRequestType;

    /** seller_validation / warehouse_validation. */
    private String validationType;

    /** The latest reverse logistic status of the return. */
    private String reverseLogisticsStatus;

    /** The last update time of the reverse logistics status (timestamp). */
    private Long reverseLogisticsUpdateTime;

    /**
     * The maximum estimated delivery date of the reverse logistics.
     * Note: the doc sample returns the timestamp as a string; the sample
     * wins.
     */
    private String estimatedDeliveryDateMax;

    /** The minimum estimated delivery date of the reverse logistics. */
    private String estimatedDeliveryDateMin;

    /**
     * The collection pin code to enter for the seller to collect the
     * parcel in a collection point or locker.
     */
    private String collectionPinCode;

    /** The tracking number of the reverse logistics. */
    private String trackingNumber;

    /** The detailed tracking information list. */
    private List<TrackingInfoEntry> trackingInfo;

    /**
     * Post-return logistics status (the warehouse shipping the parcel
     * back to the seller).
     */
    private String postReturnLogisticsStatus;

    /**
     * The last update time of the post-return logistics status
     * (timestamp).
     */
    private Long postReturnLogisticsUpdateTime;

    /**
     * The tracking number of the post-return logistics (warehouse to
     * seller).
     */
    private String rtsTrackingNumber;

    /**
     * The post-return tracking details (only for Normal RR with
     * return_solution = 0 and warehouse_validation).
     */
    private List<TrackingInfoEntry> postReturnLogisticsTrackingInfo;

    /** One tracking information entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TrackingInfoEntry {

        /** The update time of the tracking info (timestamp). */
        private Long updateTime;

        /** The description of the tracking info. */
        private String trackingDescription;

        /** Image URLs of the ePOP after pickup from the buyer/warehouse. */
        private List<String> epopImageList;

        /** Image URLs of the ePOD after delivery to the seller. */
        private List<String> epodImageList;
    }
}