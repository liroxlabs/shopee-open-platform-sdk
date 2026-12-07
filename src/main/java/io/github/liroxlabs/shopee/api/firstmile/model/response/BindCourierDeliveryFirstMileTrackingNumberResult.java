package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.bind_courier_delivery_first_mile_tracking_number}:
 * the binding id with the success / fail order lists.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BindCourierDeliveryFirstMileTrackingNumberResult {

    /** The binding id the orders were bound to. */
    private String bindingId;

    /** The orders that were bound successfully. */
    private List<FirstMileOrderRefEntry> successList;

    /** The orders that failed to bind, with the error details. */
    private List<FirstMileOrderFailEntry> failList;

    public BindCourierDeliveryFirstMileTrackingNumberResult() {
    }
}