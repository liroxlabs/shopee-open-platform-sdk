package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: GetItemLimitResult, GetKitItemLimitResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DimensionLimit {

    /** Whether dimension is mandatory. */
    private Boolean dimensionMandatory;

    public DimensionLimit() {
    }
}
