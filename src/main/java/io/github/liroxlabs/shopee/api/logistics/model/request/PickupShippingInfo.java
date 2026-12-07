package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code pickup} object of {@code v2.logistics.ship_order} and
 * {@code v2.logistics.update_shipping_order}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PickupShippingInfo {

    /** The identity of the address (from get_shipping_parameter). */
    private Long addressId;

    /** The pickup time id (one from the time_slot_list). */
    private String pickupTimeId;

    /**
     * Only for {@code ship_order}: input when {@code tracking_number} is
     * returned under {@code info_needed.pickup}.
     */
    private String trackingNumber;
}