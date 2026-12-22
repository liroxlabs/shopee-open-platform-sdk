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
 * Request of {@code v2.shop_flash_sale.delete_shop_flash_sale_items}
 * ({@code POST /api/v2/shop_flash_sale/delete_shop_flash_sale_items}).
 *
 * <p>Deleting an item also deletes all of its models.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShopFlashSaleItemsRequest {

    private Long flashSaleId;
    private List<Long> itemIds;

    private DeleteShopFlashSaleItemsRequest(Long flashSaleId, List<Long> itemIds) {
        this.flashSaleId = flashSaleId;
        this.itemIds = itemIds;
        validate();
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
}