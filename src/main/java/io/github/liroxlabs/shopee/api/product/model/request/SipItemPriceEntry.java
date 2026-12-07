package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code sip_item_price} list of
 * {@code v2.product.update_sip_item_price}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SipItemPriceEntry {

    /** Required: id of the model (0 for a no-model item). */
    private Long modelId;

    /** Required: new SIP item price. */
    private Double sipItemPrice;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (modelId == null || modelId < 0) {
            throw new IllegalArgumentException("modelId is required (0 for no-model item)");
        }
        if (sipItemPrice == null || sipItemPrice < 0) {
            throw new IllegalArgumentException("sipItemPrice is required and must be >= 0");
        }
    }
}