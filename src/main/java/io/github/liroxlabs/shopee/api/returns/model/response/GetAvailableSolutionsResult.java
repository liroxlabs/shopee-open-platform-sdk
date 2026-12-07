package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.get_available_solutions}
 * ({@code GET /api/v2/returns/get_available_solutions}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAvailableSolutionsResult {

    /** The serial number of the return. */
    private String returnSn;

    /** The ReturnRefund solution. */
    private OfferSolutionEntry offerReturnRefund;

    /** The Refund-only solution. */
    private OfferSolutionEntry offerRefund;

    /** One offer solution. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OfferSolutionEntry {

        /** Whether the solution is available for the seller to select. */
        private Boolean eligibility;

        /** Whether the refund is adjustable for the solution. */
        private Boolean refundAmountAdjustable;

        /**
         * The max refund amount (returned when
         * refund_amount_adjustable is true).
         */
        private Double maxRefundAmount;

        /**
         * The min refund amount (returned when
         * refund_amount_adjustable is true).
         */
        private Double minRefundAmount;
    }
}