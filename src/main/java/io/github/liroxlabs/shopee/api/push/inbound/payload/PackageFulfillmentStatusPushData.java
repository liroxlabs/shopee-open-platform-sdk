package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code package_fulfillment_status_push}
 * (mechanism code {@code 30}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/33">push-mechanism/33</a>.
 * Notifies that a package's fulfilment status changed.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackageFulfillmentStatusPushData {

    public PackageFulfillmentStatusPushData() {
    }

    /** Order number. */
    private String ordersn;

    /** Shopee package number. */
    private String packageNumber;

    /** New fulfilment status. */
    private String fulfillmentStatus;

    /** Change time in epoch seconds. */
    private Long updateTime;
}