package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_shipping_order}
 * ({@code POST /api/v2/logistics/update_shipping_order}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShippingOrderRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number (use {@code -}).
     */
    private String packageNumber;

    /** The new pickup arrangement (address + time slot). */
    private PickupShippingInfo pickup;

    private UpdateShippingOrderRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.packageNumber = b.packageNumber;
        this.pickup = b.pickup;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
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
        if (pickup == null || pickup.getAddressId() == null
                || pickup.getPickupTimeId() == null || pickup.getPickupTimeId().isEmpty()) {
            throw new IllegalArgumentException("pickup.addressId and pickup.pickupTimeId are required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String orderSn;
        private String packageNumber;
        private PickupShippingInfo pickup;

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

        public UpdateShippingOrderRequest build() {
            UpdateShippingOrderRequest request = new UpdateShippingOrderRequest(this);
            request.validate();
            return request;
        }
    }
}