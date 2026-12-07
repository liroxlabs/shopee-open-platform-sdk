package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_shipping_parameter}
 * ({@code GET /api/v2/logistics/get_shipping_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingParameterResult {

    /** The parameter groups the shipping order must be initialised with. */
    private InfoNeededEntry infoNeeded;

    /** Logistics information for dropoff mode orders. */
    private DropoffInfoEntry dropoff;

    /** Logistics information for pickup mode orders. */
    private PickupInfoEntry pickup;
}