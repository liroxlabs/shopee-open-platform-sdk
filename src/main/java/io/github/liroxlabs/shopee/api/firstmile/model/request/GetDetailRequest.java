package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_detail}: the detail of one
 * first-mile tracking number (orders paged by cursor).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDetailRequest {

    /** The first-mile tracking number. Required. */
    private String firstMileTrackingNumber;

    /** Starting entry of the page (default empty). */
    private String cursor;

    private GetDetailRequest(Builder b) {
        this.firstMileTrackingNumber = b.firstMileTrackingNumber;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String firstMileTrackingNumber;
        private String cursor;

        public Builder firstMileTrackingNumber(String firstMileTrackingNumber) {
            this.firstMileTrackingNumber = firstMileTrackingNumber;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetDetailRequest build() {
            GetDetailRequest request = new GetDetailRequest(this);
            request.validate();
            return request;
        }
    }
}