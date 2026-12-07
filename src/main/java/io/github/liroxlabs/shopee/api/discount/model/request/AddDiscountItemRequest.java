package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.add_discount_item}
 * ({@code POST /api/v2/discount/add_discount_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddDiscountItemRequest {

    private Long discountId;
    private List<ItemEntry> itemList;

    private AddDiscountItemRequest(Builder b) {
        this.discountId = b.discountId;
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("discount_id", discountId);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountId == null || discountId <= 0L) {
            throw new IllegalArgumentException("discountId is required");
        }
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        for (ItemEntry item : itemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("itemList[].itemId is required");
            }
            if (item.getPurchaseLimit() == null || item.getPurchaseLimit() < 0) {
                throw new IllegalArgumentException(
                        "itemList[].purchaseLimit is required (0 = no limit)");
            }
            if (item.getModelList() == null || item.getModelList().isEmpty()) {
                if (item.getItemPromotionPrice() == null
                        || item.getItemPromotionPrice() <= 0D) {
                    throw new IllegalArgumentException(
                            "itemList[].itemPromotionPrice is required when the item has no variation");
                }
                if (item.getItemPromotionStock() == null
                        || item.getItemPromotionStock() < 0) {
                    throw new IllegalArgumentException(
                            "itemList[].itemPromotionStock is required when the item has no variation");
                }
            } else {
                for (ModelEntry model : item.getModelList()) {
                    if (model.getModelId() == null) {
                        throw new IllegalArgumentException("itemList[].modelList[].modelId is required");
                    }
                    if (model.getModelPromotionPrice() == null
                            || model.getModelPromotionPrice() <= 0D) {
                        throw new IllegalArgumentException(
                                "itemList[].modelList[].modelPromotionPrice is required");
                    }
                    if (model.getModelPromotionStock() == null
                            || model.getModelPromotionStock() < 0) {
                        throw new IllegalArgumentException(
                                "itemList[].modelList[].modelPromotionStock is required");
                    }
                }
            }
        }
    }

    /** One item added to the discount. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        private Long itemId;

        /** The discount price; required when the item has no variation. */
        private Double itemPromotionPrice;

        /** The reserved stock; required when the item has no variation. */
        private Integer itemPromotionStock;

        /** The models of an item with variation. */
        private List<ModelEntry> modelList;

        /** The max number of this product in the promotion price; 0 = no limit. */
        private Integer purchaseLimit;
    }

    /** One model of an item with variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelEntry {

        /** 0 when the item has no variation. */
        private Long modelId;

        private Double modelPromotionPrice;

        private Integer modelPromotionStock;
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long discountId;
        private List<ItemEntry> itemList;

        public Builder discountId(Long discountId) {
            this.discountId = discountId;
            return this;
        }

        public Builder itemList(List<ItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public AddDiscountItemRequest build() {
            AddDiscountItemRequest request = new AddDiscountItemRequest(this);
            request.validate();
            return request;
        }
    }
}