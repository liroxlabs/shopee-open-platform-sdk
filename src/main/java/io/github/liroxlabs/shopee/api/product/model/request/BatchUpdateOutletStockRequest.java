package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.batch_update_outlet_stock}
 * ({@code POST /api/v2/product/batch_update_outlet_stock}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchUpdateOutletStockRequest {

    /** Items to update; size between 1 and 100. */
    private List<BatchUpdateOutletStockItemEntry> itemList;

    private BatchUpdateOutletStockRequest(Builder b) {
        this.itemList = b.itemList == null
                ? null : new ArrayList<BatchUpdateOutletStockItemEntry>(b.itemList);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        if (itemList.size() > 100) {
            throw new IllegalArgumentException("itemList must contain at most 100 items");
        }
        for (BatchUpdateOutletStockItemEntry item : itemList) {
            if (item == null) {
                throw new IllegalArgumentException("itemList must not contain null entries");
            }
            item.validate();
        }
    }

    /** One outlet item to update. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BatchUpdateOutletStockItemEntry {

        private Long outletShopId;

        private Long itemId;

        /** Stock list; at least 1 entry. */
        private List<BatchUpdateOutletStockModelEntry> stockList;

        public void validate() {
            if (outletShopId == null) {
                throw new IllegalArgumentException("outletShopId is required");
            }
            if (itemId == null) {
                throw new IllegalArgumentException("itemId is required");
            }
            if (stockList == null || stockList.isEmpty()) {
                throw new IllegalArgumentException("stockList must not be empty");
            }
            for (BatchUpdateOutletStockModelEntry stock : stockList) {
                if (stock == null) {
                    throw new IllegalArgumentException("stockList must not contain null entries");
                }
                stock.validate();
            }
        }
    }

    /** One model stock. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BatchUpdateOutletStockModelEntry {

        /** Model id; empty (0) for an item without model. */
        private Long modelId;

        /** Seller stock by location; at least 1 entry. */
        private List<SellerStockEntry> sellerStock;

        public void validate() {
            if (sellerStock == null || sellerStock.isEmpty()) {
                throw new IllegalArgumentException("sellerStock must not be empty");
            }
            for (SellerStockEntry entry : sellerStock) {
                if (entry == null) {
                    throw new IllegalArgumentException(
                            "sellerStock must not contain null entries");
                }
                entry.validate();
            }
        }
    }

    public static final class Builder {

        private List<BatchUpdateOutletStockItemEntry> itemList;

        /** Required: items to update, at most 100. */
        public Builder itemList(List<BatchUpdateOutletStockItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public BatchUpdateOutletStockRequest build() {
            BatchUpdateOutletStockRequest request = new BatchUpdateOutletStockRequest(this);
            request.validate();
            return request;
        }
    }
}
