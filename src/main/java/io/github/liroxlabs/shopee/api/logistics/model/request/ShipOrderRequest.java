package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.ship_order}
 * ({@code POST /api/v2/logistics/ship_order}).
 *
 * <p>Which of {@code pickup} / {@code dropoff} / {@code non_integrated}
 * to fill depends on the {@code info_needed} returned by
 * {@code v2.logistics.get_shipping_parameter} for the same order.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShipOrderRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number.
     */
    private String packageNumber;

    /** Pickup info; required when {@code info_needed} contains {@code pickup}. */
    private PickupShippingInfo pickup;

    /** Dropoff info; required when {@code info_needed} contains {@code dropoff}. */
    private DropoffShippingInfo dropoff;

    /** Non-integrated channel info (manual tracking number). */
    private NonIntegratedShippingInfo nonIntegrated;

    private ShipOrderRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.packageNumber = b.packageNumber;
        this.pickup = b.pickup;
        this.dropoff = b.dropoff;
        this.nonIntegrated = b.nonIntegrated;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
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
        private PickupShippingInfo pickup;
        private DropoffShippingInfo dropoff;
        private NonIntegratedShippingInfo nonIntegrated;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder packageNumber(String packageNumber) {
            this.packageNumber = packageNumber;
            return this;
        }

        public Builder pickup(PickupShippingInfo pickup) {
            this.pickup = pickup;
            return this;
        }

        public Builder dropoff(DropoffShippingInfo dropoff) {
            this.dropoff = dropoff;
            return this;
        }

        public Builder nonIntegrated(NonIntegratedShippingInfo nonIntegrated) {
            this.nonIntegrated = nonIntegrated;
            return this;
        }

        public ShipOrderRequest build() {
            ShipOrderRequest request = new ShipOrderRequest(this);
            request.validate();
            return request;
        }
    }
}