package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.delete_discount_item}
 * ({@code POST /api/v2/discount/delete_discount_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteDiscountItemRequest {

    private Long discountId;

    private Long itemId;

    /** 0 when the item has no variation. */
    private Long modelId;

    private DeleteDiscountItemRequest(Long discountId, Long itemId, Long modelId) {
        this.discountId = discountId;
        this.itemId = itemId;
        this.modelId = modelId;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("discount_id", discountId);
        m.put("item_id", itemId);
        m.put("model_id", modelId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountId == null || discountId <= 0L) {
            throw new IllegalArgumentException("discountId is required");
        }
        if (itemId == null || itemId <= 0L) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (modelId == null || modelId < 0L) {
            throw new IllegalArgumentException("modelId is required (0 when the item has no variation)");
        }
    }
}