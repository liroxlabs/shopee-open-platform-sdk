package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.bind_courier_delivery_first_mile_tracking_number}:
 * the binding id with the success / fail order lists.
 */
@NoArgsConstructor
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

}