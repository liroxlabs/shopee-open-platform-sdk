package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.add_model}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddModelResult {

    private List<AddedModelEntry> model;

    /** One created model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddedModelEntry {

        /** Tier index of the model. */
        private List<Integer> tierIndex;

        /** ID of the created model. */
        private Long modelId;

        /** Seller SKU of this model. */
        private String modelSku;

        private List<AddedModelPriceEntry> priceInfo;

        private List<AddedModelStockEntry> sellerStock;

        /** Weight of this model in KG. */
        private Double weight;

        private AddedModelDimensionEntry dimension;
    }

    /** Price info of a created model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddedModelPriceEntry {
        private Double originalPrice;
    }

    /** New stock info of a created model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddedModelStockEntry {
        private String locationId;
        private Integer stock;
    }

    /** Dimension of a created model (CM). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddedModelDimensionEntry {
        private Integer packageHeight;
        private Integer packageLength;
        private Integer packageWidth;
    }
}