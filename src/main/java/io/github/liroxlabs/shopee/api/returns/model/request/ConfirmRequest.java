package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.confirm}
 * ({@code POST /api/v2/returns/confirm}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ConfirmRequest {

    /** The serial number of the return. */
    private String returnSn;

    private ConfirmRequest(Builder b) {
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

        public ConfirmRequest build() {
            ConfirmRequest request = new ConfirmRequest(this);
            request.validate();
            return request;
        }
    }
}