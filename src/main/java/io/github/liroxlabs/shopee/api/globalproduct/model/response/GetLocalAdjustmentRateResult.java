package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_local_adjustment_rate}: the
 * multiplier used to adjust the cross-border original price to local
 * price.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLocalAdjustmentRateResult {

    /** Local price adjustment rate. */
    private Float localAdjustmentRate;
}