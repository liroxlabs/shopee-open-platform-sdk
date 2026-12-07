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
 * Request of {@code v2.product.batch_publish_item_to_outlet_shop}
 * ({@code POST /api/v2/product/batch_publish_item_to_outlet_shop}) and,
 * for the single-item variant, of
 * {@code v2.product.publish_item_to_outlet_shop}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchPublishItemToOutletShopRequest {

    /** Items to publish; size between 1 and 100. */
    private List<BatchPublishItemToOutletShopItemEntry> itemList;

    private BatchPublishItemToOutletShopRequest(Builder b) {
        this.itemList = b.itemList == null
                ? null : new ArrayList<BatchPublishItemToOutletShopItemEntry>(b.itemList);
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
        for (BatchPublishItemToOutletShopItemEntry item : itemList) {
            if (item == null) {
                throw new IllegalArgumentException("itemList must not contain null entries");
            }
            item.validate();
        }
    }

    /** One Mart item to publish to an outlet shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BatchPublishItemToOutletShopItemEntry {

        private Long martItemId;

        private Long outletShopId;

        private OutletPublishItemEntry publishItem;

        public void validate() {
            if (martItemId == null) {
                throw new IllegalArgumentException("martItemId is required");
            }
            if (outletShopId == null) {
                throw new IllegalArgumentException("outletShopId is required");
            }
            if (publishItem == null) {
                throw new IllegalArgumentException("publishItem is required");
            }
            publishItem.validate();
        }
    }

    /** The outlet item data to publish. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class OutletPublishItemEntry {

        private Long outletItemId;

        /** Outlet model list; at least 1 entry. */
        private List<OutletPublishModelEntry> model;

        /** Logistic info; at least 1 entry. */
        private List<OutletLogisticEntry> logisticInfo;

        private PurchaseLimitInfoEntry purchaseLimitInfo;

        public void validate() {
            if (outletItemId == null) {
                throw new IllegalArgumentException("outletItemId is required");
            }
            if (model == null || model.isEmpty()) {
                throw new IllegalArgumentException("model must not be empty");
            }
            for (OutletPublishModelEntry entry : model) {
                if (entry == null) {
                    throw new IllegalArgumentException("model must not contain null entries");
                }
                entry.validate();
            }
            if (logisticInfo == null || logisticInfo.isEmpty()) {
                throw new IllegalArgumentException("logisticInfo must not be empty");
            }
            for (OutletLogisticEntry entry : logisticInfo) {
                if (entry == null) {
                    throw new IllegalArgumentException(
                            "logisticInfo must not contain null entries");
                }
                entry.validate();
            }
            if (purchaseLimitInfo == null) {
                throw new IllegalArgumentException("purchaseLimitInfo is required");
            }
            purchaseLimitInfo.validate();
        }
    }

    /** One outlet model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class OutletPublishModelEntry {

        private Long relateMartModelId;

        private String modelStatus;

        /** Original price of the outlet model, must be greater than 0. */
        private Double originalPrice;

        /** Seller stock by location; at least 1 entry. */
        private List<SellerStockEntry> sellerStock;

        private ModelPreOrderEntry preOrder;

        public void validate() {
            if (relateMartModelId == null) {
                throw new IllegalArgumentException("relateMartModelId is required");
            }
            if (modelStatus == null || modelStatus.isEmpty()) {
                throw new IllegalArgumentException("modelStatus is required");
            }
            if (originalPrice == null || originalPrice <= 0) {
                throw new IllegalArgumentException("originalPrice must be greater than 0");
            }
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
            if (preOrder == null) {
                throw new IllegalArgumentException("preOrder is required");
            }
            preOrder.validate();
        }
    }

    /** One logistic channel of the outlet item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class OutletLogisticEntry {

        private Long logisticId;

        private Boolean enabled;

        private Double shippingFee;

        private Long sizeId;

        private Boolean isFree;

        public void validate() {
            if (logisticId == null) {
                throw new IllegalArgumentException("logisticId is required");
            }
            if (enabled == null) {
                throw new IllegalArgumentException("enabled is required");
            }
        }
    }

    /** Purchase limit of the outlet item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class PurchaseLimitInfoEntry {

        private Integer minPurchaseLimit;

        private MaxPurchaseLimitEntry maxPurchaseLimit;

        public void validate() {
            if (minPurchaseLimit == null) {
                throw new IllegalArgumentException("minPurchaseLimit is required");
            }
            if (maxPurchaseLimit == null) {
                throw new IllegalArgumentException("maxPurchaseLimit is required");
            }
            maxPurchaseLimit.validate();
        }
    }

    /** Maximum purchase configuration. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class MaxPurchaseLimitEntry {

        private Integer purchaseLimit;

        public void validate() {
            if (purchaseLimit == null) {
                throw new IllegalArgumentException("purchaseLimit is required");
            }
        }
    }

    public static final class Builder {

        private List<BatchPublishItemToOutletShopItemEntry> itemList;

        /** Required: items to publish, at most 100. */
        public Builder itemList(List<BatchPublishItemToOutletShopItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public BatchPublishItemToOutletShopRequest build() {
            BatchPublishItemToOutletShopRequest request = new BatchPublishItemToOutletShopRequest(this);
            request.validate();
            return request;
        }
    }
}
