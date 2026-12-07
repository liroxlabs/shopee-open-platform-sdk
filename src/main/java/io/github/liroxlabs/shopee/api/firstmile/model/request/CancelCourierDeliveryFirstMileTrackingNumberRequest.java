package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.cancel_courier_delivery_first_mile_tracking_number}:
 * cancels a courier delivery binding id (all of its orders are unbound).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CancelCourierDeliveryFirstMileTrackingNumberRequest {

    /** The binding id to cancel. Required. */
    private String bindingId;

    private CancelCourierDeliveryFirstMileTrackingNumberRequest(Builder b) {
        this.bindingId = b.bindingId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String bindingId;

        public Builder bindingId(String bindingId) {
            this.bindingId = bindingId;
            return this;
        }

        public CancelCourierDeliveryFirstMileTrackingNumberRequest build() {
            CancelCourierDeliveryFirstMileTrackingNumberRequest request =
                    new CancelCourierDeliveryFirstMileTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }
}