package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.cancel_courier_delivery_first_mile_tracking_number}:
 * cancels a courier delivery binding id (all of its orders are unbound).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelCourierDeliveryFirstMileTrackingNumberRequest {

    /** The binding id to cancel. Required. */
    private String bindingId;

    private CancelCourierDeliveryFirstMileTrackingNumberRequest(String bindingId) {
        this.bindingId = bindingId;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("binding_id", bindingId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bindingId == null || bindingId.isEmpty()) {
            throw new IllegalArgumentException("bindingId is required");
        }
    }
}