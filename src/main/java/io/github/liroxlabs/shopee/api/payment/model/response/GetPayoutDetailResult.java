package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.payment.get_payout_detail}
 * ({@code GET /api/v2/payment/get_payout_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPayoutDetailResult {

    /** Whether there is a next page. */
    private Boolean more;

    /** The payouts of the page. */
    private List<PayoutEntry> payoutList;

    /** One payout with its escrows and offline adjustments. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PayoutEntry {

        /** The information of the payout. */
        private PayoutInfoEntry payoutInfo;

        /** The escrows included in the payout. */
        private List<EscrowAmountEntry> escrowList;

        /** The offline adjustments included in the payout. */
        private List<OfflineAdjustmentEntry> offlineAdjustmentList;

        /** The payout summary. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class PayoutInfoEntry {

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
        }

        /** One escrow amount of an order. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class EscrowAmountEntry {

            /** The total amount expected for the order. */
            private Double escrowAmount;

            /** The currency of the escrow amount. */
            private String currency;

            /** Shopee's unique identifier for the order. */
            private String orderSn;
        }

        /** One offline adjustment. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class OfflineAdjustmentEntry {

            /** The adjustment amount. */
            private Double adjustmentAmount;

            /** The reason module of the adjustment. */
            private String module;

            /** The remark of the adjustment reason. */
            private String remark;

            /** The scenario of the adjustment. */
            private String scenario;

            /** The adjustment dimension: shop or order. */
            private String adjustmentLevel;

            /** Shopee's unique identifier for the order. */
            private String orderSn;
        }
    }
}