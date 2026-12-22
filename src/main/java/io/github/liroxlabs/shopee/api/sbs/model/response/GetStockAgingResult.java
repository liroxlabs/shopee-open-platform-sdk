package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.sbs.get_stock_aging}: the stock aging report of
 * the shop.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetStockAgingResult {

    /** The item list. */
    private List<ItemEntry> itemList;

    /** One item with its warehouse SKUs. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** The item id (key: item_id in this endpoint). */
        private String itemId;

        /** The item name. */
        private String itemName;

        /** The item image. */
        private String itemImage;

        /** The warehouse SKU list. */
        private List<SkuEntry> skuList;

        public ItemEntry() {
        }
    }

    /** One warehouse SKU (mtsku). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SkuEntry {

        /** The mtsku id. */
        private String mtskuId;

        /** The warehouse model SKU id. */
        private String modelId;

        /** The fulfillment mapping mode: 0-Null; 1-Bundle SKU; 2-Parent SKU. */
        private Integer fulfillMappingMode;

        /** The model name. */
        private String modelName;

        /** The barcode. */
        private String barcode;

        /** The per-warehouse aging quantities. */
        private List<WhsEntry> whsList;

        /** The shop-level SKUs mapped to this warehouse SKU. */
        private List<SbsShopSkuEntry> shopSkuList;

        public SkuEntry() {
        }
    }

    /** The aging quantities of one warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WhsEntry {

        /** The warehouse id. */
        private String whsId;

        /** Stock age 0-30 days. */
        private Long qtyOfStockAgeOne;

        /** Stock age 31-60 days. */
        private Long qtyOfStockAgeTwo;

        /** Stock age 61-90 days. */
        private Long qtyOfStockAgeThree;

        /** Stock age 91-120 days. */
        private Long qtyOfStockAgeFour;

        /** Stock age 121-180 days. */
        private Long qtyOfStockAgeFive;

        /** Stock age &gt;180 days. */
        private Long qtyOfStockAgeSix;

        /** Excess stock. */
        private Long excessStock;

        /** The aging storage tag. */
        private Integer agingStorageTag;

        public WhsEntry() {
        }
    }
}