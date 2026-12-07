package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One item of the {@code item_list} of {@code v2.order.cancel_order}.
 * The item list is required when {@code cancel_reason} is OUT_OF_STOCK.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CancelOrderItem {

    /** Required: id of the item. */
    private Long itemId;

    /** Required: id of the model that belongs to the same item. */
    private Long modelId;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (modelId == null) {
            throw new IllegalArgumentException("modelId is required");
        }
    }
}