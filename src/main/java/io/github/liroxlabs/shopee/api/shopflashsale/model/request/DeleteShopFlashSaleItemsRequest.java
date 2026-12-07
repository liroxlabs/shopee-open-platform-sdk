package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.delete_shop_flash_sale_items}
 * ({@code POST /api/v2/shop_flash_sale/delete_shop_flash_sale_items}).
 *
 * <p>Deleting an item also deletes all of its models.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShopFlashSaleItemsRequest {

    private Long flashSaleId;
    private List<Long> itemIds;

    private DeleteShopFlashSaleItemsRequest(Builder b) {
        this.flashSaleId = b.flashSaleId;
        this.itemIds = b.itemIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("flash_sale_id", flashSaleId);
        m.put("item_ids", itemIds);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (flashSaleId == null || flashSaleId <= 0L) {
            throw new IllegalArgumentException("flashSaleId is required");
        }
        if (itemIds == null || itemIds.isEmpty()) {
            throw new IllegalArgumentException("itemIds is required");
        }
        for (Long id : itemIds) {
            if (id == null || id <= 0L) {
                throw new IllegalArgumentException("itemIds contains an invalid id");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long flashSaleId;
        private List<Long> itemIds;

        public Builder flashSaleId(Long flashSaleId) {
            this.flashSaleId = flashSaleId;
            return this;
        }

        public Builder itemIds(List<Long> itemIds) {
            this.itemIds = itemIds;
            return this;
        }

        public DeleteShopFlashSaleItemsRequest build() {
            DeleteShopFlashSaleItemsRequest request = new DeleteShopFlashSaleItemsRequest(this);
            request.validate();
            return request;
        }
    }
}