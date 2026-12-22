package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.get_mass_shipping_parameter}
 * ({@code POST /api/v2/logistics/get_mass_shipping_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMassShippingParameterResult {

    /** The parameter groups the shipping orders must be initialised with. */
    private InfoNeededEntry infoNeeded;

    /** Logistics information for dropoff mode packages. */
    private DropoffInfoEntry dropoff;

    /** Logistics information for pickup mode packages. */
    private PickupInfoEntry pickup;

    /** The packages that were processed successfully. */
    private List<PackageSuccessEntry> successList;

    /** The packages that failed, with reasons. */
    private List<FailEntry> failList;
}