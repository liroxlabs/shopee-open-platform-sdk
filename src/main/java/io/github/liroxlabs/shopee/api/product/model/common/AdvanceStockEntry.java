package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: GetItemBaseInfoResult, GetModelListResult (nested in StockInfoV2).
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AdvanceStockEntry {

    /** Sellable advance (pre-order) stock. */
    private Integer sellableAdvanceStock;

    /** In-transit advance (pre-order) stock. */
    private Integer inTransitAdvanceStock;

}
