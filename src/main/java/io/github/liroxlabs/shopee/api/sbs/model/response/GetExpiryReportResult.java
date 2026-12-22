package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.sbs.get_expiry_report}: the stock expiry report of
 * the shop.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetExpiryReportResult {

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

        /** The warehouse sku id (warehouse_item_id _ warehouse_model_id). */
        private String mtskuId;

        /** The warehouse model SKU id. */
        private String modelId;

        /** The fulfillment mapping mode: 0-Null; 1-Bundle SKU; 2-Parent SKU. */
        private Integer fulfillMappingMode;

        /** The variation. */
        private String variation;

        /** The shop-level SKUs mapped to this warehouse SKU. */
        private List<SbsShopSkuEntry> shopSkuList;

        /** The per-warehouse expiry quantities. */
        private List<WhsEntry> whsList;

        public SkuEntry() {
        }
    }

    /** The expiry quantities of one warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WhsEntry {

        /** The warehouse id. */
        private String whsId;

        /** Expiring-soon stock. */
        private Long expiringQty;

        /** Expired stock. */
        private Long expiredQty;

        /** Expiry-blocked stock. */
        private Long expiryBlockedQty;

        /** Damaged stock. */
        private Long damagedQty;

        /** Normal stock. */
        private Long normalQty;

        /** Total stock on hand. */
        private Long totalQty;

        public WhsEntry() {
        }
    }
}