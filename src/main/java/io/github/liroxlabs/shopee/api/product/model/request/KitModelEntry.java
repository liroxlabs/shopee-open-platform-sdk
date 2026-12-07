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
 * One model of a kit item (used by add_kit_item / update_kit_item).
 * In update_kit_item the {@code modelId} is required; in add_kit_item it is
 * assigned by Shopee.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitModelEntry {

    /** Required in update_kit_item: id of this kit model. */
    private Long modelId;

    /** Required: tier index of this kit model. */
    private List<Integer> tierIndex;

    /** Required: seller SKU of this kit model (length &lt;= 100). */
    private String modelSku;

    /** Required: original price of this kit model. */
    private Double originalPrice;

    /** Required: the components composing this kit model. */
    private List<KitComponentEntry> componentList;

    /**
     * Validates the required fields (add_kit_item: without modelId).
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (tierIndex == null || tierIndex.isEmpty()) {
            throw new IllegalArgumentException("tierIndex is required");
        }
        if (modelSku == null || modelSku.isEmpty() || modelSku.length() > 100) {
            throw new IllegalArgumentException("modelSku is required (length <= 100)");
        }
        if (originalPrice == null || originalPrice <= 0) {
            throw new IllegalArgumentException("originalPrice is required and must be > 0");
        }
        if (componentList == null || componentList.isEmpty()) {
            throw new IllegalArgumentException("componentList must not be empty");
        }
        for (KitComponentEntry component : componentList) {
            if (component == null) {
                throw new IllegalArgumentException("componentList must not contain null entries");
            }
            if (component.getComponentItemId() == null || component.getComponentItemId() <= 0) {
                throw new IllegalArgumentException("componentItemId is required");
            }
            if (component.getComponentModelId() == null || component.getComponentModelId() <= 0) {
                throw new IllegalArgumentException("componentModelId is required");
            }
            if (component.getQuantity() == null || component.getQuantity() <= 0) {
                throw new IllegalArgumentException("quantity is required and must be > 0");
            }
            if (component.getMainComponent() == null) {
                throw new IllegalArgumentException("mainComponent is required");
            }
        }
    }

    /** Validates for update_kit_item (modelId required). */
    public void validateForUpdate() {
        if (modelId == null || modelId <= 0) {
            throw new IllegalArgumentException("modelId is required in update_kit_item");
        }
        validate();
    }
}