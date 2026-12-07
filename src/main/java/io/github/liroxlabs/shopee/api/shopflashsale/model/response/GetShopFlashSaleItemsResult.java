package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_flash_sale.get_shop_flash_sale_items}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale_items}).
 *
 * <p>Items with variation expose their per-model rows in
 * {@link #models}; items without variation expose item-level rows in
 * {@link #itemInfo}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleItemsResult {

    /** The total number of items in the flash sale. */
    private Long totalCount;

    /** Model rows (items with variation). */
    private List<ModelEntry> models;

    /** Item rows (items without variation). */
    private List<ItemInfoEntry> itemInfo;

    /** One model of an item with variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelEntry {

        private Long itemId;

        private Long modelId;

        private String modelName;

        /** 0: disabled, 1: enabled, 2: deleted, 4: system_rejected, ... */
        private Integer status;

        private Double originalPrice;

        /** Promotion price without tax. */
        private Double inputPromotionPrice;

        /** Promotion price with tax. */
        private Double promotionPriceWithTax;

        /** 0 means no limit. */
        private Long purchaseLimit;

        private Long campaignStock;

        /** Active inventory. */
        private Long stock;

        /** Shown when the status is 4 or 5. */
        private String rejectReason;

        private UnqualifiedConditionEntry unqualifiedConditions;
    }

    /** One item without variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemInfoEntry {

        private Long itemId;

        private String itemName;

        /** 0: deleted, 1: normal, 2: reviewing, 3: banned, 4: invalid. */
        private Integer status;

        /** Item image. */
        private String image;

        /** Item status in the flash sale; empty when the item has variation. */
        private Integer itemStatus;

        private Double originalPrice;

        private Double inputPromotionPrice;

        private Double promotionPriceWithTax;

        /** 0 means no limit. */
        private Long purchaseLimit;

        private Long campaignStock;

        private Long stock;

        /** Shown when the item_status is 4 or 5. */
        private String rejectReason;

        private UnqualifiedConditionEntry unqualifiedConditions;
    }
}