package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared order entry of the FirstMile detail responses
 * ({@code v2.first_mile.get_detail} and
 * {@code v2.first_mile.get_courier_delivery_detail}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FirstMileDetailOrderEntry {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The package number under the order. */
    private String packageNumber;

    /** The SLS tracking number of the order. */
    private String slsTrackingNumber;

    /** Whether the order has been picked up by the carrier. */
    private Boolean pickUpDone;

    /** Whether the order has arrived at the transit warehouse. */
    private Boolean arrivedTransitWarehouse;

}