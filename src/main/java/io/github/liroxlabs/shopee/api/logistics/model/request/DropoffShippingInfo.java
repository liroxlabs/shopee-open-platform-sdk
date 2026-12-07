package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code dropoff} object of {@code v2.logistics.ship_order} and
 * {@code v2.logistics.mass_ship_order}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DropoffShippingInfo {

    /** The identity of the dropoff branch. */
    private Long branchId;

    /** The real name of the sender. */
    private String senderRealName;

    /**
     * Input when {@code tracking_number} is returned under
     * {@code info_needed.dropoff}.
     */
    private String trackingNumber;

    /** The selected 3PL partner to drop off parcels with (TW). */
    private String slug;
}