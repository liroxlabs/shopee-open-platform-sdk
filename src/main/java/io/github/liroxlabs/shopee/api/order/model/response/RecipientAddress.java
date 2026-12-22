package io.github.liroxlabs.shopee.api.order.model.response;

import io.github.liroxlabs.shopee.api.common.Geolocation;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Detailed breakdown of the recipient address, as returned by the order /
 * package / booking APIs.
 *
 * <p>Different parameters might be masked according to each market and kind of
 * seller (e.g. TW region integrated channel orders are all masked as "****").
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RecipientAddress {

    /** Recipient's name for the address. */
    private String name;

    /** Recipient's phone number input when the order was placed. */
    private String phone;

    /** The town of the recipient's address (region dependent). */
    private String town;

    /** The district of the recipient's address (region dependent). */
    private String district;

    /** The city of the recipient's address (region dependent). */
    private String city;

    /** The state/province of the recipient's address (region dependent). */
    private String state;

    /** The two-digit code representing the region of the recipient. */
    private String region;

    /** Recipient's postal code. */
    private String zipcode;

    /** The full address of the recipient, including country, state, street, etc. */
    private String fullAddress;

    /** Geolocation info (only available for {@code logistics_channel_id} 90026). */
    private Geolocation geolocation;
}