package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.cancel_dispute}
 * ({@code POST /api/v2/returns/cancel_dispute}).
 *
 * <p>Sellers can only cancel compensation disputes.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelDisputeRequest {

    /** The serial number of the return/refund request. */
    private String returnSn;

    /** The operator's email address (for operation record keeping). */
    private String email;

    private CancelDisputeRequest(String returnSn, String email) {
        this.returnSn = returnSn;
        this.email = email;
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
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("email is required");
        }
    }
}