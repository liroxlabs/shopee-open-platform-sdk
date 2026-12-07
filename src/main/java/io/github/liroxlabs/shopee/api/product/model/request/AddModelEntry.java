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
 * One entry of the {@code model_list} of {@code v2.product.add_model}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddModelEntry {

    /** Required: tier index of the model (one value per tier). */
    private List<Integer> tierIndex;

    /** Required: original price. */
    private Double originalPrice;

    /** Required: seller SKU (length &lt;= 100). */
    private String modelSku;

    /** New stock info; location id may be omitted when the seller has no warehouse. */
    private List<AddModelStockEntry> sellerStock;

    /** Optional: GTIN code (8-14 digits). */
    private String gtinCode;

    /** Optional: weight of this model in KG. */
    private Double weight;

    /** Optional: dimension of this model. */
    private ModelDimensionEntry dimension;

    /** Optional: pre-order information of this model. */
    private ModelPreOrderEntry preOrder;

    /** Optional: SSP id to associate (must be &gt; 0 when provided). */
    private Long sspId;

    /** Optional: CSSP id to associate (must be &gt; 0 when provided). */
    private Long csspId;

    /** Optional: BCRS container settings. */
    private BcrsSettingEntry bcrsSetting;

    /** One seller stock entry of a new model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AddModelStockEntry {

        /** Location id (omit when the seller has no warehouse). */
        private String locationId;

        /** Required: stock. */
        private Integer stock;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (tierIndex == null || tierIndex.isEmpty()) {
            throw new IllegalArgumentException("tierIndex is required");
        }
        if (originalPrice == null || originalPrice <= 0) {
            throw new IllegalArgumentException("originalPrice is required and must be > 0");
        }
        if (modelSku == null || modelSku.isEmpty() || modelSku.length() > 100) {
            throw new IllegalArgumentException("modelSku is required (length <= 100)");
        }
        if (gtinCode != null && !gtinCode.matches("\\d{8,14}")) {
            throw new IllegalArgumentException("gtinCode must contain 8-14 digits");
        }
        if (sellerStock != null) {
            for (AddModelStockEntry stock : sellerStock) {
                if (stock == null) {
                    throw new IllegalArgumentException("sellerStock must not contain null entries");
                }
                if (stock.getStock() == null || stock.getStock() < 0) {
                    throw new IllegalArgumentException("sellerStock.stock must be >= 0");
                }
            }
        }
        if (sspId != null && sspId <= 0) {
            throw new IllegalArgumentException("sspId must be > 0 when provided");
        }
        if (csspId != null && csspId <= 0) {
            throw new IllegalArgumentException("csspId must be > 0 when provided");
        }
    }
}