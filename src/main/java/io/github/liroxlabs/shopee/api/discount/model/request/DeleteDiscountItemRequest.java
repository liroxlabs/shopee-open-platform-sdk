package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.delete_discount_item}
 * ({@code POST /api/v2/discount/delete_discount_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteDiscountItemRequest {

    private Long discountId;

    private Long itemId;

    /** 0 when the item has no variation. */
    private Long modelId;

    private DeleteDiscountItemRequest(Builder b) {
        this.discountId = b.discountId;
        this.itemId = b.itemId;
        this.modelId = b.modelId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long discountId;
        private Long itemId;
        private Long modelId;

        public Builder discountId(Long discountId) {
            this.discountId = discountId;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder modelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }

        public DeleteDiscountItemRequest build() {
            DeleteDiscountItemRequest request = new DeleteDiscountItemRequest(this);
            request.validate();
            return request;
        }
    }
}