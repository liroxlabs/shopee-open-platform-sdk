package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code model_list} of
 * {@code v2.product.get_direct_shop_recommended_price}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DirectShopModelEntry {

    /** Required: id of the main model. */
    private Long modelId;

    /** Required: tier index of the main model (starts from 0). */
    private List<Long> tierIndex;

    /** Required: input price of the model. */
    private Long inputPrice;

    /** Required: weight of the model. */
    private Double weight;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (modelId == null || modelId < 0) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (tierIndex == null || tierIndex.isEmpty()) {
            throw new IllegalArgumentException("tierIndex is required");
        }
        if (inputPrice == null || inputPrice < 0) {
            throw new IllegalArgumentException("inputPrice is required");
        }
        if (weight == null || weight < 0) {
            throw new IllegalArgumentException("weight is required");
        }
    }
}