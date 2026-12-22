package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.shop_flash_sale.get_item_criteria}
 * ({@code GET /api/v2/shop_flash_sale/get_item_criteria}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemCriteriaResult {

    /** The criteria details. */
    private List<CriteriaEntry> criteria;

    /** The mapping relationship between criteria and category. */
    private List<PairIdEntry> pairIds;

    /** Categories whose product promotion is prohibited in this region. */
    private List<Long> overlapBlockCategoryIds;

    /** One set of product criteria. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CriteriaEntry {

        private Long criteriaId;

        /** Product rating (0.0-5.0); -1 means no limit. */
        private Double minProductRating;

        /** Likes; -1 means no limit. */
        private Integer minLikes;

        /** Pre-order rule. */
        private Boolean mustNotPreOrder;

        /** Orders in the last 30 days; -1 means no limit. */
        private Integer minOrderTotal;

        /** Days to ship; -1 means no limit. */
        private Integer maxDaysToShip;

        /** Same product cannot join ISFS within N days; -1 means no limit. */
        private Integer minRepetitionDay;

        /** Promo stock; -1 means no limit. */
        private Integer minPromoStock;

        /** Promo stock; -1 means no limit. */
        private Integer maxPromoStock;

        /** Discount limit, 10 means 10%; -1 means no limit. */
        private Long minDiscount;

        /** Discount limit, 100 means 100%; -1 means no limit. */
        private Long maxDiscount;

        /** -1 means no limit; real value = min_discount_price / 100000. */
        private Long minDiscountPrice;

        /** -1 means no limit; real value = max_discount_price / 100000. */
        private Long maxDiscountPrice;

        /** Must be lower than the lowest price in the last 7 days. */
        private Boolean needLowestPrice;
    }

    /** Criteria applied to the given categories. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PairIdEntry {

        private Long criteriaId;

        /** Categories that the shop has items in. */
        private List<CategoryEntry> categoryList;
    }

    /** One category of a criteria pair. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CategoryEntry {

        /** 0 means this is the "All" category. */
        private Long categoryId;

        /** Category name. */
        private String name;

        /** The parent category id; 0 means this category is L1. */
        private Long parentId;
    }
}