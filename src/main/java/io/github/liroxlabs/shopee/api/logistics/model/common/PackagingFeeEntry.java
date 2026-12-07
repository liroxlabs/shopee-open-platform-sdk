package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the logistics module.

 * <p>Extracted from identical nested definitions: SetMartPackagingInfoRequest, MartPackagingInfoResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackagingFeeEntry {

    /** Packaging fee value. */
    private Double value;

    public PackagingFeeEntry() {
    }

    public PackagingFeeEntry(Double value) {
        this.value = value;
    }
}
