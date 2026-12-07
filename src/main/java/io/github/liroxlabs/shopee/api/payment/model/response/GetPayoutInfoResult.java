package io.github.liroxlabs.shopee.api.payment.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.payment.get_payout_info}
 * ({@code GET /api/v2/payment/get_payout_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPayoutInfoResult {

    /** The payouts of the page. */
    private List<PayoutEntry> payoutList;

    /** Whether there is more data. */
    private Boolean more;

    /** Cursor for the next batch; empty when all data has been returned. */
    private String nextCursor;

    /** One payout. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PayoutEntry {

        /** The settlement currency of the orders. */
        private String fromCurrency;

        /** The actual payout currency. */
        private String payoutCurrency;

        /** The settlement amount. */
        private Double fromAmount;

        /** The actual payout amount. */
        private Double payoutAmount;

        /** The exchange rate. */
        private String exchangeRate;

        /** The payout time (timestamp). */
        private Long payoutTime;

        /** The seller's payout service provider. */
        private String payService;

        /** The seller account receiving the payout. */
        private String payeeId;

        /**
         * The payout id used to query
         * {@code v2.payment.get_billing_transaction_info}.
         */
        private String encryptedPayoutId;
    }
}