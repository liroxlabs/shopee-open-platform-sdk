package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code success_list[]} entry of the batch logistics results
 * (get_mass_shipping_parameter / mass_ship_order).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackageSuccessEntry {

    /** Shopee's unique identifier for the package. */
    private String packageNumber;
}