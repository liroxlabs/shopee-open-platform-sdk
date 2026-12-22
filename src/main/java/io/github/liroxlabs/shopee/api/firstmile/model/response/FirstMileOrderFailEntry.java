package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared failed order entry of the FirstMile fail lists
 * ({@code order_sn}, {@code package_number}, {@code fail_error},
 * {@code fail_message}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FirstMileOrderFailEntry {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The package number under the order. */
    private String packageNumber;

    /** The error type when this order failed. */
    private String failError;

    /** The error details when this order failed. */
    private String failMessage;

    public FirstMileOrderFailEntry(String orderSn, String packageNumber,
                                   String failError, String failMessage) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
        this.failError = failError;
        this.failMessage = failMessage;
    }
}