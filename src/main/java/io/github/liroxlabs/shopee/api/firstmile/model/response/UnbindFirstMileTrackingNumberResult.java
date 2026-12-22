package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.unbind_first_mile_tracking_number}: the
 * unbinding result per order.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbindFirstMileTrackingNumberResult {

    /** The first-mile tracking number the orders were unbound from. */
    private String firstMileTrackingNumber;

    /** The per-order unbinding results (fail_* fields absent on success). */
    private List<FirstMileOrderResultEntry> orderList;

}