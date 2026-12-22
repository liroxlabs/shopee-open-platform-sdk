package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_performance_data_update_time}: query the
 * latest update date of the AMS dashboard metrics.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPerformanceDataUpdateTimeRequest {

    /** Applicable values of {@code marker_type}. */
    public static final List<String> MARKER_TYPES =
            Arrays.asList("AmsMarker");

    /**
     * Marker type; {@code AmsMarker} queries the data update date of the
     * AMS metrics.
     */
    private String markerType;

    private GetPerformanceDataUpdateTimeRequest(String markerType) {
        this.markerType = markerType;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("marker_type", markerType);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (markerType == null || !MARKER_TYPES.contains(markerType)) {
            throw new IllegalArgumentException(
                    "markerType must be one of " + MARKER_TYPES
                            + ": " + markerType);
        }
    }
}