package io.github.liroxlabs.shopee.api.voucher.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.voucher.delete_voucher}
 * ({@code POST /api/v2/voucher/delete_voucher}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteVoucherRequest {

    /** The unique identifier of the voucher to delete. */
    private Long voucherId;

    private DeleteVoucherRequest(Builder b) {
        this.voucherId = b.voucherId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the voucher id is missing
     */
    public void validate() {
        if (voucherId == null) {
            throw new IllegalArgumentException("voucherId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long voucherId;

        public Builder voucherId(Long voucherId) {
            this.voucherId = voucherId;
            return this;
        }

        public DeleteVoucherRequest build() {
            DeleteVoucherRequest request = new DeleteVoucherRequest(this);
            request.validate();
            return request;
        }
    }
}