package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_billing_transaction_info}
 * ({@code POST /api/v2/payment/get_billing_transaction_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBillingTransactionInfoRequest {

    /** Max page size. */
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * Billing transaction types: 1 = TO_RELEASE, 2 = RELEASED.
     */
    private Integer billingTransactionInfoType;

    /**
     * The encrypted_payout_id values from {@code v2.payment.get_payout_info}.
     */
    private List<String> encryptedPayoutIds;

    /** Cursor for the starting entry; default "" (empty string). */
    private String cursor;

    /** Number of entries returned (max 100). */
    private Integer pageSize;

    private GetBillingTransactionInfoRequest(Builder b) {
        this.billingTransactionInfoType = b.billingTransactionInfoType;
        this.encryptedPayoutIds = b.encryptedPayoutIds;
        this.cursor = b.cursor;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (billingTransactionInfoType == null) {
            throw new IllegalArgumentException("billingTransactionInfoType is required");
        }
        if (encryptedPayoutIds == null) {
            throw new IllegalArgumentException("encryptedPayoutIds is required");
        }
        if (cursor == null) {
            throw new IllegalArgumentException("cursor is required (use \"\" for the first call)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer billingTransactionInfoType;
        private List<String> encryptedPayoutIds;
        private String cursor;
        private Integer pageSize;

        public Builder billingTransactionInfoType(Integer billingTransactionInfoType) {
            this.billingTransactionInfoType = billingTransactionInfoType;
            return this;
        }

        public Builder encryptedPayoutIds(List<String> encryptedPayoutIds) {
            this.encryptedPayoutIds = encryptedPayoutIds;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetBillingTransactionInfoRequest build() {
            GetBillingTransactionInfoRequest request = new GetBillingTransactionInfoRequest(this);
            request.validate();
            return request;
        }
    }
}