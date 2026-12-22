package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.sbs.get_stock_movement}: the stock movement report
 * of the shop for the queried date range.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetStockMovementResult {

    /** The total amount of matching data. */
    private Integer total;

    /** The start date of the report. */
    private String startTime;

    /** The end date of the report. */
    private String endTime;

    /** The effective query end date. */
    private String queryEndTime;

    /** The item list. */
    private List<ItemEntry> itemList;

    /** One item with its warehouse SKUs. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** The warehouse item id. */
        private String warehouseItemId;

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

        /** The variation. */
        private String variation;

        /** The mtsku id. */
        private String mtskuId;

        /** The model sku id. */
        private String modelId;

        /** The fulfillment mapping mode: 0-Null; 1-Bundle SKU; 2-Parent SKU. */
        private Integer fulfillMappingMode;

        /** The barcode. */
        private String barcode;

        /** The shop-level SKUs mapped to this warehouse SKU. */
        private List<SbsShopSkuEntry> shopSkuList;

        /** The per-warehouse movement summary. */
        private List<WhsEntry> whsList;

        /** The inventory at the start time. */
        private StartQty startQty;

        /** The inventory at the end time. */
        private EndQty endQty;

        /** The inbound quantities during the period. */
        private InboundQty inboundQty;

        /** The outbound quantities during the period. */
        private OutboundQty outboundQty;

        /** The adjustment quantities during the period. */
        private AdjustQty adjustQty;

        public SkuEntry() {
        }
    }

    /** The movement summary of one warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WhsEntry {

        /** The warehouse id. */
        private String whsId;

        /** Total warehouse inventory at the start time. */
        private Long startOnHandTotal;

        /** Inbound quantity during the period. */
        private Long inboundTotal;

        /** Outbound quantity during the period. */
        private Long outboundTotal;

        /** Adjustment quantity during the period. */
        private Long adjustTotal;

        /** Total warehouse inventory at the end time. */
        private Long endOnHandTotal;

        public WhsEntry() {
        }
    }

    /** Inventory at the start time. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StartQty {

        /** Total on hand at the start time. */
        private Long startOnHandTotal;

        /** Sellable at the start time. */
        private Long startSellable;

        /** Reserved at the start time. */
        private Long startReserved;

        /** Unsellable at the start time. */
        private Long startUnsellable;

        public StartQty() {
        }
    }

    /** Inventory at the end time. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class EndQty {

        /** Total on hand at the end time. */
        private Long endOnHandTotal;

        /** Sellable at the end time. */
        private Long endSellable;

        /** Reserved at the end time. */
        private Long endReserved;

        /** Unsellable at the end time. */
        private Long endUnsellable;

        public EndQty() {
        }
    }

    /** Inbound during the period. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class InboundQty {

        /** Total inbound. */
        private Long inboundTotal;

        /** Merchant procurement. */
        private Long inboundMy;

        /** Buyer returns received into the warehouse. */
        private Long inboundReturned;

        public InboundQty() {
        }
    }

    /** Outbound during the period. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OutboundQty {

        /** Total outbound. */
        private Long outboundTotal;

        /** Sold quantity. */
        private Long outboundSold;

        /** Merchant returns. */
        private Long outboundReturned;

        /** Disposal quantity. */
        private Long outboundDisposed;

        public OutboundQty() {
        }
    }

    /** Adjustments during the period. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AdjustQty {

        /** Total adjustments. */
        private Long adjustTotal;

        /** Lost or recovered items. */
        private Long adjustLostFound;

        /** Warehouse transfer orders. */
        private Long adjustTransWhs;

        public AdjustQty() {
        }
    }
}