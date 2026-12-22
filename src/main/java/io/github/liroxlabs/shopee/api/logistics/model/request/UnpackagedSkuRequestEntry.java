package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code unpackaged_sku_requests[]} entry of
 * {@code v2.logistics.create_shipping_document_job}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnpackagedSkuRequestEntry {

    /** The unpackaged SKU id of the model. */
    private String unpackagedSkuId;

    /** Number of label copies for this SKU (600 total max). */
    private Long quantity;

    public UnpackagedSkuRequestEntry(String unpackagedSkuId, long quantity) {
        this.unpackagedSkuId = unpackagedSkuId;
        this.quantity = quantity;
    }
}