package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.List;

/**
 * One entry of the {@code model_list} of
 * {@code v2.product.update_tier_variation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTierVariationModelEntry {

    /** Required: id of the model. */
    private Long modelId;

    /** Required: tier variation index of the model. */
    private List<Long> tierIndex;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (modelId == null || modelId <= 0) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (tierIndex == null || tierIndex.isEmpty()) {
            throw new IllegalArgumentException("tierIndex is required");
        }
    }
}