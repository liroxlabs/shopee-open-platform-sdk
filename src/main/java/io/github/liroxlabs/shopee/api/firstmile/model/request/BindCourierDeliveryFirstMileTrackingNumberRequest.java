package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.bind_courier_delivery_first_mile_tracking_number}:
 * binds orders to an existing courier delivery binding id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BindCourierDeliveryFirstMileTrackingNumberRequest {

    /** The shipment method (courier_delivery only). Required. */
    private String shipmentMethod;

    /**
     * The binding id generated from
     * v2.first_mile.generate_and_bind_first_mile_tracking_number. Required.
     */
    private String bindingId;

    /** The orders to bind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    private BindCourierDeliveryFirstMileTrackingNumberRequest(Builder b) {
        this.shipmentMethod = b.shipmentMethod;
        this.bindingId = b.bindingId;
        this.orderList = b.orderList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shipment_method", shipmentMethod);
        m.put("binding_id", bindingId);
        m.put("order_list", orderList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shipmentMethod == null
                || !"courier_delivery".equalsIgnoreCase(shipmentMethod)) {
            throw new IllegalArgumentException(
                    "shipmentMethod must be courier_delivery: " + shipmentMethod);
        }
        if (bindingId == null || bindingId.isEmpty()) {
            throw new IllegalArgumentException("bindingId is required");
        }
        FirstMileValidate.orderList("orderList", orderList);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String shipmentMethod;
        private String bindingId;
        private List<FirstMileOrderEntry> orderList;

        public Builder shipmentMethod(String shipmentMethod) {
            this.shipmentMethod = shipmentMethod;
            return this;
        }

        public Builder bindingId(String bindingId) {
            this.bindingId = bindingId;
            return this;
        }

        public Builder orderList(List<FirstMileOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public BindCourierDeliveryFirstMileTrackingNumberRequest build() {
            BindCourierDeliveryFirstMileTrackingNumberRequest request =
                    new BindCourierDeliveryFirstMileTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }
}