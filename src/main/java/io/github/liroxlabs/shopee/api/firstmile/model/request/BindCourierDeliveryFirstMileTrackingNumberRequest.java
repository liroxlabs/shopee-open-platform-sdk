package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.bind_courier_delivery_first_mile_tracking_number}:
 * binds orders to an existing courier delivery binding id.
 */
@Builder(builderClassName = "Builder")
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

    private BindCourierDeliveryFirstMileTrackingNumberRequest(
            String shipmentMethod,
            String bindingId,
            List<FirstMileOrderEntry> orderList) {
        this.shipmentMethod = shipmentMethod;
        this.bindingId = bindingId;
        this.orderList = orderList;
        validate();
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
}