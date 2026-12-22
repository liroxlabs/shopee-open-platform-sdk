package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.shop_flash_sale.update_shop_flash_sale_items}
 * ({@code POST /api/v2/shop_flash_sale/update_shop_flash_sale_items}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopFlashSaleItemsRequest {

    private Long flashSaleId;
    private List<ItemsEntry> items;

    private UpdateShopFlashSaleItemsRequest(Long flashSaleId, List<ItemsEntry> items) {
        this.flashSaleId = flashSaleId;
        this.items = items;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("flash_sale_id", flashSaleId);
        m.put("items", items);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (flashSaleId == null || flashSaleId <= 0L) {
            throw new IllegalArgumentException("flashSaleId is required");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("items is required");
        }
        for (ItemsEntry item : items) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("items[].itemId is required");
            }
            if (item.getPurchaseLimit() == null || item.getPurchaseLimit() < 0) {
                throw new IllegalArgumentException("items[].purchaseLimit is required (min 0)");
            }
            if (item.getModels() == null || item.getModels().isEmpty()) {
                if (item.getItemStatus() == null
                        || (item.getItemStatus() != 0 && item.getItemStatus() != 1)) {
                    throw new IllegalArgumentException(
                            "items[].itemStatus is required when the item has no variation (0/1)");
                }
                if (item.getItemInputPromoPrice() == null
                        || item.getItemInputPromoPrice() <= 0D) {
                    throw new IllegalArgumentException(
                            "items[].itemInputPromoPrice is required when the item has no variation");
                }
                if (item.getItemStock() == null || item.getItemStock() < 1) {
                    throw new IllegalArgumentException(
                            "items[].itemStock is required when the item has no variation (min 1)");
                }
            } else {
                for (ModelsEntry model : item.getModels()) {
                    if (model.getModelId() == null || model.getModelId() <= 0L) {
                        throw new IllegalArgumentException("items[].models[].modelId is required");
                    }
                    if (model.getStatus() == null
                            || (model.getStatus() != 0 && model.getStatus() != 1)) {
                        throw new IllegalArgumentException(
                                "items[].models[].status is required (0/1)");
                    }
                    if (model.getInputPromoPrice() == null
                            || model.getInputPromoPrice() <= 0D) {
                        throw new IllegalArgumentException(
                                "items[].models[].inputPromoPrice is required");
                    }
                    if (model.getStock() == null || model.getStock() < 1) {
                        throw new IllegalArgumentException(
                                "items[].models[].stock is required (min 1)");
                    }
                }
            }
        }
    }

    /** One item to update, with its models (when it has variation). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemsEntry {

        private Long itemId;

        /** Purchase limit; 0 means no limit. */
        private Integer purchaseLimit;

        /** Required when the item has variation. */
        private List<ModelsEntry> models;

        /** Required when the item has no variation: 0 = disable, 1 = enable. */
        private Integer itemStatus;

        /** Required when the item has no variation. */
        private Double itemInputPromoPrice;

        /** Required when the item has no variation. */
        private Integer itemStock;
    }

    /** One model of an item with variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelsEntry {

        private Long modelId;

        /** 0 = disable, 1 = enable. */
        private Integer status;

        /** Promotion price without tax. */
        private Double inputPromoPrice;

        /** Campaign stock (min 1). */
        private Integer stock;
    }
}