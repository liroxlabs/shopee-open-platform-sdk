package io.github.liroxlabs.shopee.api.sbs.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.sbs.get_fulfillment_mapping_inventory_list}: the
 * fulfillment mapping inventory of the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFulfillmentMappingInventoryListResult {

    /** The mapping inventory list. */
    private List<MappingEntry> list;

    /** The amount of data that meets the query conditions. */
    private Long total;

    /** Non-empty when more data is available (use as next_cursor). */
    private String nextCursor;

    public GetFulfillmentMappingInventoryListResult() {
    }

    /** One fulfillment mapping entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MappingEntry {

        /** The bundle SKU mtsku id. */
        private String bundleMtskuId;

        /** The mapping type: 1-group; 2-lucky bag; 3-mapping list. */
        private Long mappingType;

        /** The Shopee warehouse id. */
        private String whsId;

        /** The stock detail. */
        private StockContext stockContext;

        /** The fulfillment mapping formula of the bundle MTSKU. */
        private String mappingFormula;

        public MappingEntry() {
        }
    }

    /** The stock detail of one mapping entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StockContext {

        /** The physical sellable stock of the bundle MTSKU. */
        private Long physicalSellableStock;

        /** The mapping sellable stock converted from the parent MTSKUs. */
        private Long mappingSellableStock;

        /** The parent MTSKUs involved in the mapping. */
        private List<ParentMtskuEntry> parentMtskuList;

        public StockContext() {
        }
    }

    /** One parent MTSKU of a mapping entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ParentMtskuEntry {

        /** The parent MTSKU id. */
        private String parentMtskuId;

        /** The physical sellable stock of the parent MTSKU in the warehouse. */
        private Long parentMtskuStock;

        public ParentMtskuEntry() {
        }
    }
}