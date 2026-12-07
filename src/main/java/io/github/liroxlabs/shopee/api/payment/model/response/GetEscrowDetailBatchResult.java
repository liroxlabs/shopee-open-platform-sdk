package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One element of the {@code response} array of
 * {@code v2.payment.get_escrow_detail_batch}
 * ({@code POST /api/v2/payment/get_escrow_detail_batch}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowDetailBatchResult {

    /** The escrow detail for one order. */
    private GetEscrowDetailResult escrowDetail;
}