package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_global_item_limit}: the
 * publish limits of a category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemLimitResult {

    /** Global item price limits. */
    private PriceLimitEntry priceLimit;

    /** Global item stock limits. */
    private StockLimitEntry stockLimit;

    /** Name length limits. */
    private RangeEntry globalItemNameLengthLimit;

    /** Image count limits. */
    private RangeEntry globalItemImageCountLimit;

    /** Description length limits. */
    private RangeEntry globalItemDescriptionLengthLimit;

    /** Tier variation name length limits. */
    private RangeEntry tierVariationNameLengthLimit;

    /** Tier variation option length limits. */
    private RangeEntry tierVariationOptionLengthLimit;

    /**
     * Length ratio of Chinese characters to English characters in
     * parameter verification.
     */
    private Float textLengthMultiplier;

    /** Extended description limits. */
    private ExtendedDescriptionLimitEntry extendedDescriptionLimit;

    /** Pre-order (DTS) limits. */
    private DtsLimitEntry dtsLimit;

    /** Weight limits. */
    private WeightLimitEntry weightLimit;

    /** Dimension limits. */
    private DimensionLimitEntry dimensionLimit;

    /** Size chart limits. */
    private SizeChartLimitEntry sizeChartLimit;

    /** A min/max range. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RangeEntry {

        /** Min limit. */
        private Long minLimit;

        /** Max limit. */
        private Long maxLimit;

        public RangeEntry() {
        }
    }

    /** Price limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceLimitEntry {

        /** Global item price min limit. */
        private Float minLimit;

        /** Global item price max limit. */
        private Float maxLimit;

        public PriceLimitEntry() {
        }
    }

    /** Stock limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StockLimitEntry {

        /** Global item stock min limit. */
        private Long minLimit;

        /** Global item stock max limit. */
        private Long maxLimit;

        public StockLimitEntry() {
        }
    }

    /** Extended description limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ExtendedDescriptionLimitEntry {

        /** Min length of the text part. */
        private Integer descriptionTextLengthMin;

        /** Max length of the text part. */
        private Integer descriptionTextLengthMax;

        /** Min image count. */
        private Integer descriptionImageNumMin;

        /** Max image count. */
        private Integer descriptionImageNumMax;

        /** Min image width. */
        private Integer descriptionImageWidthMin;

        /** Min image height. */
        private Integer descriptionImageHeightMin;

        /** Min image aspect ratio (width / height). */
        private Float descriptionImageAspectRatioMin;

        /** Max image aspect ratio (width / height). */
        private Float descriptionImageAspectRatioMax;

        public ExtendedDescriptionLimitEntry() {
        }
    }

    /** DTS (pre-order) limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DtsLimitEntry {

        /** Allowed limit scopes for pre-order. */
        private List<RangeEntry> daysToShipRangeList;

        public DtsLimitEntry() {
        }
    }

    /** Weight limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WeightLimitEntry {

        /** Whether weight is mandatory. */
        private Boolean weightMandatory;

        public WeightLimitEntry() {
        }
    }

    /** Dimension limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DimensionLimitEntry {

        /** Whether dimension is mandatory for the category. */
        private Boolean dimensionMandatory;

        public DimensionLimitEntry() {
        }
    }

    /** Size chart limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartLimitEntry {

        /** Whether size chart is mandatory. */
        private Boolean sizeChartMandatory;

        /** Whether the image size chart is supported. */
        private Boolean supportImageSizeChart;

        /** Whether the template size chart is supported. */
        private Boolean supportTemplateSizeChart;

        public SizeChartLimitEntry() {
        }
    }
}