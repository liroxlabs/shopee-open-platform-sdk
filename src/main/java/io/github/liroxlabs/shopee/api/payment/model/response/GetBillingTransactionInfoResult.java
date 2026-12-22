package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.payment.get_billing_transaction_info}
 * ({@code POST /api/v2/payment/get_billing_transaction_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBillingTransactionInfoResult {

    /** The billing transactions of the page. */
    private List<TransactionEntry> transactions;

    /** Whether there is more data. */
    private Boolean more;

    /** Cursor for the next batch. */
    private String nextCursor;

    /** One billing transaction. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TransactionEntry {

        /** The amount of the transaction. */
        private Double amount;

        /** The transaction currency. */
        private String currency;

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The cost header the transaction belongs to. */
        private String costHeader;

        /** The detailed scenario of the transaction. */
        private String scenario;

        /** The detailed description of the transaction. */
        private String remark;

        /** The transaction level: order or shop. */
        private String level;

        /** The billing transaction type (Escrow / Adjustment). */
        private String billingTransactionType;

        /** The billing transaction status (To Release / Released). */
        private String billingTransactionStatus;
    }
}