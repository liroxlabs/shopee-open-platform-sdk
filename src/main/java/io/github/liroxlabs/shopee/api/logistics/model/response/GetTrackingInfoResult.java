package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.get_tracking_info}
 * ({@code GET /api/v2/logistics/get_tracking_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingInfoResult {

    private String orderSn;

    private String packageNumber;

    /** The current logistics status of the order. */
    private String logisticsStatus;

    /** The tracking info timeline of the order. */
    private List<TrackingInfoEntry> trackingInfo;

    /** [TW Only] 6-digit PIN to collect RTS parcels at service points. */
    private String collectionPinCode;

    /** The tracking number of the reversed logistics. */
    private String reversedTrackingNumber;

    /** The courier name of the reversed logistics. */
    private String reversedCourierName;

    /** The tracking timeline of the reversed logistics. */
    private List<ReversedTrackingInfoEntry> reversedTrackingInfo;

    /** One tracking info item of the order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TrackingInfoEntry {

        /** The time when this tracking info was updated (unix timestamp). */
        private Long updateTime;

        /** The description of the tracking info. */
        private String description;

        /** The logistics status at this update. */
        private String logisticsStatus;

        /** OTP generated when the parcel enters the RTS process. */
        private String returnCode;

        /** [TW Only] PIN to collect RTS parcels at service points. */
        private String collectionPinCode;

        /** The tracking number of the reversed logistics. */
        private String reversedTrackingNumber;

        /** The courier name of the reversed logistics. */
        private String reversedCourierName;

        /** The tracking timeline of the reversed logistics. */
        private List<ReversedTrackingInfoEntry> reversedTrackingInfo;
    }

    /** One item of the reversed logistics timeline. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReversedTrackingInfoEntry {

        /** The update time (unix timestamp). */
        private Long updateTime;

        /** The description. */
        private String description;
    }
}