package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared order reference of the FirstMile success lists
 * ({@code order_sn} + {@code package_number}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FirstMileOrderRefEntry {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The package number under the order. */
    private String packageNumber;

    public FirstMileOrderRefEntry(String orderSn, String packageNumber) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
    }
}