package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.update_discount_item}
 * ({@code POST /api/v2/discount/update_discount_item}).
 *
 * <p>At most 50 items can be updated per call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateDiscountItemRequest {

    /** Maximum number of items per call. */
    public static final int MAX_ITEM_COUNT = 50;

    private Long discountId;
    private List<ItemEntry> itemList;

    private UpdateDiscountItemRequest(Builder b) {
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
        if (itemList.size() > MAX_ITEM_COUNT) {
            throw new IllegalArgumentException(
                    "itemList supports at most " + MAX_ITEM_COUNT + " items");
        }
        for (ItemEntry item : itemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("itemList[].itemId is required");
            }
            if (item.getItemPromotionPrice() == null
                    || item.getItemPromotionPrice() <= 0D) {
                throw new IllegalArgumentException("itemList[].itemPromotionPrice is required");
            }
            if (item.getPurchaseLimit() == null || item.getPurchaseLimit() < 0) {
                throw new IllegalArgumentException(
                        "itemList[].purchaseLimit is required (0 = no limit)");
            }
            if (item.getModelList() != null) {
                for (ModelEntry model : item.getModelList()) {
                    if (model.getModelId() == null) {
                        throw new IllegalArgumentException("itemList[].modelList[].modelId is required");
                    }
                    if (model.getModelPromotionPrice() == null
                            || model.getModelPromotionPrice() <= 0D) {
                        throw new IllegalArgumentException(
                                "itemList[].modelList[].modelPromotionPrice is required");
                    }
                }
            }
        }
    }

    /** One item updated in the discount. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        private Long itemId;

        private Double itemPromotionPrice;

        /** The models of an item with variation. */
        private List<ModelEntry> modelList;

        private Integer purchaseLimit;
    }

    /** One model of an item with variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelEntry {

        private Long modelId;

        private Double modelPromotionPrice;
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

        public UpdateDiscountItemRequest build() {
            UpdateDiscountItemRequest request = new UpdateDiscountItemRequest(this);
            request.validate();
            return request;
        }
    }
}