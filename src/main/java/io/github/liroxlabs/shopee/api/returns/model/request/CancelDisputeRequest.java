package io.github.liroxlabs.shopee.api.returns.model.request;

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
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelDisputeRequest {

    /** The serial number of the return/refund request. */
    private String returnSn;

    /** The operator's email address (for operation record keeping). */
    private String email;

    private CancelDisputeRequest(Builder b) {
        this.returnSn = b.returnSn;
        this.email = b.email;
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
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("email is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;
        private String email;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public CancelDisputeRequest build() {
            CancelDisputeRequest request = new CancelDisputeRequest(this);
            request.validate();
            return request;
        }
    }
}