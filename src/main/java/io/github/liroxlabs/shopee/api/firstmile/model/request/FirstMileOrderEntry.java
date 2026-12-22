package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared order entry of the FirstMile order list requests (bind /
 * unbind / generate-and-bind / courier-delivery bind).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FirstMileOrderEntry {

    /** Shopee's unique identifier for an order. Required. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order; pass an
     * empty string when there is no package number (optional on some
     * endpoints).
     */
    private String packageNumber;

    public FirstMileOrderEntry(String orderSn, String packageNumber) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
    }
}