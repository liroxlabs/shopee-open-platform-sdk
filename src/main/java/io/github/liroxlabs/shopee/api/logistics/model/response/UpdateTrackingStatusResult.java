package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.update_tracking_status}
 * ({@code POST /api/v2/logistics/update_tracking_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateTrackingStatusResult {

    /** The update result: succeed or failed. */
    private String updateResult;
}