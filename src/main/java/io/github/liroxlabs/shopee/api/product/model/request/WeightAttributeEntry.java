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
 * One attribute value of the {@code attribute_list} of
 * {@code v2.product.get_weight_recommendation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightAttributeEntry {

    /** Required: id of the attribute. */
    private Long attributeId;

    /** Required: the selected values of this attribute. */
    private List<WeightAttributeValueEntry> attributeValueList;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (attributeId == null || attributeId <= 0) {
            throw new IllegalArgumentException("attributeId is required");
        }
        if (attributeValueList == null || attributeValueList.isEmpty()) {
            throw new IllegalArgumentException("attributeValueList must not be empty");
        }
        for (WeightAttributeValueEntry value : attributeValueList) {
            if (value == null) {
                throw new IllegalArgumentException("attributeValueList must not contain null entries");
            }
            value.validate();
        }
    }
}