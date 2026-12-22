package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.offer}
 * ({@code POST /api/v2/returns/offer}).
 */
@Builder(builderClassName = "Builder")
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

    private OfferRequest(String returnSn, String proposedSolution, Double proposedAdjustedRefundAmount) {
        this.returnSn = returnSn;
        this.proposedSolution = proposedSolution;
        this.proposedAdjustedRefundAmount = proposedAdjustedRefundAmount;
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
}