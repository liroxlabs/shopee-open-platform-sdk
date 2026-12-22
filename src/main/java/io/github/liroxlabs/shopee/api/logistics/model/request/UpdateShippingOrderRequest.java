package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_shipping_order}
 * ({@code POST /api/v2/logistics/update_shipping_order}).
 */
@Builder(builderClassName = "Builder")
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

    private UpdateShippingOrderRequest(String orderSn, String packageNumber, PickupShippingInfo pickup) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
        this.pickup = pickup;
        validate();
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
}