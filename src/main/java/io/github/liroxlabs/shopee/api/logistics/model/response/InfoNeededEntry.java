package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code info_needed} object shared by
 * {@code v2.logistics.get_shipping_parameter} and
 * {@code v2.logistics.get_mass_shipping_parameter}: the parameter groups
 * the shipping order must be initialised with.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InfoNeededEntry {

    /** May contain {@code branch_id}, {@code sender_real_name}, {@code tracking_no}. */
    private List<String> dropoff;

    /** May contain {@code address_id} and {@code pickup_time_id}. */
    private List<String> pickup;

    /** May contain {@code tracking_no}. */
    private List<String> nonIntegrated;
}