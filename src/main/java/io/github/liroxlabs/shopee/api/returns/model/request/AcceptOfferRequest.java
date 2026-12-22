package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.accept_offer}
 * ({@code POST /api/v2/returns/accept_offer}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AcceptOfferRequest {

    /** The serial number of the return. */
    private String returnSn;

    private AcceptOfferRequest(String returnSn) {
        this.returnSn = returnSn;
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
    }
}