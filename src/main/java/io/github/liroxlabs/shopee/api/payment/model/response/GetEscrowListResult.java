package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.payment.get_escrow_list}
 * ({@code GET /api/v2/payment/get_escrow_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowListResult {

    /** Whether the escrow list spans more than one page. */
    private Boolean more;

    /** The list of escrow orders. */
    private List<EscrowListEntry> escrowList;

    /** One escrow order entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class EscrowListEntry {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The settlement amount. */
        private Double payoutAmount;

        /** The escrow release time (timestamp). */
        private Long escrowReleaseTime;
    }
}