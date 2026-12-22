package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.cancel_courier_delivery_first_mile_tracking_number}:
 * the binding id that was cancelled and the orders that were unbound.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelCourierDeliveryFirstMileTrackingNumberResult {

    /** The binding id that was cancelled. */
    private String bindingId;

    /** The orders that were unbound by the cancellation. */
    private List<FirstMileOrderRefEntry> unbindedOrderList;

}