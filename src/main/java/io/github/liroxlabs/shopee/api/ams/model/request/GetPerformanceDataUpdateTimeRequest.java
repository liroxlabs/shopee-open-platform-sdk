package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_performance_data_update_time}: query the
 * latest update date of the AMS dashboard metrics.
 */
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

    private GetPerformanceDataUpdateTimeRequest(Builder b) {
        this.markerType = b.markerType;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String markerType;

        public Builder markerType(String markerType) {
            this.markerType = markerType;
            return this;
        }

        public GetPerformanceDataUpdateTimeRequest build() {
            GetPerformanceDataUpdateTimeRequest request =
                    new GetPerformanceDataUpdateTimeRequest(this);
            request.validate();
            return request;
        }
    }
}