package io.github.liroxlabs.shopee.api.discount.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.discount.get_discount}
 * ({@code GET /api/v2/discount/get_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDiscountResult {

    /** The status of the discount promotion. */
    private String status;

    /** Title of the discount. */
    private String discountName;

    private Long discountId;

    private Long startTime;

    private Long endTime;

    /** The items selected in this discount. */
    private List<DiscountItemEntry> itemList;

    /** Whether the item list is more than one page. */
    private Boolean more;

    /** One item of the discount. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DiscountItemEntry {

        private Long itemId;

        /** Name of the item in local language. */
        private String itemName;

        /** The current stock quantity of the item. */
        private Integer normalStock;

        /** The reserved stock of the item. */
        private Integer itemPromotionStock;

        /** 0 when the item has variation. */
        private Double itemOriginalPrice;

        /** 0 when the item has variation. */
        private Double itemPromotionPrice;

        /** The original price after tax (taxable shops only). */
        private Double itemInflatedPriceOfOriginalPrice;

        /** The discount price after tax (taxable shops only). */
        private Double itemInflatedPriceOfPromotionPrice;

        /** Local Price = CB Original Price × Local Adjustment Rate. */
        private Double itemLocalPrice;

        /** Local Discount Price = Local Price × Discount Rate. */
        private Double itemLocalPromotionPrice;

        /** The local price after tax (taxable shops only). */
        private Double itemLocalPriceInflated;

        /** The local discount price after tax (taxable shops only). */
        private Double itemLocalPromotionPriceInflated;

        /** The models of an item with variation. */
        private List<DiscountModelEntry> modelList;

        /** The max number of this product in the promotion price. */
        private Integer purchaseLimit;
    }

    /** One model of an item with variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DiscountModelEntry {

        private Long modelId;

        private String modelName;

        private Integer modelNormalStock;

        private Integer modelPromotionStock;

        private Double modelOriginalPrice;

        private Double modelPromotionPrice;

        private Double modelInflatedPriceOfOriginalPrice;

        private Double modelInflatedPriceOfPromotionPrice;

        private Double modelLocalPrice;

        private Double modelLocalPromotionPrice;

        private Double modelLocalPriceInflated;

        private Double modelLocalPromotionPriceInflated;
    }
}