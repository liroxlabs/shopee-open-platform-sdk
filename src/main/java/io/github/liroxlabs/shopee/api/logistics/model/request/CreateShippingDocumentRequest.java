package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.create_shipping_document}
 * ({@code POST /api/v2/logistics/create_shipping_document}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateShippingDocumentRequest {

    private static final int MAX_ORDERS = 50;

    /**
     * The orders to create the document for (1-50); each needs
     * orderSn + packageNumber + shippingDocumentType
     * (+ trackingNumber for channels that do not print before shipment).
     */
    private List<ShippingDocumentOrderEntry> orderList;

    private CreateShippingDocumentRequest(List<ShippingDocumentOrderEntry> orderList) {
        this.orderList = orderList;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the order list is invalid
     */
    public void validate() {
        if (orderList == null || orderList.isEmpty() || orderList.size() > MAX_ORDERS) {
            throw new IllegalArgumentException("orderList must contain 1-50 orders");
        }
        for (ShippingDocumentOrderEntry e : orderList) {
            if (e == null || e.getOrderSn() == null || e.getOrderSn().isEmpty()
                    || e.getPackageNumber() == null
                    || e.getShippingDocumentType() == null || e.getShippingDocumentType().isEmpty()) {
                throw new IllegalArgumentException(
                        "orderList[].orderSn/packageNumber/shippingDocumentType are required");
            }
        }
    }
}