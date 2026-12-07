package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_tracking_info}
 * ({@code GET /api/v2/logistics/get_tracking_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingInfoRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is a package number.
     */
    private String packageNumber;

    private GetTrackingInfoRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.packageNumber = b.packageNumber;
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String orderSn;
        private String packageNumber;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder packageNumber(String packageNumber) {
            this.packageNumber = packageNumber;
            return this;
        }

        public GetTrackingInfoRequest build() {
            GetTrackingInfoRequest request = new GetTrackingInfoRequest(this);
            request.validate();
            return request;
        }
    }
}