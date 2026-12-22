package io.github.liroxlabs.shopee.api.product.model.response;

import io.github.liroxlabs.shopee.api.product.model.common.DimensionLimit;
import io.github.liroxlabs.shopee.api.product.model.common.WeightLimit;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_limit}: all publish/update limits of
 * a category (price, stock, lengths, DTS, weight/dimension, size chart, GTIN).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemLimitResult {

    private MinMaxFloat priceLimit;
    private MinMaxLong wholesalePriceThresholdPercentage;
    private MinMaxLong stockLimit;
    private MinMaxLong itemNameLengthLimit;
    private MinMaxLong itemImageCountLimit;
    private MinMaxLong itemDescriptionLengthLimit;
    private MinMaxLong tierVariationNameLengthLimit;
    private MinMaxLong tierVariationOptionLengthLimit;
    private MaxOnly itemCountLimit;
    private ExtendedDescriptionLimit extendedDescriptionLimit;
    private DtsLimit dtsLimit;
    private WeightLimit weightLimit;
    private DimensionLimit dimensionLimit;
    private SizeChartLimit sizeChartLimit;

    /** A {min_limit, max_limit} pair with float bounds. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MinMaxFloat {
        private Double minLimit;
        private Double maxLimit;
    }

    /** A {min_limit, max_limit} pair with long bounds. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MinMaxLong {
        private Long minLimit;
        private Long maxLimit;
    }

    /** A {max_limit} only pair. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MaxOnly {
        private Long maxLimit;
    }

    /** Limits of the extended (rich) description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ExtendedDescriptionLimit {
        private Integer descriptionTextLengthMin;
        private Integer descriptionTextLengthMax;
        private Integer descriptionImageNumMin;
        private Integer descriptionImageNumMax;
        private Integer descriptionImageWidthMin;
        private Integer descriptionImageHeightMin;
        private Float descriptionImageAspectRatioMin;
        private Float descriptionImageAspectRatioMax;
    }

    /** Days-to-ship limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DtsLimit {
        private MinMaxInt daysToShipLimit;
        private Integer nonPreOrderDaysToShip;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class MinMaxInt {
            private Integer minLimit;
            private Integer maxLimit;
        }
    }

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartLimit {
        private Boolean sizeChartMandatory;
        private Boolean supportImageSizeChart;
        private Boolean supportTemplateSizeChart;
    }
}
