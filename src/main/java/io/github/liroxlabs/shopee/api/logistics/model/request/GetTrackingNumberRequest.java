package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_tracking_number}
 * ({@code GET /api/v2/logistics/get_tracking_number}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingNumberRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number (use {@code -}).
     */
    private String packageNumber;

    /**
     * The response fields to return, e.g.
     * {@code first_mile_tracking_number}.
     */
    private String responseOptionalFields;

    private GetTrackingNumberRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.packageNumber = b.packageNumber;
        this.responseOptionalFields = b.responseOptionalFields;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (orderSn != null) {
            m.put("order_sn", orderSn);
        }
        if (packageNumber != null) {
            m.put("package_number", packageNumber);
        }
        if (responseOptionalFields != null) {
            m.put("response_optional_fields", responseOptionalFields);
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (orderSn == null || orderSn.isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (packageNumber == null) {
            throw new IllegalArgumentException("packageNumber is required");
        }
        if (responseOptionalFields == null || responseOptionalFields.isEmpty()) {
            throw new IllegalArgumentException("responseOptionalFields is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String orderSn;
        private String packageNumber;
        private String responseOptionalFields;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder packageNumber(String packageNumber) {
            this.packageNumber = packageNumber;
            return this;
        }

        public Builder responseOptionalFields(String responseOptionalFields) {
            this.responseOptionalFields = responseOptionalFields;
            return this;
        }

        public GetTrackingNumberRequest build() {
            GetTrackingNumberRequest request = new GetTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }
}