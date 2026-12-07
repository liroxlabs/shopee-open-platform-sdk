package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Shared response of {@code v2.returns.confirm},
 * {@code v2.returns.offer} and {@code v2.returns.accept_offer}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReturnSnResult {

    /** The serial number of the return. */
    private String returnSn;
}