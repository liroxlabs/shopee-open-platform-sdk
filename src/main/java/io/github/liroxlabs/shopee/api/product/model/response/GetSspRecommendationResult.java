package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_ssp_recommendation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSspRecommendationResult {

    /** Items eligible for automatic SSP enrollment. */
    private List<SspRecommendItemEntry> autoEnrollItems;

    /** Items that may be eligible for SSP enrollment. */
    private List<SspRecommendItemEntry> possibleToBeEnrollItems;

    /**
     * Automatic enrollment end time (Unix seconds); meaningful for
     * automatic-enrollment items only.
     */
    private Integer autoEnrollTime;

    /** One recommended item/SSP pair. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspRecommendItemEntry {

        private Long itemId;

        private Long sspId;

        private ModelCsspRecommendEntry modelCssp;
    }

    /** Recommended model/CSSP mapping of an item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelCsspRecommendEntry {
        private Long modelId;
        private Long csspId;
        private Long sspId;
    }
}