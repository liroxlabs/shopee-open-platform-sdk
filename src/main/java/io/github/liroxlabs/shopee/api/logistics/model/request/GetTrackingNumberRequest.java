package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.logistics.get_tracking_number}
 * ({@code GET /api/v2/logistics/get_tracking_number}).
 */
@Builder(builderClassName = "Builder")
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

    private GetTrackingNumberRequest(String orderSn, String packageNumber, String responseOptionalFields) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
        this.responseOptionalFields = responseOptionalFields;
        validate();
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
}