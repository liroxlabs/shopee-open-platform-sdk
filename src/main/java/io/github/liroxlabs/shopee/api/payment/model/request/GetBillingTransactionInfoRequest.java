package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.payment.get_billing_transaction_info}
 * ({@code POST /api/v2/payment/get_billing_transaction_info}).
 */
@Builder(builderClassName = "Builder")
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

    private GetBillingTransactionInfoRequest(
            Integer billingTransactionInfoType,
            List<String> encryptedPayoutIds,
            String cursor,
            Integer pageSize) {
        this.billingTransactionInfoType = billingTransactionInfoType;
        this.encryptedPayoutIds = encryptedPayoutIds;
        this.cursor = cursor;
        this.pageSize = pageSize;
        validate();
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
}