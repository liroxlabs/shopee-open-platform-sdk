package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.logistics.get_shipping_parameter}
 * ({@code GET /api/v2/logistics/get_shipping_parameter}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingParameterRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number (use {@code -}).
     */
    private String packageNumber;

    private GetShippingParameterRequest(String orderSn, String packageNumber) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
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
    }
}