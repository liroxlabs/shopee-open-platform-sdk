package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_wallet_transaction_list}
 * ({@code GET /api/v2/payment/get_wallet_transaction_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWalletTransactionListRequest {

    /** The starting entry index; default 0. */
    private Long pageNo;

    /** Number of entries to retrieve per call. */
    private Long pageSize;

    /** Start of the create-time range. */
    private Long createTimeFrom;

    /** End of the create-time range. */
    private Long createTimeTo;

    /** The wallet type. */
    private String walletType;

    /**
     * The transaction type (e.g. ESCROW_VERIFIED_ADD, TOPUP_SUCCESS,
     * WITHDRAWAL_CREATED, ADJUSTMENT_ADD, ...).
     */
    private String transactionType;

    /**
     * MONEY_IN (addition) / MONEY_OUT (deduction); empty for all.
     */
    private String moneyFlow;

    /**
     * The transaction tab type; only one value may be passed per call.
     */
    private String transactionTabType;

    private GetWalletTransactionListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.createTimeFrom = b.createTimeFrom;
        this.createTimeTo = b.createTimeTo;
        this.walletType = b.walletType;
        this.transactionType = b.transactionType;
        this.moneyFlow = b.moneyFlow;
        this.transactionTabType = b.transactionTabType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("create_time_from", String.valueOf(createTimeFrom));
        m.put("create_time_to", String.valueOf(createTimeTo));
        m.put("wallet_type", walletType);
        m.put("transaction_type", transactionType);
        m.put("money_flow", moneyFlow);
        m.put("transaction_tab_type", transactionTabType);
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (pageNo == null) {
            throw new IllegalArgumentException("pageNo is required");
        }
        if (pageSize == null || pageSize < 1) {
            throw new IllegalArgumentException("pageSize must be >= 1");
        }
        if (createTimeFrom == null) {
            throw new IllegalArgumentException("createTimeFrom is required");
        }
        if (createTimeTo == null) {
            throw new IllegalArgumentException("createTimeTo is required");
        }
        if (walletType == null || walletType.isEmpty()) {
            throw new IllegalArgumentException("walletType is required");
        }
        if (transactionType == null || transactionType.isEmpty()) {
            throw new IllegalArgumentException("transactionType is required");
        }
        if (moneyFlow == null) {
            throw new IllegalArgumentException("moneyFlow is required (use \"\" for all)");
        }
        if (transactionTabType == null) {
            throw new IllegalArgumentException(
                    "transactionTabType is required (use \"\" for all)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long pageNo;
        private Long pageSize;
        private Long createTimeFrom;
        private Long createTimeTo;
        private String walletType;
        private String transactionType;
        private String moneyFlow;
        private String transactionTabType;

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder createTimeFrom(Long createTimeFrom) {
            this.createTimeFrom = createTimeFrom;
            return this;
        }

        public Builder createTimeTo(Long createTimeTo) {
            this.createTimeTo = createTimeTo;
            return this;
        }

        public Builder walletType(String walletType) {
            this.walletType = walletType;
            return this;
        }

        public Builder transactionType(String transactionType) {
            this.transactionType = transactionType;
            return this;
        }

        public Builder moneyFlow(String moneyFlow) {
            this.moneyFlow = moneyFlow;
            return this;
        }

        public Builder transactionTabType(String transactionTabType) {
            this.transactionTabType = transactionTabType;
            return this;
        }

        public GetWalletTransactionListRequest build() {
            GetWalletTransactionListRequest request =
                    new GetWalletTransactionListRequest(this);
            request.validate();
            return request;
        }
    }
}