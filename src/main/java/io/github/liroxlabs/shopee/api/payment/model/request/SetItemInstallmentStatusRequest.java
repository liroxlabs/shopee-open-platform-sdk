package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.set_item_installment_status}
 * ({@code POST /api/v2/payment/set_item_installment_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetItemInstallmentStatusRequest {

    /** Max item ids per request. */
    public static final int MAX_ITEM_COUNT = 100;

    /** The id array of the items (max 100). */
    private List<Long> itemIdList;

    /**
     * The staged tenures. TH must be [3,6,10], TW tenures must be in
     * [3,6,12,24]; an empty list means installment is closed for the
     * item.
     */
    private List<Integer> tenureList;

    /** Only applicable and required for local AR sellers. */
    private Boolean participatePlanAhora;

    private SetItemInstallmentStatusRequest(Builder b) {
        this.itemIdList = b.itemIdList;
        this.tenureList = b.tenureList;
        this.participatePlanAhora = b.participatePlanAhora;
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
        if (itemIdList == null || itemIdList.isEmpty()) {
            throw new IllegalArgumentException("itemIdList is required");
        }
        if (itemIdList.size() > MAX_ITEM_COUNT) {
            throw new IllegalArgumentException(
                    "itemIdList supports at most " + MAX_ITEM_COUNT + " entries");
        }
        if (tenureList == null) {
            throw new IllegalArgumentException("tenureList is required (use an empty list to close)");
        }
        if (participatePlanAhora == null) {
            throw new IllegalArgumentException("participatePlanAhora is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<Long> itemIdList;
        private List<Integer> tenureList;
        private Boolean participatePlanAhora;

        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder tenureList(List<Integer> tenureList) {
            this.tenureList = tenureList;
            return this;
        }

        public Builder participatePlanAhora(Boolean participatePlanAhora) {
            this.participatePlanAhora = participatePlanAhora;
            return this;
        }

        public SetItemInstallmentStatusRequest build() {
            SetItemInstallmentStatusRequest request =
                    new SetItemInstallmentStatusRequest(this);
            request.validate();
            return request;
        }
    }
}