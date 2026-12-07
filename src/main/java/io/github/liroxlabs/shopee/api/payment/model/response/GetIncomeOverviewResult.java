package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.payment.get_income_overview}
 * ({@code GET /api/v2/payment/get_income_overview}).
 *
 * <p>Doc note: the response sample places {@code total_income} at the
 * top level (without the standard {@code response} wrapper), while the
 * parameter tree puts it inside {@code response}; the parameter tree
 * (standard envelope) wins.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeOverviewResult {

    /**
     * The latest payout date of the released income (YYYY-MM-DD, CN shops
     * only).
     */
    private String latestPayoutDate;

    /** The total income components. */
    private TotalIncomeEntry totalIncome;

    /** The total income components. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TotalIncomeEntry {

        /**
         * The total pending amount (Local: orders before ESCROW_PAID; CB:
         * orders before ESCROW_PAYOUT).
         */
        private Double pendingAmount;

        /**
         * The amount queued for the next payout cycle (CB only).
         */
        private Double toReleaseAmount;

        /** The total amount successfully released to the seller. */
        private Double releasedAmount;
    }
}