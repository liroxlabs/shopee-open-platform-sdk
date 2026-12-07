package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_mass_tracking_number}
 * ({@code POST /api/v2/logistics/get_mass_tracking_number}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMassTrackingNumberResult {

    /** The packages with tracking numbers retrieved successfully. */
    private List<TrackingSuccessEntry> successList;

    /** The packages that failed, with reasons. */
    private List<FailEntry> failList;

    /** Tracking number info of one successfully processed package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TrackingSuccessEntry {

        private String packageNumber;

        /** The tracking number of the order. */
        private String trackingNumber;

        /** The unique identifier for the package of BR correios. */
        private String plpNumber;

        /** First mile tracking number (cross-border sellers). */
        private String firstMileTrackingNumber;

        /** Last mile tracking number (cross-border BR sellers). */
        private String lastMileTrackingNumber;

        /** Hint when some fields cannot be returned in special scenarios. */
        private String hint;

        /** For drivers to identify parcels; instant + same-day orders only. */
        private String pickupCode;
    }
}