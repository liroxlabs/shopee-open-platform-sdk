package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_detail}: the detail of one
 * first-mile tracking number (orders paged by cursor).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDetailRequest {

    /** The first-mile tracking number. Required. */
    private String firstMileTrackingNumber;

    /** Starting entry of the page (default empty). */
    private String cursor;

    private GetDetailRequest(String firstMileTrackingNumber, String cursor) {
        this.firstMileTrackingNumber = firstMileTrackingNumber;
        this.cursor = cursor;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("first_mile_tracking_number", firstMileTrackingNumber);
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (firstMileTrackingNumber == null || firstMileTrackingNumber.isEmpty()) {
            throw new IllegalArgumentException("firstMileTrackingNumber is required");
        }
    }
}