package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.accept_offer}
 * ({@code POST /api/v2/returns/accept_offer}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AcceptOfferRequest {

    /** The serial number of the return. */
    private String returnSn;

    private AcceptOfferRequest(Builder b) {
        this.returnSn = b.returnSn;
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
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public AcceptOfferRequest build() {
            AcceptOfferRequest request = new AcceptOfferRequest(this);
            request.validate();
            return request;
        }
    }
}