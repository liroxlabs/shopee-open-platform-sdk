package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.offer}
 * ({@code POST /api/v2/returns/offer}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OfferRequest {

    /** The serial number of the return. */
    private String returnSn;

    /** The new solution to be offered (Data Definition - ReturnSolution). */
    private String proposedSolution;

    /** The new refund amount to be offered. */
    private Double proposedAdjustedRefundAmount;

    private OfferRequest(Builder b) {
        this.returnSn = b.returnSn;
        this.proposedSolution = b.proposedSolution;
        this.proposedAdjustedRefundAmount = b.proposedAdjustedRefundAmount;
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
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
        if (proposedSolution == null || proposedSolution.isEmpty()) {
            throw new IllegalArgumentException("proposedSolution is required");
        }
        if (proposedAdjustedRefundAmount == null
                || proposedAdjustedRefundAmount < 0) {
            throw new IllegalArgumentException(
                    "proposedAdjustedRefundAmount must be >= 0");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;
        private String proposedSolution;
        private Double proposedAdjustedRefundAmount;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public Builder proposedSolution(String proposedSolution) {
            this.proposedSolution = proposedSolution;
            return this;
        }

        public Builder proposedAdjustedRefundAmount(
                Double proposedAdjustedRefundAmount) {
            this.proposedAdjustedRefundAmount = proposedAdjustedRefundAmount;
            return this;
        }

        public OfferRequest build() {
            OfferRequest request = new OfferRequest(this);
            request.validate();
            return request;
        }
    }
}