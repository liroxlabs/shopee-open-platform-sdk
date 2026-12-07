package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.get_estimate_cancel_value}
 * (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEstimateCancelValueResult {

    /**
     * The estimated cancellation value for the selected item quantities
     * (string decimal, e.g. "1000"). Calculated before the actual
     * cancellation is submitted.
     */
    private String cancelValuePrice;
}