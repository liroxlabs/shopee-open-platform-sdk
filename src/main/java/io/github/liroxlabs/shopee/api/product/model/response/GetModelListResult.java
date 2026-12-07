package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.product.model.common.AdvanceStockEntry;
import io.github.liroxlabs.shopee.api.product.model.common.DimensionEntry;
import io.github.liroxlabs.shopee.api.product.model.common.PreOrderInfo;
import io.github.liroxlabs.shopee.api.product.model.common.StockSummaryInfo;

/**
 * Payload of {@code v2.product.get_model_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetModelListResult {

    /** Variation config of the item. */
    private List<TierVariationEntry> tierVariation;

    /** Model list of the item. */
    private List<ModelEntry> model;

    /** Standardised variation config of the item. */
    private List<StandardiseTierVariationEntry> standardiseTierVariation;

    /** One tier (variation) of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TierVariationEntry {

        private List<TierOptionEntry> optionList;

        /** Variation name. */
        private String name;
    }

    /** One option of a tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TierOptionEntry {

        /** Option name. */
        private String option;

        private TierOptionImage image;

        /** Image of an option. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class TierOptionImage {
            private String imageId;
            private String imageUrl;
        }
    }

    /** One model of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelEntry {

        private List<PriceInfoEntry> priceInfo;

        private Long modelId;

        /** Tier index of this model (one value per tier). */
        private List<Integer> tierIndex;

        private Long promotionId;

        private Boolean hasPromotion;

        private String modelSku;

        /** MODEL_NORMAL or MODEL_UNAVAILABLE. */
        private String modelStatus;

        private PreOrderInfo preOrder;

        private StockInfoV2 stockInfoV2;

        private String gtinCode;

        /** Weight of this model in KG. */
        private String weight;

        private DimensionEntry dimension;

        private Boolean isFulfillmentByShopee;

        private Long sspId;

        private Long csspId;
    }

    /** Price info (multi currency). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceInfoEntry {

        private String currency;

        private Double currentPrice;

        private Double originalPrice;

        private Double inflatedPriceOfOriginalPrice;

        private Double inflatedPriceOfCurrentPrice;

        private Double sipItemPrice;

        /** manual or auto (SIP primary shop). */
        private String sipItemPriceSource;

        private String sipItemPriceCurrency;

        private Double localPrice;

        private Double localPromotionPrice;
    }

    /** Pre-order info. */

    /** New stock info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StockInfoV2 {

        private StockSummaryInfo summaryInfo;

        private List<SellerStockEntry> sellerStock;

        private List<ShopeeStockEntry> shopeeStock;

        private AdvanceStockEntry advanceStock;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SellerStockEntry {
            private String locationId;
            private Integer stock;
            private Boolean ifSaleable;
        }

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ShopeeStockEntry {
            private String locationId;
            /** Documented as string in this API. */
            private String stock;
        }

    }

    /** Package dimension in CM. */

    /** One standardised variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseTierVariationEntry {

        private Long variationId;

        private String variationName;

        private Long variationGroupId;

        private List<StandardiseVariationOptionEntry> variationOptionList;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class StandardiseVariationOptionEntry {
            private Long variationOptionId;
            private String variationOptionName;
            private String imageId;
            private String imageUrl;
        }
    }
}
