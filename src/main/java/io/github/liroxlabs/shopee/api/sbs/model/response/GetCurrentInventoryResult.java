package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.sbs.get_current_inventory}: the current warehouse
 * inventory of the shop.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCurrentInventoryResult {

    /** The cursor for the next page. */
    private String cursor;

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

        /** The not-moving tag. */
        private Integer notMovingTag;

        /** The per-warehouse inventory. */
        private List<WhsEntry> whsList;

        /** The shop-level SKUs mapped to this warehouse SKU. */
        private List<SbsShopSkuEntry> shopSkuList;

        public SkuEntry() {
        }
    }

    /** The inventory of one warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WhsEntry {

        /** The warehouse id. */
        private String whsId;

        /**
         * Stock level: -1-No need to calculate; 0-None; 1-Low Stock & No
         * Sellable stock; 2-Low Stock & To replenish; 3-Low Stock &
         * Replenished; 4-Excess.
         */
        private Integer stockLevel;

        /** IR approval but no ASN generated. */
        private Long irApprovalQty;

        /** ASN in-transit, ASN pending putaway, move transfer in transit / pending putaway. */
        private Long inTransitPendingPutawayQty;

        /** Sellable stock. */
        private Long sellableQty;

        /** Reserved stock (buyer orders, RTS, rack transfer reserved). */
        private Long reservedQty;

        /** Unsellable stock. */
        private Long unsellableQty;

        /** Stock above 6 days of sales coverage. */
        private Long excessStock;

        /** Expected days the sellable + pending inbound stock will last. */
        private Double coverageDays;

        /** Expected days the sellable stock will last. */
        private Double inWhsCoverageDays;

        /** Average daily sold quantity. */
        private Double sellingSpeed;

        /** Sales qty last 7 days. */
        private Long last7Sold;

        /** Sales qty last 15 days. */
        private Long last15Sold;

        /** Sales qty last 30 days. */
        private Long last30Sold;

        /** Sales qty last 60 days. */
        private Long last60Sold;

        /** Sales qty last 90 days. */
        private Long last90Sold;

        public WhsEntry() {
        }
    }
}