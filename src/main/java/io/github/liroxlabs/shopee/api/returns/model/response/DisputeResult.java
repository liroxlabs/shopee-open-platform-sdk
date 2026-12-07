package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.dispute}
 * ({@code POST /api/v2/returns/dispute}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DisputeResult {

    /** The serial number of the return. */
    private String returnSn;

    /** The result message (e.g. "dispute return success"). */
    private String msg;
}