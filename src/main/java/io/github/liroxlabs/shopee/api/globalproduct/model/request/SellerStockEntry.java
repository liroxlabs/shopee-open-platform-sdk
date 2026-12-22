package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One seller stock location ({@code seller_stock} element) shared by
 * {@code add_global_item}, {@code add_global_model},
 * {@code init_tier_variation} and {@code update_stock}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SellerStockEntry {

    /** Location id of stock (e.g. "CNZ"). */
    private String locationId;

    /** Stock quantity. */
    private Integer stock;

    public SellerStockEntry(String locationId, Integer stock) {
        this.locationId = locationId;
        this.stock = stock;
    }
}