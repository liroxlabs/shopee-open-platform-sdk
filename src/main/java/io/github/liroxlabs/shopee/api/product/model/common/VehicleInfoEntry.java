package io.github.liroxlabs.shopee.api.product.model.common;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the product module.

 * <p>Extracted from identical nested definitions: BatchAddItemRequest, GetItemBaseInfoResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
public class VehicleInfoEntry {

    /** Brand ID for vehicle fitment. */
    private Long brandId;

    /** Model ID for vehicle fitment. */
    private Long modelId;

    /** Year ID for vehicle fitment. */
    private Long yearId;

    /** Version ID for vehicle fitment. */
    private Long versionId;

    public VehicleInfoEntry() {
    }

    public VehicleInfoEntry(Long brandId, Long modelId, Long yearId, Long versionId) {
        this.brandId = brandId;
        this.modelId = modelId;
        this.yearId = yearId;
        this.versionId = versionId;
    }

    public void validate() {

        if (brandId == null || modelId == null) {

            throw new IllegalArgumentException("brandId and modelId are required for vehicle info");

        }

    }
}
