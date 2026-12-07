package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.bind_first_mile_tracking_number}: the
 * binding result per order.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BindFirstMileTrackingNumberResult {

    /** The first-mile tracking number the orders were bound to. */
    private String firstMileTrackingNumber;

    /** The per-order binding results (fail_* fields absent on success). */
    private List<FirstMileOrderResultEntry> orderList;

    public BindFirstMileTrackingNumberResult() {
    }
}