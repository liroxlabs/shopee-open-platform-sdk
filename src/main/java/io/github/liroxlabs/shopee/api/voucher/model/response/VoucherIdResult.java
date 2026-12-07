package io.github.liroxlabs.shopee.api.voucher.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of the voucher write endpoints
 * ({@code add_voucher}, {@code update_voucher}, {@code delete_voucher},
 * {@code end_voucher}): the id of the affected voucher.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VoucherIdResult {

    /** The unique identifier of the affected voucher. */
    private Long voucherId;
}