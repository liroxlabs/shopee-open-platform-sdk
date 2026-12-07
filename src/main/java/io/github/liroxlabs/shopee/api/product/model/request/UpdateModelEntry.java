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
 * One entry of the {@code model} list of {@code v2.product.update_model}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateModelEntry {

    /** Required: id of the model. */
    private Long modelId;

    /** Required: seller SKU (length &lt;= 100). */
    private String modelSku;

    /** Pre-order information. */
    private ModelPreOrderEntry preOrder;

    /** Optional: GTIN code (8-14 digits). */
    private String gtinCode;

    /** Optional: "NORMAL" or "UNAVAILABLE" (CNSC/KRSC sellers only). */
    private String modelStatus;

    /** Optional: weight of this model in KG. */
    private Double weight;

    /** Optional: dimension of this model. */
    private ModelDimensionEntry dimension;

    /** Optional: BCRS container settings. */
    private BcrsSettingEntry bcrsSetting;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (modelId == null || modelId <= 0) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (modelSku == null || modelSku.isEmpty() || modelSku.length() > 100) {
            throw new IllegalArgumentException("modelSku is required (length <= 100)");
        }
        if (gtinCode != null && !gtinCode.matches("\\d{8,14}")) {
            throw new IllegalArgumentException("gtinCode must contain 8-14 digits");
        }
        if (modelStatus != null && !"NORMAL".equals(modelStatus) && !"UNAVAILABLE".equals(modelStatus)) {
            throw new IllegalArgumentException("modelStatus must be NORMAL or UNAVAILABLE");
        }
        if (bcrsSetting != null) {
            bcrsSetting.validate();
        }
    }
}