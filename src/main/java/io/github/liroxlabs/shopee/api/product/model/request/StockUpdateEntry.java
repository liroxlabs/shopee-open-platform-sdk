package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code stock_list} of {@code v2.product.update_stock}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockUpdateEntry {

    /** Required: id of the model (0 for a no-model item). */
    private Long modelId;

    /** Required: the new seller stock per location. */
    private List<SellerStockEntry> sellerStock;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (modelId == null || modelId < 0) {
            throw new IllegalArgumentException("modelId is required (0 for no-model item)");
        }
        if (sellerStock == null || sellerStock.isEmpty()) {
            throw new IllegalArgumentException("sellerStock must not be empty");
        }
        for (SellerStockEntry entry : sellerStock) {
            if (entry == null) {
                throw new IllegalArgumentException("sellerStock must not contain null entries");
            }
            entry.validate();
        }
    }
}