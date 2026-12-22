package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the logistics module.

 * <p>Extracted from identical nested definitions: SetMartPackagingInfoRequest, MartPackagingInfoResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackagingDimensionEntry {

    /** Length. */
    private Integer length;

    /** Width. */
    private Integer width;

    /** Height. */
    private Integer height;

    public PackagingDimensionEntry(Integer length, Integer width, Integer height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }
}
