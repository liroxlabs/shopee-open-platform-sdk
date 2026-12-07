package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_tracking_number}
 * ({@code GET /api/v2/logistics/get_tracking_number}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingNumberResult {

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