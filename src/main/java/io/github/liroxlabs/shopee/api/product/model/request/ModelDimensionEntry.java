package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Package dimension of a model (used by add_model / update_model).
 * All units are CM.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelDimensionEntry {

    /** Package height in CM. */
    private Integer packageHeight;

    /** Package length in CM. */
    private Integer packageLength;

    /** Package width in CM. */
    private Integer packageWidth;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (packageHeight == null || packageHeight <= 0
                || packageLength == null || packageLength <= 0
                || packageWidth == null || packageWidth <= 0) {
            throw new IllegalArgumentException(
                    "packageHeight, packageLength and packageWidth must be positive");
        }
    }
}