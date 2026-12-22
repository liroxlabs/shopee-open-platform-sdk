package io.github.liroxlabs.shopee.api.globalproduct.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the globalproduct module.

 * <p>Extracted from identical nested definitions: PreOrderEntry (request), GetGlobalItemInfoResult, GetGlobalModelListResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PreOrderEntry {

    /** Days to ship for pre-order items. */
    private Integer daysToShip;

    public PreOrderEntry(Integer daysToShip) {

        this.daysToShip = daysToShip;

    }
}
