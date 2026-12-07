package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Pre-order information of a model (used by add_model / update_model).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelPreOrderEntry {

    /** Whether the model is a pre-order. */
    private Boolean isPreOrder;

    /** Days to ship; range comes from the DTS limit. */
    private Integer daysToShip;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (isPreOrder == null) {
            throw new IllegalArgumentException("isPreOrder is required");
        }
        if (daysToShip == null || daysToShip < 0) {
            throw new IllegalArgumentException("daysToShip must be a non-negative integer");
        }
    }
}