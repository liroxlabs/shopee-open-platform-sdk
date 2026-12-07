package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code non_integrated} object of {@code v2.logistics.ship_order}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class NonIntegratedShippingInfo {

    /** The tracking number assigned by the shipping carrier. */
    private String trackingNumber;
}