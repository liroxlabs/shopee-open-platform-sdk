package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_shipping_document_parameter}
 * ({@code POST /api/v2/logistics/get_shipping_document_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentParameterRequest {

    private static final int MAX_ORDERS = 50;

    /** The orders to query (1-50), each needs orderSn + packageNumber. */
    private List<ShippingDocumentOrderEntry> orderList;

    private GetShippingDocumentParameterRequest(Builder b) {
        this.orderList = b.orderList;
    }

    public static Builder builder() {
        return new Builder();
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
                    || e.getPackageNumber() == null) {
                throw new IllegalArgumentException("orderList[].orderSn and packageNumber are required");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<ShippingDocumentOrderEntry> orderList;

        public Builder orderList(List<ShippingDocumentOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public GetShippingDocumentParameterRequest build() {
            GetShippingDocumentParameterRequest request = new GetShippingDocumentParameterRequest(this);
            request.validate();
            return request;
        }
    }
}