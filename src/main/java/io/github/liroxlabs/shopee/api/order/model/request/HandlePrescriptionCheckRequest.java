package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.handle_prescription_check}
 * ({@code POST /api/v2/order/handle_prescription_check}).
 * Approves or rejects a prescription (PH/TH/ID prescription orders).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn} / {@code is_approved} required</li>
 *   <li>{@code free_text} only usable when {@code reject_reason_code} is 5</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
public final class HandlePrescriptionCheckRequest {

    private final String orderSn;
    /**
     * Boolean (not primitive) on purpose: the wire field is {@code is_approved},
     * which Jackson only derives correctly from a wrapper-typed
     * {@code getIsApproved()} getter.
     */
    private final Boolean isApproved;
    private final Integer rejectReasonCode;
    private final List<PrescriptionCheckItem> items;
    private final String pharmacistName;
    private final String freeText;

    private HandlePrescriptionCheckRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.isApproved = b.isApproved;
        this.rejectReasonCode = b.rejectReasonCode;
        this.items = b.items;
        this.pharmacistName = b.pharmacistName;
        this.freeText = b.freeText;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (isApproved == null) {
            throw new IllegalArgumentException("isApproved is required (true = approve, false = reject)");
        }
        if (rejectReasonCode != null && (rejectReasonCode < 1 || rejectReasonCode > 5)) {
            throw new IllegalArgumentException("rejectReasonCode must be between 1 and 5");
        }
        if (!isApproved && rejectReasonCode != null && rejectReasonCode != 5
                && freeText != null && !freeText.isEmpty()) {
            throw new IllegalArgumentException(
                    "freeText is only usable when rejectReasonCode is 5 (Shopee rule)");
        }
        if (items != null) {
            for (PrescriptionCheckItem item : items) {
                if (item == null) {
                    throw new IllegalArgumentException("items must not contain null entries");
                }
                item.validate();
            }
        }
    }

    public static final class Builder {

        private String orderSn;
        private Boolean isApproved;
        private Integer rejectReasonCode;
        private List<PrescriptionCheckItem> items;
        private String pharmacistName;
        private String freeText;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        /** Required: approve (true) or reject (false) the prescription. */
        public Builder isApproved(Boolean isApproved) {
            this.isApproved = isApproved;
            return this;
        }

        /**
         * Optional on rejection: 1 Invalid Prescription, 2 Incorrect Dosage,
         * 3 No Prescription, 4 Unclear Image, 5 Free Text.
         */
        public Builder rejectReasonCode(Integer rejectReasonCode) {
            this.rejectReasonCode = rejectReasonCode;
            return this;
        }

        /** Optional: the invalid items that make the prescription get rejected. */
        public Builder items(List<PrescriptionCheckItem> items) {
            this.items = items;
            return this;
        }

        /** Optional: full name of the pharmacist (required for PH and ID). */
        public Builder pharmacistName(String pharmacistName) {
            this.pharmacistName = pharmacistName;
            return this;
        }

        /** Optional: the rejection reason; only usable when rejectReasonCode is 5. */
        public Builder freeText(String freeText) {
            this.freeText = freeText;
            return this;
        }

        public HandlePrescriptionCheckRequest build() {
            HandlePrescriptionCheckRequest request = new HandlePrescriptionCheckRequest(this);
            request.validate();
            return request;
        }
    }
}