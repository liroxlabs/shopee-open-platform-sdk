package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One global model setting ({@code global_model} element) shared by
 * {@code add_global_model} and {@code init_tier_variation}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GlobalModelEntry {

    /**
     * Sku of global model (no more than 100 characters, required).
     */
    private String globalModelSku;

    /** Tier index of global model (index starts from 0). */
    private List<Integer> tierIndex;

    /** Seller stock list. */
    private List<SellerStockEntry> sellerStock;

    /** Original price of global model. */
    private Float originalPrice;

    /** Weight of this global model in KG. */
    private Float weight;

    /** Dimension of this global model. */
    private DimensionEntry dimension;

    /** Pre-order information of this global model. */
    private PreOrderEntry preOrder;

}
