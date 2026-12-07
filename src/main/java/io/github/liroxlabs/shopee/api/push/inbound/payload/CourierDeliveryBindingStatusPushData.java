package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code courier_delivery_binding_status_push}
 * (mechanism code {@code 37}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/34">push-mechanism/34</a>.
 * Notifies that a courier delivery binding status changed. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CourierDeliveryBindingStatusPushData {

    public CourierDeliveryBindingStatusPushData() {
    }

    /** Binding id. */
    private String bindingId;

    /** First-mile tracking number. */
    private String firstMileTrackingNumber;

    /** Binding status, e.g. "ORDER_RECEIVED". */
    private String status;

    /** Change time in epoch seconds. */
    private Long updateTime;
}