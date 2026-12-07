package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code fail_list[]} entry shared by the batch logistics results
 * (get_mass_shipping_parameter / mass_ship_order /
 * get_mass_tracking_number).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FailEntry {

    /** Shopee's unique identifier for the package. */
    private String packageNumber;

    /** The reason for the failure. */
    private String failReason;
}