package io.github.liroxlabs.shopee.api.payment.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.payment.get_wallet_transaction_list}
 * ({@code GET /api/v2/payment/get_wallet_transaction_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWalletTransactionListResult {

    /** The wallet transactions of the page. */
    private List<WalletTransactionEntry> transactionList;

    /** Whether there is a next page. */
    private Boolean more;

    /** One wallet transaction. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WalletTransactionEntry {

        /** The transaction status: FAILED, COMPLETED, PENDING, INITIAL. */
        private String status;

        /** The type of the transaction. */
        private String transactionType;

        /**
         * The transaction title sent by the client (Adjustment Center)
         * for adjustments (ID local sellers).
         */
        private String txnTitle;

        /** The amount of the transaction. */
        private Double amount;

        /** The current balance of the account. */
        private Double currentBalance;

        /** The create time of the transaction (timestamp). */
        private Long createTime;

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The serial number of the return. */
        private String refundSn;

        /** The type of the withdrawal. */
        private String withdrawalType;

        /** The transaction fee. */
        private Double transactionFee;

        /** The detailed description of a topup success/failure. */
        private String description;

        /** The name of the buyer. */
        private String buyerName;

        /** The pay orders related to the transaction. */
        private List<PayOrderEntry> payOrderList;

        /** The name of the shop. */
        private String shopName;

        /**
         * The withdrawal id (withdrawal_created/completed/cancelled
         * transactions).
         */
        private Long withdrawalId;

        /** The reason of an ADJUSTMENT_ADD/ADJUSTMENT_MINUS. */
        private String reason;

        /**
         * The root withdrawal id when a withdrawal was split due to the
         * withdrawal limit.
         */
        private Long rootWithdrawalId;

        /** The transaction tab type the transaction belongs to. */
        private String transactionTabType;

        /** The money flow: MONEY_IN / MONEY_OUT. */
        private String moneyFlow;

        /** The outlet shop name of an outlet transaction. */
        private String outletShopName;

        /** One related pay order. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class PayOrderEntry {

            /** Shopee's unique identifier for the order. */
            private String orderSn;

            /** The name of the shop. */
            private String shopName;
        }
    }
}