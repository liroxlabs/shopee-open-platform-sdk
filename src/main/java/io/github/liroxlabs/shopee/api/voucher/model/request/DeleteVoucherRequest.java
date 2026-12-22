package io.github.liroxlabs.shopee.api.voucher.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.voucher.delete_voucher}
 * ({@code POST /api/v2/voucher/delete_voucher}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteVoucherRequest {

    /** The unique identifier of the voucher to delete. */
    private Long voucherId;

    private DeleteVoucherRequest(Long voucherId) {
        this.voucherId = voucherId;
        validate();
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
}