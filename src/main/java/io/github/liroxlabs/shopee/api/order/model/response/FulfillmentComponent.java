package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One underlying Parent SKU (component level) associated with a mapped Bundle
 * SKU of an item configured with Fulfillment Mapping (FFM).
 * Used by WMS/ERP for physical picking and fulfillment.
 * Only returned when the item's {@code is_fulfillment_mapping} is true and the
 * shop is whitelisted.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FulfillmentComponent {

    /** The unique identifier (SKU ID) of the underlying physical component item (Parent SKU). */
    private String parentSkuId;

    /** The physical barcode or UPC of the Parent SKU (warehouse picking). */
    private String barcodeUpc;

    /** The mapping ratio/quantity of this Parent SKU required for ONE unit of the Bundle SKU. */
    private Long quantity;

    /** The ID of the warehouse where the Parent SKU component is located/stored. */
    private String warehouseId;

    /**
     * The structure/type of the bundle mapping.
     * Applicable values: {@code 1} Group, {@code 2} Lucky bag, {@code 3} Mapping List.
     */
    private String mappingType;
}