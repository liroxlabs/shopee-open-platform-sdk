package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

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
@Builder(builderClassName = "Builder")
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

    private HandlePrescriptionCheckRequest(
            final String orderSn,
            final Boolean isApproved,
            final Integer rejectReasonCode,
            final List<PrescriptionCheckItem> items,
            final String pharmacistName,
            final String freeText) {
        this.orderSn = orderSn;
        this.isApproved = isApproved;
        this.rejectReasonCode = rejectReasonCode;
        this.items = items;
        this.pharmacistName = pharmacistName;
        this.freeText = freeText;
        validate();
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
}