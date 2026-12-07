package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;

/**
 * Result of {@code v2.global_product.get_global_model_list}: the tier
 * variations and global models of a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalModelListResult {

    /** Tier variation information of the global item. */
    private List<TierVariationEntry> tierVariation;

    /** Global models. */
    private List<GlobalModelEntry> globalModel;

    /** Standardise tier variation information. */
    private List<StandardiseTierVariationEntry> standardiseTierVariation;

    /** One tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TierVariationEntry {

        /** Tier name. */
        private String name;

        /** Option list of the tier. */
        private List<TierOptionEntry> optionList;

        public TierVariationEntry() {
        }

        /** One tier option. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class TierOptionEntry {

            /** Tier option. */
            private String option;

            /** Image information of the option. */
            private OptionImageEntry image;

            public TierOptionEntry() {
            }
        }

        /** Image of a tier option. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class OptionImageEntry {

            /** Image url. */
            private String imageUrl;

            /** Id of image. */
            private String imageId;

            public OptionImageEntry() {
            }
        }
    }

    /** One global model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class GlobalModelEntry {

        /** Id of global model. */
        private Long globalModelId;

        /** Sku of global model. */
        private String globalModelSku;

        /** Price info of global model. */
        private ModelPriceInfoEntry priceInfo;

        /** Stock info of global model. */
        private List<ModelStockInfoEntry> stockInfo;

        /** Tier index of global model. */
        private List<Integer> tierIndex;

        /** Weight of this global model in KG. */
        private String weight;

        /** Dimension of this global model (CM). */
        private DimensionEntry dimension;

        /** Preorder information of this global model. */
        private PreOrderEntry preOrder;

        /** Whether it is a FBS model. */
        private Boolean isFulfillmentByShopee;

        public GlobalModelEntry() {
        }

        /** Price info of a model. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelPriceInfoEntry {

            /** Original price of global model. */
            private Float originalPrice;

            public ModelPriceInfoEntry() {
            }
        }

        /** Stock info of a model. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelStockInfoEntry {

            /** Stock type: 1 = WMS on hand, 2 = seller on hand. */
            private Integer stockType;

            /** Stock location id. */
            private String stockLocationId;

            /** Current stock. */
            private Integer currentStock;

            /** Normal stock. */
            private Integer normalStock;

            /** Reserved stock. */
            private Integer reservedStock;

            public ModelStockInfoEntry() {
            }
        }

        /** Dimension of a model (CM). */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class DimensionEntry {

            /** Package height in CM. */
            private Integer packageHeight;

            /** Package length in CM. */
            private Integer packageLength;

            /** Package width in CM. */
            private Integer packageWidth;

            public DimensionEntry() {
            }
        }

        /** Preorder info of a model. */
    }

    /** One standardise tier variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseTierVariationEntry {

        /** Variation ID. */
        private Integer variationId;

        /** Variation name. */
        private String variationName;

        /** Variation group ID. */
        private Integer variationGroupId;

        /** Variation option list. */
        private List<StandardiseOptionEntry> variationOptionList;

        public StandardiseTierVariationEntry() {
        }

        /** One standardise option. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class StandardiseOptionEntry {

            /** Option ID. */
            private Integer variationOptionId;

            /** Option name. */
            private String variationOptionName;

            /** Image id. */
            private String imageId;

            /** Image url. */
            private String imageUrl;

            public StandardiseOptionEntry() {
            }
        }
    }
}
