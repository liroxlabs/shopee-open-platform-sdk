package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared per-order result entry of the FirstMile bind / unbind
 * {@code order_list} responses: on success the {@code fail_*} fields are
 * absent, on failure they carry the error.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FirstMileOrderResultEntry {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The package number under the order. */
    private String packageNumber;

    /** The error type when this order failed. */
    private String failError;

    /** The error details when this order failed. */
    private String failMessage;

    public FirstMileOrderResultEntry(String orderSn, String packageNumber,
                                     String failError, String failMessage) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
        this.failError = failError;
        this.failMessage = failMessage;
    }
}