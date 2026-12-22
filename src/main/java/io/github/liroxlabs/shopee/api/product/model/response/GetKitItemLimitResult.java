package io.github.liroxlabs.shopee.api.product.model.response;

import io.github.liroxlabs.shopee.api.product.model.common.DimensionLimit;
import io.github.liroxlabs.shopee.api.product.model.common.WeightLimit;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_kit_item_limit}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetKitItemLimitResult {

    private PriceLimit priceLimit;

    private LongLimit itemNameLengthLimit;

    private LongLimit itemImageCountLimit;

    private DescriptionLimit descriptionLimit;

    private IntLimit tierVariationNameLengthLimit;

    private IntLimit tierVariationOptionLengthLimit;

    private WeightLimit weightLimit;

    private DimensionLimit dimensionLimit;

    private DtsLimit dtsLimit;

    private IntLimit componentCountLimitOfSingleModel;

    /** Float min/max limit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceLimit {
        private Double minLimit;
        private Double maxLimit;
    }

    /** Long min/max limit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LongLimit {
        private Long minLimit;
        private Long maxLimit;
    }

    /** Int min/max limit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class IntLimit {
        private Integer minLimit;
        private Integer maxLimit;
    }

    /** Description limits. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionLimit {

        private Long descriptionLengthMin;

        private Long descriptionLengthMax;

        private Long descriptionTextLengthMin;

        private Long descriptionTextLengthMax;

        private Long descriptionImageNumMin;

        private Long descriptionImageNumMax;

        private Long descriptionImageWidthMin;

        private Long descriptionImageHeightMin;

        private Double descriptionImageAspectRatioMin;

        private Double descriptionImageAspectRatioMax;
    }

    /** Weight limit. */

    /** Dimension limit. */

    /** DTS limit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DtsLimit {

        private Integer nonPreOrderDaysToShip;

        private Boolean supportPreOrder;

        private IntLimit daysToShipLimit;
    }
}
