package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.download_shipping_document}
 * ({@code POST /api/v2/logistics/download_shipping_document}), a binary
 * waybill download.
 *
 * <p>Orders must be from the same courier; 1-50 per request.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadShippingDocumentRequest {

    private static final int MAX_ORDERS = 50;

    /** The shipping document type, e.g. NORMAL_AIR_WAYBILL. */
    private String shippingDocumentType;

    /** The orders to download the waybill for (1-50). */
    private List<ShippingDocumentOrderEntry> orderList;

    private DownloadShippingDocumentRequest(
            String shippingDocumentType,
            List<ShippingDocumentOrderEntry> orderList) {
        this.shippingDocumentType = shippingDocumentType;
        this.orderList = orderList;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (shippingDocumentType == null || shippingDocumentType.isEmpty()) {
            throw new IllegalArgumentException("shippingDocumentType is required");
        }
        if (orderList == null || orderList.isEmpty() || orderList.size() > MAX_ORDERS) {
            throw new IllegalArgumentException("orderList must contain 1-50 orders");
        }
        for (ShippingDocumentOrderEntry e : orderList) {
            if (e == null || e.getOrderSn() == null || e.getOrderSn().isEmpty()
                    || e.getPackageNumber() == null) {
                throw new IllegalArgumentException("orderList[].orderSn and packageNumber are required");
            }
        }
    }
}