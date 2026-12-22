package io.github.liroxlabs.shopee.api.logistics.model.response;

import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingDimensionEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingFeeEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_mart_packaging_info} and
 * {@code v2.logistics.set_mart_packaging_info}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MartPackagingInfoResult {

    /** Whether the packaging fee configuration is enabled. */
    private Boolean enable;

    /** The packaging dimension (only when enable = true). */
    private PackagingDimensionEntry dimension;

    /** The packaging fee (only when enable = true). */
    private PackagingFeeEntry packagingFee;

    /** The packaging dimension in centimeters. */

    /** The packaging fee in the local currency. */
}
