package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.init_tier_variation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitTierVariationResult {

    private Long itemId;

    private List<TierVariationResultEntry> tierVariation;

    private List<ModelResultEntry> model;

    /** One variation of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TierVariationResultEntry {

        private String name;

        private List<TierVariationResultOption> optionList;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class TierVariationResultOption {
            private String option;

            @Getter
            @Setter
            @ToString
            @EqualsAndHashCode
            public static class OptionImage {
                private String imageId;
                private String imageUrl;
            }

            private OptionImage image;
        }
    }

    /** One model of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelResultEntry {

        private List<Integer> tierIndex;

        private Long modelId;

        private String modelSku;

        private List<ModelPriceResultEntry> priceInfo;

        private List<ModelStockResultEntry> sellerStock;

        private Double weight;

        private ModelDimensionResultEntry dimension;

        private Long sspId;

        private Long csspId;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelPriceResultEntry {
            private Double originalPrice;
        }

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelStockResultEntry {
            private String locationId;
            private Integer stock;
        }

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelDimensionResultEntry {
            private Integer packageHeight;
            private Integer packageLength;
            private Integer packageWidth;
        }
    }
}