package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
import lombok.Builder;

/**
 * Request of {@code v2.product.batch_update_outlet_price}
 * ({@code POST /api/v2/product/batch_update_outlet_price}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchUpdateOutletPriceRequest {

    /** Items to update; size between 1 and 100. */
    private List<BatchUpdateOutletPriceItemEntry> itemList;

    private BatchUpdateOutletPriceRequest(List<BatchUpdateOutletPriceItemEntry> itemList) {
        this.itemList = itemList == null
                ? null : new ArrayList<BatchUpdateOutletPriceItemEntry>(itemList);
        validate();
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
        for (BatchUpdateOutletPriceItemEntry item : itemList) {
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
    public static class BatchUpdateOutletPriceItemEntry {

        private Long outletShopId;

        private Long itemId;

        /** Price list; at least 1 entry. */
        private List<BatchUpdateOutletPriceModelEntry> priceList;

        public void validate() {
            if (outletShopId == null) {
                throw new IllegalArgumentException("outletShopId is required");
            }
            if (itemId == null) {
                throw new IllegalArgumentException("itemId is required");
            }
            if (priceList == null || priceList.isEmpty()) {
                throw new IllegalArgumentException("priceList must not be empty");
            }
            for (BatchUpdateOutletPriceModelEntry price : priceList) {
                if (price == null) {
                    throw new IllegalArgumentException("priceList must not contain null entries");
                }
                price.validate();
            }
        }
    }

    /** One model price. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BatchUpdateOutletPriceModelEntry {

        /** Model id; empty (0) for an item without model. */
        private Long modelId;

        /** New original price, must be greater than 0. */
        private Double originalPrice;

        public void validate() {
            if (originalPrice == null || originalPrice <= 0) {
                throw new IllegalArgumentException("originalPrice must be greater than 0");
            }
        }
    }
}
