package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_item_promotion}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemPromotionResult {

    private List<SuccessEntry> successList;

    private List<FailureEntry> failureList;

    /** Promotion info of one item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {

        private Long itemId;

        private List<PromotionEntry> promotion;
    }

    /** One promotion of an item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PromotionEntry {

        /** E.g. "Discount Promotions". */
        private String promotionType;

        private Long promotionId;

        private Long modelId;

        private Long startTime;

        private Long endTime;

        private List<PromotionPriceInfo> promotionPriceInfo;

        /** ongoing / upcoming. */
        private String promotionStaging;

        private PromotionStockInfoV2 promotionStockInfoV2;

        /** One promotion price. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class PromotionPriceInfo {
            private Double promotionPrice;
        }

        /** New promotion stock. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class PromotionStockInfoV2 {
            private SummaryInfo summaryInfo;

            @Getter
            @Setter
            @ToString
            @EqualsAndHashCode
            public static class SummaryInfo {
                private Integer totalReservedStock;
            }
        }
    }

    /** One failed item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {
        private Long itemId;
        private String failedReason;
    }
}