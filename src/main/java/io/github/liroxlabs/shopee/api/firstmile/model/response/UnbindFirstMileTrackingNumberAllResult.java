package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.unbind_first_mile_tracking_number_all}:
 * the success / fail order lists.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbindFirstMileTrackingNumberAllResult {

    /** The orders that were unbound successfully. */
    private List<SuccessEntry> successList;

    /** The orders that failed to unbind, with the error details. */
    private List<FirstMileOrderFailEntry> failList;

    public UnbindFirstMileTrackingNumberAllResult() {
    }

    /** One unbound order with the binding it was unbound from. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The package number under the order. */
        private String packageNumber;

        /** The binding id (courier delivery) the order was unbound from. */
        private String bindingId;

        /** The first-mile tracking number the order was unbound from. */
        private String firstMileTrackingNumber;

        public SuccessEntry() {
        }
    }
}