package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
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
@Builder(builderClassName = "Builder")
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

    private ShipOrderRequest(
            String orderSn,
            String packageNumber,
            PickupShippingInfo pickup,
            DropoffShippingInfo dropoff,
            NonIntegratedShippingInfo nonIntegrated) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.nonIntegrated = nonIntegrated;
        validate();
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
}