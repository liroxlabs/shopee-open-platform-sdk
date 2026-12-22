package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_direct_shop_recommended_price}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDirectShopRecommendedPriceResult {

    private List<DirectItemPrice> directItemPrice;

    /** Recommended prices of one direct shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DirectItemPrice {

        /** Id of the direct shop. */
        private Long shopId;

        /** Region of the direct shop. */
        private String region;

        private Double hiddenPrice;

        private List<ModelPrice> itemModelPriceList;

        /** Recommended price of one model. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ModelPrice {
            private Long modelId;
            private List<Long> tierIndex;
            private Double price;
        }
    }
}