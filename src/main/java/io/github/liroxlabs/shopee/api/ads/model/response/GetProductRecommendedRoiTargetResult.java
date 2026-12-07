package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_product_recommended_roi_target}: the three
 * recommended ROI target bands for a product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductRecommendedRoiTargetResult {

    /** Lower bound recommendation. */
    private RoiTargetEntry lowerBound;

    /** Mid-level recommendation. */
    private RoiTargetEntry exact;

    /** Upper bound recommendation. */
    private RoiTargetEntry upperBound;

    /** One ROI target recommendation band. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class RoiTargetEntry {

        /** The ROI target value. */
        private Double value;

        /** Competitiveness over similar ads. */
        private Integer percentile;
    }
}