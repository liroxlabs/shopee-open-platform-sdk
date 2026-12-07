package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.cancel_dispute}
 * ({@code POST /api/v2/returns/cancel_dispute}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelDisputeResult {

    /** The serial number of the return/refund request. */
    private String returnSn;

    /** Whether the cancel dispute operation succeeded (e.g. SUCCESS). */
    private String message;
}