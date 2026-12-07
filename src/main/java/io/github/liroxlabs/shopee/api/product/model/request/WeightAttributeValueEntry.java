package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code attribute_value_list} of
 * {@code v2.product.get_weight_recommendation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightAttributeValueEntry {

    /** Required: unique identifier for the value. */
    private Long valueId;

    /** Required: value name of the item attribute. */
    private String originalValueName;

    /** Required: value unit (e.g. {@code kg}); may be the empty string. */
    private String valueUnit;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (valueId == null || valueId <= 0) {
            throw new IllegalArgumentException("valueId is required");
        }
        if (originalValueName == null || originalValueName.isEmpty()) {
            throw new IllegalArgumentException("originalValueName is required");
        }
        if (valueUnit == null) {
            throw new IllegalArgumentException("valueUnit is required (empty string allowed)");
        }
    }
}