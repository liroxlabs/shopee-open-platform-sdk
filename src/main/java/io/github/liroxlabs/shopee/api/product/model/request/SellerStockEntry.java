package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code seller_stock} list of a {@code stock_list} entry in
 * {@code v2.product.update_stock}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerStockEntry {

    /**
     * Location id (from {@code v2.shop.get_warehouse_detail}). Optional when
     * the seller has no warehouse.
     */
    private String locationId;

    /** Required: new stock quantity. */
    private Long stock;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("stock is required and must be >= 0");
        }
    }
}